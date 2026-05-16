package com.cajametropolitana.cajametropolitana.repository;

import com.cajametropolitana.cajametropolitana.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
