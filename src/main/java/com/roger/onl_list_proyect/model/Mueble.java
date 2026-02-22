package com.roger.onl_list_proyect.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "muebles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Mueble {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "proyecto_id")
    @JsonIgnore // Evita recursividad infinita al mostrar el JSON
    private Proyecto proyecto;

    @ManyToOne
    @JoinColumn(name = "tipo_mueble_id")
    private TipoMueble tipoMueble;

    private String nombre;
    private Integer cantidad;

    // Getters y Setters
}