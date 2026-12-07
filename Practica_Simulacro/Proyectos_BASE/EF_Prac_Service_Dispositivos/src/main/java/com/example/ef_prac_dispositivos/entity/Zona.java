package com.example.ef_prac_dispositivos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "zonas")
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class Zona {

    @Id
    @Column(name = "zona_id", nullable = false, length = 10)
    private String id;

    @Column(name = "nombre_zona", nullable = false, length = 40)
    private String nombreZona;

    @Column(name = "piso", nullable = false, length = 15)
    private String piso;

    @Column(name = "capacidad_max", nullable = false)
    private Integer capacidadMax;
}
