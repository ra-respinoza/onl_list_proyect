package com.roger.onl_list_proyect.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tipos_mueble")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class TipoMueble {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; // Ej: Cama, Armario...

    // Getters y Setters
}
