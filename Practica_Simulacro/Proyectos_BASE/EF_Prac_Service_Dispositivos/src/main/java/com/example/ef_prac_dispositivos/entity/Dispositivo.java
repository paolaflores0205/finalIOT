package com.example.ef_prac_dispositivos.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "dispositivos")
@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class Dispositivo {

    @Id
    @Column(name = "dispositivo_id", nullable = false)
    private Integer id;

    @Column(name = "nombre", nullable = false, length = 40)
    private String nombre;

    @Column(name = "tipo", nullable = false, length = 30)
    private String tipo;

    @Column(name = "ip_local", nullable = false, length = 20)
    private String ipLocal;

    @Column(name = "estado", nullable = false, length = 15)
    private String estado;

    @ManyToOne
    @JoinColumn(name = "zona_id")
    private Zona zona;
}
