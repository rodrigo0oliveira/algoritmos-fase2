package com.algoritmos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoboSegundaFaseTest {

    private static final String SEM_CAMINHO = "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}";

    private static final Integer[][] EXEMPLO = {
            {2, 1, 9, 9, 9},
            {3, null, 1, 1, 9},
            {1, 1, 1, null, 2},
            {9, 9, 1, 1, 1}
    };


    private static void assertResultado(String entrada, String saidaEsperada) {
        assertEquals(saidaEsperada, ProgramacaoDinamica.resolver(entrada).toJson(), entrada);
    }

    // Tabela e tabulado

    @Test
    void givenGradeDoExemplo_WhenTabela_ShouldPreencherTabelaCompleta() {
        Integer[][] esperado = {
                {11, 15, 14, 22, 21},
                {9, null, 5, 13, 12},
                {6, 5, 4, null, 3},
                {21, 12, 3, 2, 1}
        };
        assertArrayEquals(esperado, ProgramacaoDinamica.tabela(EXEMPLO));
    }

    @Test
    void givenGradeDoExemplo_WhenTabulado_ShouldReturn11() {
        assertEquals(11, ProgramacaoDinamica.tabulado(EXEMPLO));
    }

    @Test
    void givenSemRota_WhenTabulado_ShouldReturnNull() {
        assertNull(ProgramacaoDinamica.tabulado(new Integer[][]{{1, null}, {null, 1}}));
    }

    // OK

    @Test
    void givenGradeDoExemplo_WhenResolver_ShouldReturnCustoECaminho() {
        assertResultado("""
                {"custos": [
                    [2,    1, 9,    9, 9],
                    [3, null, 1,    1, 9],
                    [1,    1, 1, null, 2],
                    [9,    9, 1,    1, 1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":11,\"caminho\":[[0,0],[1,0],[2,0],[2,1],[2,2],[3,2],[3,3],[3,4]]}");
    }

    @Test
    void givenUmaCasa_WhenResolver_ShouldReturnOk() {
        assertResultado("{\"custos\": [[7]]}",
                "{\"status\":\"ok\",\"custo\":7,\"caminho\":[[0,0]]}");
    }

    @Test
    void givenUmaLinha_WhenResolver_ShouldReturnOk() {
        assertResultado("{\"custos\": [[1, 2, 3]]}",
                "{\"status\":\"ok\",\"custo\":6,\"caminho\":[[0,0],[0,1],[0,2]]}");
    }

    @Test
    void givenUmaColuna_WhenResolver_ShouldReturnOk() {
        assertResultado("""
                {"custos": [
                    [1],
                    [2],
                    [3]
                ]}""",
                "{\"status\":\"ok\",\"custo\":6,\"caminho\":[[0,0],[1,0],[2,0]]}");
    }

    @Test
    void givenObstaculosComRota_WhenResolver_ShouldReturnOk() {
        assertResultado("""
                {"custos": [
                    [1,    1, null],
                    [2, null,    1],
                    [1,    1,    1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":6,\"caminho\":[[0,0],[1,0],[2,0],[2,1],[2,2]]}");
    }


    // Testes sem caminho

    @Test
    void givenUnicaCasaObstaculo_WhenResolver_ShouldReturnSemCaminho() {
        assertResultado("{\"custos\": [[null]]}", SEM_CAMINHO);
    }

    @Test
    void givenPartidaBloqueada_WhenResolver_ShouldReturnSemCaminho() {
        assertResultado("""
                {"custos": [
                    [null, 1],
                    [   1, 1]
                ]}""", SEM_CAMINHO);
    }

    @Test
    void givenChegadaBloqueada_WhenResolver_ShouldReturnSemCaminho() {
        assertResultado("""
                {"custos": [
                    [1,    1],
                    [1, null]
                ]}""", SEM_CAMINHO);
    }

    @Test
    void givenDiagonalBloqueada_WhenResolver_ShouldReturnSemCaminho() {
        assertResultado("""
                {"custos": [
                    [   1, null],
                    [null,    1]
                ]}""", SEM_CAMINHO);
    }


    // Testes entrada inválida

    @Test
    void givenListaVazia_WhenResolver_ShouldReturnEntradaInvalida() {
        assertResultado("{\"custos\": []}",
                "{\"status\":\"entrada_invalida\",\"erro\":\"Matriz vazia\"}");
    }

    @Test
    void givenLinhasDeTamanhosDiferentes_WhenResolver_ShouldReturnEntradaInvalida() {
        assertResultado("{\"custos\": [[1, 2], [3]]}",
                "{\"status\":\"entrada_invalida\",\"erro\":\"Tamanho de linhas e colunas diferentes\"}");
    }

    @Test
    void givenValorZero_WhenResolver_ShouldReturnEntradaInvalida() {
        assertResultado("{\"custos\": [[0, 1]]}",
                "{\"status\":\"entrada_invalida\",\"erro\":\"Valores inválidos\"}");
    }

    @Test
    void givenJsonQuebrado_WhenResolver_ShouldReturnEntradaInvalida() {
        assertResultado("{\"custos\": [[1, 2]",
                "{\"status\":\"entrada_invalida\",\"erro\":\"Erro ao processar JSON\"}");
    }


    // Teste desempate, indo pra direita

    @Test
    void givenGrade2x2TodaCusto1_WhenResolver_ShouldPreferirDireita() {
        assertResultado("""
                {"custos": [
                    [1, 1],
                    [1, 1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":3,\"caminho\":[[0,0],[0,1],[1,1]]}");
    }

    @Test
    void givenGrade2x3TodaCusto1_WhenResolver_ShouldPreferirDireita() {
        assertResultado("""
                {"custos": [
                    [1, 1, 1],
                    [1, 1, 1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":4,\"caminho\":[[0,0],[0,1],[0,2],[1,2]]}");
    }


    @Test
    void givenEmpateComObstaculoNoMeio_WhenResolver_ShouldPreferirDireita() {
        assertResultado("""
                {"custos": [
                    [1,    1, 1],
                    [1, null, 1],
                    [1,    1, 1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":5,\"caminho\":[[0,0],[0,1],[0,2],[1,2],[2,2]]}");
    }

    @Test
    void givenEmpatesEmDoisPontosComObstaculos_WhenResolver_ShouldPreferirDireita() {
        assertResultado("""
                {"custos": [
                    [   1, 1, null],
                    [   1, 1,    1],
                    [null, 1,    1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":5,\"caminho\":[[0,0],[0,1],[1,1],[1,2],[2,2]]}");
    }

    @Test
    void givenGradeDoGrupo_WhenResolver_ShouldReturnOk() {
        assertResultado("""
                {"custos": [
                    [1, 2, 9, 9],
                    [3, 9, 9, 9],
                    [1, 1, 1, 1],
                    [9, 9, 9, 1]
                ]}""",
                "{\"status\":\"ok\",\"custo\":9,\"caminho\":[[0,0],[1,0],[2,0],[2,1],[2,2],[2,3],[3,3]]}");
    }


    // Validação cruzada

    @Test
    void givenGradesValidacaoCruzada_WhenTabulado_ShouldBaterComRecursivo() throws Exception {
        for (String[] caso : GradesValidacaoCruzada.CASOS) {
            Integer[][] grade = JsonLeitor.validar(caso[0]).getMatriz();
            assertEquals(Recursivo.recursivo(grade, 0, 0), ProgramacaoDinamica.tabulado(grade), caso[0]);
        }
    }

    @Test
    void givenGradesValidacaoCruzada_WhenResolver_ShouldReturnSaidaEsperada() {
        for (String[] caso : GradesValidacaoCruzada.CASOS) {
            assertResultado(caso[0], caso[1]);
        }
    }
}
