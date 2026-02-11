package br.ma.mapasocial.mapa_social_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {
    @GetMapping("/teste")
    public String testar() {
        return "Olá, Mapa Social do Maranhão!";
    }
}
