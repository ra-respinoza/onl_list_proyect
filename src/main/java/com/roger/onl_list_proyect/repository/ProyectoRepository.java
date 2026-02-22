package com.roger.onl_list_proyect.repository;

import com.roger.onl_list_proyect.model.Proyecto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProyectoRepository extends JpaRepository<Proyecto, Long> {
    // Spring Data JPA ya incluye findById
}