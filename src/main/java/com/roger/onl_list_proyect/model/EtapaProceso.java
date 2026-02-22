package com.roger.onl_list_proyect.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "etapas_proceso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class EtapaProceso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "proyecto_id")
    @JsonIgnore
    private Proyecto proyecto;

    @Column(name = "nombre_etapa")
    private String nombreEtapa;

    private String descripcion;

    @Column(name = "orden_etapa")
    private Integer ordenEtapa;

    @OneToMany(mappedBy = "etapaProceso", cascade = CascadeType.ALL)
    private List<FotoProceso> fotos;

    // Getters y Setters
}
