package com.algoritmos;

public class Medicao {

    private Medicao() {
    }

    public static void executar() {
        System.out.println("========== Algoritmo com recursão ==========");
        System.out.println("Grade | Chamadas | Tempo (ms)");

        medirRecursao("2x3", GradesMedicao.GRADE_2X3);
        medirRecursao("3x3", GradesMedicao.GRADE_3X3);
        medirRecursao("6x6", GradesMedicao.GRADE_6X6);
        medirRecursao("10x10", GradesMedicao.GRADE_10X10);
        medirRecursao("1x10", GradesMedicao.GRADE_1X10);

        System.out.println("20x20 | — | —");
        System.out.println("50x50 | — | —");
        System.out.println("200x200 | — | —");
        medirRecursao("exemplo", GradesMedicao.EXEMPLO);

        System.out.println();
        System.out.println("========== Algoritmo com programação dinâmica ==========");
        System.out.println("Grade | Células | Tempo (ms)");

        medirTabela("2x3", GradesMedicao.GRADE_2X3);
        medirTabela("3x3", GradesMedicao.GRADE_3X3);
        medirTabela("6x6", GradesMedicao.GRADE_6X6);
        medirTabela("10x10", GradesMedicao.GRADE_10X10);
        medirTabela("1x10", GradesMedicao.GRADE_1X10);
        medirTabela("20x20", GradesMedicao.GRADE_20X20);
        medirTabela("50x50", GradesMedicao.GRADE_50X50);
        medirTabela("200x200", GradesMedicao.GRADE_200X200);
        medirTabela("exemplo", GradesMedicao.EXEMPLO);
    }

    private static void medirRecursao(String nome, Integer[][] grade) {
        Recursivo.chamadas = 0;

        long inicio = System.nanoTime();
        Recursivo.recursivo(grade, 0, 0);
        double tempo = (System.nanoTime() - inicio) / 1_000_000.0;

        System.out.println(nome + " | " + Recursivo.chamadas + " | " + tempo);
    }

    private static void medirTabela(String nome, Integer[][] grade) {
        long inicio = System.nanoTime();
        ProgramacaoDinamica.tabela(grade);
        double tempo = (System.nanoTime() - inicio) / 1_000_000.0;

        int celulas = grade.length * grade[0].length;

        System.out.println(nome + " | " + celulas + " | " + tempo);
    }
}
