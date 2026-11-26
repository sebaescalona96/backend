package com.pixelzone.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pixelzone.backend.model.Producto;

public interface ProductoRepository extends JpaRepository <Producto, Long>{
    
}
