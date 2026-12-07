package com.example.ef_prac_dispositivos.controller;

import com.example.ef_prac_dispositivos.entity.Dispositivo;
import com.example.ef_prac_dispositivos.repository.DispositivoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/iot/dispositivo")
public class DispositivoController {

    final DispositivoRepository dispositivoRepository;

    public DispositivoController(DispositivoRepository dispositivoRepository) {
        this.dispositivoRepository = dispositivoRepository;
    }

    @GetMapping(value = "/ordenarpor/{campo}", produces = "application/json")
    public List<Dispositivo> listarOrdenados(@PathVariable("campo") String campo) {
        if (campo.toLowerCase().equals("nombre")) {
            campo = "nombre";
        } else if (campo.toLowerCase().equals("tipo")) {
            campo = "tipo";
        } else if (campo.toLowerCase().equals("zona")) {
            campo = "zona.nombreZona";
        }
        return dispositivoRepository.findAll(Sort.by(Sort.Direction.ASC, campo));
    }

    @GetMapping(value = {"", "/"}, produces = "application/json")
    public List<Dispositivo> listarTodos() {
        return dispositivoRepository.findAll();
    }

    @GetMapping(value = "/{id}", produces = "application/json")
    public Dispositivo infoDispositivo(@PathVariable("id") Integer id) {
        return dispositivoRepository.findById(id).get();
    }

    @PostMapping(value = {"", "/"}, consumes = "application/json", produces = "application/json")
    public ResponseEntity<HashMap<String, Object>> registrarDispositivo(
            @RequestBody Dispositivo nuevoDispositivo) {
        dispositivoRepository.save(nuevoDispositivo);
        HashMap<String, Object> responseJson = new HashMap<>();
        responseJson.put("id", nuevoDispositivo.getId());
        return ResponseEntity.status(HttpStatus.CREATED).body(responseJson);
    }
}
