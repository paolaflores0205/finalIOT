package com.example.ef_prac_dispositivos.controller;

import com.example.ef_prac_dispositivos.entity.Zona;
import com.example.ef_prac_dispositivos.repository.ZonaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ZonaController {

    final ZonaRepository zonaRepository;

    public ZonaController(ZonaRepository zonaRepository) {
        this.zonaRepository = zonaRepository;
    }

    @GetMapping(value = "/iot/zona/ordenarpor/{campo}", produces = "application/json")
    public List<Zona> listarZonas(@PathVariable("campo") String campo) {
        if (campo.toLowerCase().equals("nombre")) {
            campo = "nombreZona";
        } else if (campo.toLowerCase().equals("piso")) {
            campo = "piso";
        } else if (campo.toLowerCase().equals("capacidad")) {
            campo = "capacidadMax";
        }
        return zonaRepository.findAll(Sort.by(Sort.Direction.ASC, campo));
    }
}
