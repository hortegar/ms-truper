package com.example.demo.repository;

import com.example.demo.repository.model.Orden;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrdenRepository extends JpaRepository<Orden, Integer> {
    Optional<Orden> findById(Integer idOrden);
}
