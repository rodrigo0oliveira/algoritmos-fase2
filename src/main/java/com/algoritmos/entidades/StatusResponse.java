package com.algoritmos.entidades;

public enum StatusResponse {
    OK("ok"),
    ENTRADA_INVALIDA("entrada_invalida"),
    SEM_CAMINHO("sem_caminho");

    private final String descricao;

    StatusResponse(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
