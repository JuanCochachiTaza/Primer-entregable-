package com.cajametropolitana.cajametropolitana.controller;

import com.cajametropolitana.cajametropolitana.model.Cliente;
import com.cajametropolitana.cajametropolitana.repository.ClienteRepository;
import com.cajametropolitana.cajametropolitana.service.ProductoService;
import jakarta.servlet.http.HttpSession;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {

    private final ProductoService productoService;
    private final ClienteRepository clienteRepository;
    private final PasswordEncoder passwordEncoder;

    public HomeController(
            ProductoService productoService,
            ClienteRepository clienteRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.productoService = productoService;
        this.clienteRepository = clienteRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("productos", productoService.listarProductos());
        return "index";
    }

    @GetMapping("/abrir-cuenta")
    public String abrirCuenta() {
        return "abrircuenta";
    }

    @PostMapping("/abrir-cuenta")
    public String guardarCliente(
            @RequestParam String nombres,
            @RequestParam String apellidos,
            @RequestParam String dni,
            @RequestParam String celular,
            @RequestParam String correo,
            @RequestParam String claveWeb,
            @RequestParam String confirmarClaveWeb,
            RedirectAttributes redirectAttributes
    ) {
        if (!claveWeb.equals(confirmarClaveWeb)) {
            redirectAttributes.addFlashAttribute("error", "Las claves no coinciden.");
            return "redirect:/abrir-cuenta";
        }

        if (clienteRepository.existsByDni(dni)) {
            redirectAttributes.addFlashAttribute("error", "Ya existe una cuenta registrada con ese DNI.");
            return "redirect:/abrir-cuenta";
        }

        if (clienteRepository.existsByCorreo(correo)) {
            redirectAttributes.addFlashAttribute("error", "Ya existe una cuenta registrada con ese correo.");
            return "redirect:/abrir-cuenta";
        }

        String claveEncriptada = passwordEncoder.encode(claveWeb);
        Cliente cliente = new Cliente(nombres, apellidos, dni, celular, correo, claveEncriptada);
        clienteRepository.save(cliente);

        redirectAttributes.addFlashAttribute("mensaje", "Cuenta creada correctamente. Ahora puedes iniciar sesión.");
        return "redirect:/banca-internet";
    }

    @GetMapping("/banca-internet")
    public String bancaInternet() {
        return "bancainternet";
    }

    @PostMapping("/banca-internet")
    public String iniciarSesion(
            @RequestParam String dni,
            @RequestParam String claveWeb,
            HttpSession session,
            RedirectAttributes redirectAttributes
    ) {
        return clienteRepository.findByDni(dni)
                .filter(cliente -> cliente.getClaveWeb() != null)
                .filter(cliente -> passwordEncoder.matches(claveWeb, cliente.getClaveWeb()))
                .map(cliente -> {
                    session.setAttribute("clienteId", cliente.getId());
                    session.setAttribute("clienteNombre", cliente.getNombres());
                    return "redirect:/panel";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute("error", "DNI o clave web incorrectos.");
                    return "redirect:/banca-internet";
                });
    }

    @GetMapping("/panel")
    public String panel(HttpSession session, Model model) {
        Object clienteId = session.getAttribute("clienteId");

        if (clienteId == null) {
            return "redirect:/banca-internet";
        }

        model.addAttribute("clienteNombre", session.getAttribute("clienteNombre"));
        return "panel";
    }

    @GetMapping("/cerrar-sesion")
    public String cerrarSesion(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
