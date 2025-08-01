package com.app.payb.payb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.payb.payb.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
}
