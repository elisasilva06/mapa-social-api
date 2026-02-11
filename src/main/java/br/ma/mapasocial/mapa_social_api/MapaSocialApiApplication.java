package br.ma.mapasocial.mapa_social_api;

import br.ma.mapasocial.mapa_social_api.service.MunicipioService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MapaSocialApiApplication implements CommandLineRunner {

	private final MunicipioService municipioService;

	public MapaSocialApiApplication(MunicipioService municipioService) {
		this.municipioService = municipioService;
	}

	public static void main(String[] args) {
		SpringApplication.run(MapaSocialApiApplication.class, args);
	}

	@Override
	public void run(String... args) {
		municipioService.testarArquivo();
	}
}

