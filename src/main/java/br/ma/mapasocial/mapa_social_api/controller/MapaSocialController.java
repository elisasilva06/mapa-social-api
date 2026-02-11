package br.ma.mapasocial.mapa_social_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MapaSocialController {

    @GetMapping("/mapa-social")
    public Map<String, String> info() {
        Map<String, String> resposta = new HashMap<>();
        resposta.put("estado", "Maranhão");
        resposta.put("projeto", "Mapa Social");
        resposta.put("status", "Em desenvolvimento");
        return resposta;
    }
}

