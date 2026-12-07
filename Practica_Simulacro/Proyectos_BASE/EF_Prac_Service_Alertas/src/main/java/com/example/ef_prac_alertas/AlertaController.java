package com.example.ef_prac_alertas;

import com.example.ef_prac_alertas.entity.Dispositivo;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.circuitbreaker.CircuitBreaker;
import org.springframework.cloud.client.circuitbreaker.CircuitBreakerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestController
public class AlertaController {

    @Autowired
    private DispositivoClient dispositivoClient;

    final CircuitBreakerFactory circuitBreakerFactory;

    public AlertaController(CircuitBreakerFactory circuitBreakerFactory) {
        this.circuitBreakerFactory = circuitBreakerFactory;
    }

    @GetMapping(value = "/iot/filtrardispositivo/{letra}/{campo}", produces = "application/json")
    public String filtrarDispositivos(@PathVariable("letra") String letra,
                                      @PathVariable("campo") String campo) {

        // TODO (Seccion B.2): envolver la llamada al cliente Feign usando CircuitBreaker ("filtrarDispositivo")
        // Si service-dispositivos-iot falla o esta apagado, retornar:
        // {"mensaje": "Servicio de dispositivos no disponible, intente luego"}
        CircuitBreaker breaker = circuitBreakerFactory.create("filtrarDispositivo");
        //String respuesta = dispositivoClient.listarOrdenados(campo);
        //Gson gson = new Gson();

        return breaker.run(() ->{
            String respuesta = dispositivoClient.listarOrdenados(campo);
            Gson gson = new Gson();
            Type listType = new TypeToken<List<Dispositivo>>() {}.getType();
            ArrayList<Dispositivo> listaCompleta = gson.fromJson(respuesta, listType);

            ArrayList<Dispositivo> filtrados = new ArrayList<>();

            for (Dispositivo disp : listaCompleta) {
                if (campo.toLowerCase().equals("nombre")) {
                    if (disp.getNombre().toLowerCase().indexOf(letra.toLowerCase()) == 0) {
                        filtrados.add(disp);
                    }
                } else if (campo.toLowerCase().equals("tipo")) {
                    if (disp.getTipo().toLowerCase().indexOf(letra.toLowerCase()) == 0) {
                        filtrados.add(disp);
                    }
                } else if (campo.toLowerCase().equals("zona")) {
                    if (disp.getZona().getNombreZona().toLowerCase().indexOf(letra.toLowerCase()) == 0) {
                        filtrados.add(disp);
                    }
                }
            }

            // TODO: asegurar orden descendente y filtro sin importar mayusculas/minusculas
            Collections.reverse(filtrados);

            String jsonSalida = gson.toJson(filtrados);

            return gson.toJson(filtrados);
        }, throwable -> {
                    return "{\"mensaje\": \"Servicio de dispositivos no disponible, intente luego\"}";
                });


    }
}
