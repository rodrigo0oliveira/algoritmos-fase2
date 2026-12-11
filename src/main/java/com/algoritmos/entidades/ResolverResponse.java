package com.algoritmos.entidades;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class ResolverResponse {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private String status;
    private String mensagem;
    private Integer[][] matriz;
    private Integer custo;
    private LinkedList<Posicao> caminho;

    public ResolverResponse(String status, String mensagem, Integer[][] matriz, Integer custo, LinkedList<Posicao> caminho) {
        this.status = status;
        this.mensagem = mensagem;
        this.matriz = matriz;
        this.custo = custo;
        this.caminho = caminho;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMensagem() {
        return mensagem;
    }


    public Integer[][] getMatriz() {
        return matriz;
    }


    public Integer getCusto() {
        return custo;
    }

    public void setCusto(Integer custo) {
        this.custo = custo;
    }

    public LinkedList<Posicao> getCaminho() {
        return caminho;
    }

    public void setCaminho(LinkedList<Posicao> caminho) {
        this.caminho = caminho;
    }

    public String toJson() {
        Map<String, Object> saida = new LinkedHashMap<>();
        saida.put("status", status);

        if (StatusResponse.ENTRADA_INVALIDA.getDescricao().equals(status)) {
            saida.put("erro", mensagem);
        } else {
            saida.put("custo", custo);
            saida.put("caminho", caminho == null ? new LinkedList<Posicao>() : caminho);
        }

        try {
            return MAPPER.writeValueAsString(saida);
        } catch (JsonProcessingException e) {
            throw new IllegalStateException("Erro ao gerar JSON de saída", e);
        }
    }

    @Override
    public String toString() {
        return toJson();
    }
}
