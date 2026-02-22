package com.roger.onl_list_proyect.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "fotos_proceso")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class FotoProceso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "etapa_proceso_id")
    @JsonIgnore
    private EtapaProceso etapaProceso;

    @Column(name = "url_foto")
    private String urlFoto;

    private Boolean principal;

    // Getters y Setters
}
