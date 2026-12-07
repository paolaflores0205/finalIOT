package com.example.ef_prac_alertas;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "service-dispositivos-iot")
public  interface DispositivoClient {

    @GetMapping("/iot/dispositivo/ordenarpor/{campo}")
    String listarOrdenados(@PathVariable String campo);

}
