package com.cajametropolitana.cajametropolitana.config;

import com.cajametropolitana.cajametropolitana.model.Producto;
import com.cajametropolitana.cajametropolitana.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductoRepository productoRepository;

    public DataInitializer(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (productoRepository.count() == 0) {
            List<Producto> productos = List.of(
                    new Producto("Tarjeta de Crédito", "Solicítala en minutos desde la web", "tarjeta"),
                    new Producto("Cuenta de Ahorros", "Abre tu cuenta digital sin complicaciones", "cuenta"),
                    new Producto("Préstamo Personal", "Financia tus metas con cuotas flexibles", "prestamo"),
                    new Producto("Banca por Internet", "Consulta y realiza operaciones desde casa", "digital")
            );

            productoRepository.saveAll(productos);
        }
    }
}
