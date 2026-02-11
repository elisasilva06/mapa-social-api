package br.ma.mapasocial.mapa_social_api.controller;

import br.ma.mapasocial.mapa_social_api.model.Municipio;
import br.ma.mapasocial.mapa_social_api.service.MunicipioService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class MunicipioController {

    private final MunicipioService service;

    public MunicipioController(MunicipioService service) {
        this.service = service;
    }

    @GetMapping("/municipios")
    public List<Municipio> listarMunicipios() {
        return service.listarMunicipios();
    }
    @GetMapping("/municipios/{codigoIbge}")
    public Municipio buscarPorCodigo(@PathVariable String codigoIbge) {
        return service.buscarPorCodigo(codigoIbge);
    }

}
