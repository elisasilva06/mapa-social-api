package br.ma.mapasocial.mapa_social_api.service;

import br.ma.mapasocial.mapa_social_api.model.Municipio;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Service
public class MunicipioService {

    public List<Municipio> listarMunicipios() {

        List<Municipio> municipios = new ArrayList<>();

        try {
            ClassPathResource resource =
                    new ClassPathResource("data/cc9efde1ecc40336cce745663f067c3c.csv");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(resource.getInputStream(), StandardCharsets.UTF_8)
            );

            String linha;
            int linhaAtual = 0;

            while ((linha = reader.readLine()) != null) {

                linhaAtual++;

                // pula título e cabeçalho
                if (linhaAtual <= 2) continue;

                if (linha.isBlank()) continue;

                // ignora rodapé HTML do IBGE
                if (linha.contains("<") || linha.contains(">")) continue;

                String[] colunas = linha.split(",");

                if (colunas.length < 10) continue;

                String nome = colunas[0].replace("\uFEFF", "");
                String codigoIbge = colunas[1];

                Long popCenso = parseLong(colunas[5]);
                Long popEstimada = parseLong(colunas[7]);
                Double idhm = parseDouble(colunas[9]);

                Municipio municipio = new Municipio(
                        nome,
                        codigoIbge,
                        popCenso,
                        popEstimada,
                        idhm
                );

                municipios.add(municipio);
            }



            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return municipios;
    }

    private Long parseLong(String valor) {
        if (valor == null || valor.isBlank() || valor.equals("-")) {
            return null;
        }
        return Long.parseLong(valor.replace(".", ""));
    }

    private Double parseDouble(String valor) {
        if (valor == null || valor.isBlank() || valor.equals("-")) {
            return null;
        }
        return Double.parseDouble(valor.replace(",", "."));
    }
    public void testarArquivo() {
        ClassPathResource resource =
                new ClassPathResource("data/cc9efde1ecc40336cce745663f067c3c.csv");

        System.out.println("Arquivo existe? " + resource.exists());
    }
    public Municipio buscarPorCodigo(String codigoIbge) {

        for (Municipio m : listarMunicipios()) {
            if (m.getCodigoIbge().equals(codigoIbge)) {
                return m;
            }
        }

        return null;
    }

}

