package com.roger.onl_list_proyect.model;


import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "proyectos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Proyecto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String descripcion;

    @Column(name = "detalles_trabajo")
    private String detallesTrabajo;

    @Column(name = "total_muebles")
    private Integer totalMuebles;

    @Column(name = "total_hours")
    private Integer totalHoras;

    @Column(name = "fecha_proyecto")
    private LocalDate fechaProyecto;

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<Mueble> muebles;

    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL)
    private List<EtapaProceso> etapas;

    // Getters y Setters
}