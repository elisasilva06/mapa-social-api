package br.ma.mapasocial.mapa_social_api.model;

public class Municipio {

    private String nome;
    private String codigoIbge;
    private Long populacaoCenso2022;
    private Long populacaoEstimada2025;
    private Double idhm;

    public Municipio(String nome, String codigoIbge,
                     Long populacaoCenso2022,
                     Long populacaoEstimada2025,
                     Double idhm) {
        this.nome = nome;
        this.codigoIbge = codigoIbge;
        this.populacaoCenso2022 = populacaoCenso2022;
        this.populacaoEstimada2025 = populacaoEstimada2025;
        this.idhm = idhm;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigoIbge() {
        return codigoIbge;
    }

    public Long getPopulacaoCenso2022() {
        return populacaoCenso2022;
    }

    public Long getPopulacaoEstimada2025() {
        return populacaoEstimada2025;
    }

    public Double getIdhm() {
        return idhm;
    }
}

