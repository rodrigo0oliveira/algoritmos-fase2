package com.algoritmos;

import com.algoritmos.entidades.Posicao;
import com.algoritmos.entidades.ResolverResponse;
import com.algoritmos.entidades.StatusResponse;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.LinkedList;

public class ProgramacaoDinamica {

    private ProgramacaoDinamica() {
    }

    public static ResolverResponse resolver(String entrada) {
        try {
            ResolverResponse response = JsonLeitor.validar(entrada);
            if (!StatusResponse.OK.getDescricao().equals(response.getStatus())) {
                return response;
            }

            Integer[][] matrizDP = tabela(response.getMatriz());
            Integer custo = matrizDP[0][0];
            LinkedList<Posicao> caminho = reconstruir(matrizDP);

            if (custo == null) {
                response.setStatus(StatusResponse.SEM_CAMINHO.getDescricao());
            }

            response.setCusto(custo);
            response.setCaminho(caminho);

            System.out.println(response);
            return response;
        } catch (JsonProcessingException e) {
            return new ResolverResponse(StatusResponse.ENTRADA_INVALIDA.getDescricao(), "Erro ao processar JSON", null, null, null);
        }
    }


    public static Integer[][] tabela(Integer[][] custos) {
        int tamanhoLinhas = custos.length - 1;
        int tamanhoColunas = custos[0].length - 1;

        int ultimaLinha = tamanhoLinhas;
        int ultimaColuna = tamanhoColunas;

        int linha = tamanhoLinhas;
        int coluna = tamanhoColunas;

        Integer[][] matrizDP = new Integer[custos.length][custos[0].length];

        while (linha >= 0 && coluna >= 0) {

            if (linha == ultimaLinha && coluna == ultimaColuna) {
                matrizDP[linha][coluna] = custos[linha][coluna];
            } else if (linha == ultimaLinha) {
                Integer custoAtual = custos[linha][coluna];
                Integer direita = matrizDP[linha][coluna + 1];
                Integer custoTotal = custoAtual == null || direita == null ? null : custoAtual + direita;
                matrizDP[linha][coluna] = custoTotal;

            } else if (coluna == ultimaColuna) {
                Integer custoAtual = custos[linha][coluna];
                Integer abaixo = matrizDP[linha + 1][coluna];
                Integer custoTotal = custoAtual == null || abaixo == null ? null : custoAtual + abaixo;
                matrizDP[linha][coluna] = custoTotal;
            } else {
                Integer custoAtual = custos[linha][coluna];
                Integer direita = matrizDP[linha][coluna + 1];
                Integer abaixo = matrizDP[linha + 1][coluna];

                if ((direita == null && abaixo == null) || custoAtual == null) {
                    matrizDP[linha][coluna] = null;
                } else if (direita == null) {
                    matrizDP[linha][coluna] = abaixo + custoAtual;
                } else if (abaixo == null) {
                    matrizDP[linha][coluna] = direita + custoAtual;
                } else {
                    matrizDP[linha][coluna] = direita <= abaixo ? direita + custoAtual : abaixo + custoAtual;
                }
            }

            if (coluna - 1 < 0) {
                linha--;
                coluna = tamanhoColunas;
            } else {
                coluna--;
            }
        }

        return matrizDP;
    }

    public static Integer tabulado(Integer[][] matriz) {
        Integer[][] matrizDP = tabela(matriz);
        return matrizDP[0][0];
    }

    public static LinkedList<Posicao> reconstruir(Integer[][] matrizDP) {
        int ultimaLinha = matrizDP.length - 1;
        int ultimaColuna = matrizDP[0].length - 1;

        Integer linha = 0;
        Integer coluna = 0;

        Integer primeiraPosicao = matrizDP[linha][coluna];
        LinkedList<Posicao> posicoes = new LinkedList<>();

        if (primeiraPosicao == null) {
            return posicoes;
        }

        posicoes.add(new Posicao(linha, coluna));

        while (linha != ultimaLinha || coluna != ultimaColuna) {
            if (linha == ultimaLinha) {
                int posicaoLinhaDireita = linha;
                int posicaoColunaDireita = coluna + 1;
                posicoes.add(new Posicao(posicaoLinhaDireita, posicaoColunaDireita));
                coluna++;
            } else if (coluna == ultimaColuna) {
                int posicaoLinhaAbaixo = linha + 1;
                int posicaoColunaAbaixo = coluna;
                posicoes.add(new Posicao(posicaoLinhaAbaixo, posicaoColunaAbaixo));
                linha++;
            } else {
                int posicaoLinhaDireita = linha;
                int posicaoColunaDireita = coluna + 1;
                int posicaoLinhaAbaixo = linha + 1;
                int posicaoColunaAbaixo = coluna;

                Integer direita = matrizDP[posicaoLinhaDireita][posicaoColunaDireita];
                Integer abaixo = matrizDP[posicaoLinhaAbaixo][posicaoColunaAbaixo];

                if (direita == null) {
                    posicoes.add(new Posicao(posicaoLinhaAbaixo, posicaoColunaAbaixo));
                    linha++;
                } else if (abaixo == null) {
                    posicoes.add(new Posicao(posicaoLinhaDireita, posicaoColunaDireita));
                    coluna++;
                } else {
                    boolean direitaMenorIgual = direita <= abaixo;
                    if (direitaMenorIgual) {
                        posicoes.add(new Posicao(posicaoLinhaDireita, posicaoColunaDireita));
                        coluna++;
                    } else {
                        posicoes.add(new Posicao(posicaoLinhaAbaixo, posicaoColunaAbaixo));
                        linha++;
                    }
                }
            }
        }

        return posicoes;
    }


}
