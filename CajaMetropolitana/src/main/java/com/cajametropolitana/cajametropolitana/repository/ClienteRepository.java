package com.cajametropolitana.cajametropolitana.repository;

import com.cajametropolitana.cajametropolitana.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByDni(String dni);

    boolean existsByDni(String dni);

    boolean existsByCorreo(String correo);
}
