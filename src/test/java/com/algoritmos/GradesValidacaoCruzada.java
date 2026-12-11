package com.algoritmos;

final class GradesValidacaoCruzada {

    private GradesValidacaoCruzada() {
    }

    static final String[][] CASOS = {
            {"""
                    {"custos": [
                        [9, 2, 9]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":20,\"caminho\":[[0,0],[0,1],[0,2]]}"},
            {"""
                    {"custos": [
                        [   8, 8,    2, null, 8],
                        [null, 8,    4,    6, 6],
                        [   9, 6, null,    5, 5],
                        [null, 6,    2,    9, 2]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":40,\"caminho\":[[0,0],[0,1],[0,2],[1,2],[1,3],[2,3],[2,4],[3,4]]}"},
            {"""
                    {"custos": [
                        [8, 9, 7, 8,    1],
                        [3, 9, 2, 7,    8],
                        [2, 8, 9, 7,    5],
                        [9, 7, 5, 1, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [8,    4, 8,    8],
                        [9,    1, 6,    2],
                        [9,    3, 8,    5],
                        [6, null, 7, null],
                        [2, null, 2,    4]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":37,\"caminho\":[[0,0],[0,1],[1,1],[2,1],[2,2],[3,2],[4,2],[4,3]]}"},
            {"""
                    {"custos": [
                        [9],
                        [6]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":15,\"caminho\":[[0,0],[1,0]]}"},
            {"""
                    {"custos": [
                        [8],
                        [3]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":11,\"caminho\":[[0,0],[1,0]]}"},
            {"""
                    {"custos": [
                        [   3,    9],
                        [   7,    3],
                        [   5,    7],
                        [   9,    7],
                        [null, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [6]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":6,\"caminho\":[[0,0]]}"},
            {"""
                    {"custos": [
                        [6]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":6,\"caminho\":[[0,0]]}"},
            {"""
                    {"custos": [
                        [   2, 8, 3, null],
                        [   7, 8, 2,    1],
                        [null, 1, 1,    4]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":20,\"caminho\":[[0,0],[0,1],[0,2],[1,2],[1,3],[2,3]]}"},
            {"""
                    {"custos": [
                        [null],
                        [   9],
                        [   3],
                        [null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [9, 2, 3, 5],
                        [7, 3, 8, 9]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":28,\"caminho\":[[0,0],[0,1],[0,2],[0,3],[1,3]]}"},
            {"""
                    {"custos": [
                        [4,    2,    6],
                        [3,    6,    6],
                        [9,    5,    4],
                        [5,    3, null],
                        [7, null,    6]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [5],
                        [2]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":7,\"caminho\":[[0,0],[1,0]]}"},
            {"""
                    {"custos": [
                        [null,    1, 5],
                        [   1, null, 5],
                        [null,    6, 8]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [null, 4,    7,    2,    9],
                        [   5, 6, null,    1,    6],
                        [   2, 7,    1,    6, null],
                        [null, 3,    2, null,    5],
                        [null, 6,    7,    7,    3]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [null, 9,    7, 3, 1],
                        [   8, 6, null, 2, 9]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [6, 6, null, 4, 4]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [   7, 6],
                        [   4, 5],
                        [   4, 8],
                        [   9, 5],
                        [null, 3]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":31,\"caminho\":[[0,0],[1,0],[2,0],[2,1],[3,1],[4,1]]}"},
            {"""
                    {"custos": [
                        [9],
                        [1],
                        [2],
                        [9]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":21,\"caminho\":[[0,0],[1,0],[2,0],[3,0]]}"},
            {"""
                    {"custos": [
                        [2, 1],
                        [5, 7],
                        [9, 3]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":13,\"caminho\":[[0,0],[0,1],[1,1],[2,1]]}"},
            {"""
                    {"custos": [
                        [null],
                        [   6],
                        [   5],
                        [null],
                        [   4]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [5, 7, null],
                        [1, 8,    6]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":20,\"caminho\":[[0,0],[1,0],[1,1],[1,2]]}"},
            {"""
                    {"custos": [
                        [   1, null],
                        [   3, null],
                        [null,    1],
                        [   2,    4],
                        [   4, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [null,    2, 5, 6],
                        [   8, null, 6, 8],
                        [   6, null, 2, 5]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [null, 9],
                        [   8, 3],
                        [null, 6]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [7, 8, 3, 6],
                        [6, 8, 9, 4],
                        [3, 2, 8, 7]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":33,\"caminho\":[[0,0],[1,0],[2,0],[2,1],[2,2],[2,3]]}"},
            {"""
                    {"custos": [
                        [7, 8, 9, 7, 6]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":37,\"caminho\":[[0,0],[0,1],[0,2],[0,3],[0,4]]}"},
            {"""
                    {"custos": [
                        [1, 5, null, 7]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [1,    2,    5,    4],
                        [9,    6, null,    9],
                        [2, null,    8,    3],
                        [2,    9,    9, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [1, null, 4]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [6, 5,    6],
                        [1, 3, null],
                        [5, 8, null],
                        [7, 1,    2]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":21,\"caminho\":[[0,0],[1,0],[1,1],[2,1],[3,1],[3,2]]}"},
            {"""
                    {"custos": [
                        [   5,    2, 9,    8, 6],
                        [   2,    3, 9,    7, 4],
                        [null,    7, 9, null, 5],
                        [   8, null, 6,    7, 9],
                        [null,    3, 3,    1, 1]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":37,\"caminho\":[[0,0],[0,1],[1,1],[2,1],[2,2],[3,2],[4,2],[4,3],[4,4]]}"},
            {"""
                    {"custos": [
                        [   3, null, 6],
                        [null, null, 3],
                        [   7,    8, 1]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [9, null],
                        [7, null],
                        [9, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [1, null, null],
                        [7,    4,    3],
                        [8,    3,    7],
                        [8,    4,    8],
                        [9,    2,    4]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":25,\"caminho\":[[0,0],[1,0],[1,1],[2,1],[3,1],[4,1],[4,2]]}"},
            {"""
                    {"custos": [
                        [6],
                        [3]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":9,\"caminho\":[[0,0],[1,0]]}"},
            {"""
                    {"custos": [
                        [7, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [3],
                        [5],
                        [6],
                        [8]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":22,\"caminho\":[[0,0],[1,0],[2,0],[3,0]]}"},
            {"""
                    {"custos": [
                        [6,    3, null, null],
                        [6,    1,    9,    5],
                        [2,    6,    9,    2],
                        [5, null,    2,    8],
                        [7,    8,    9, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [null,    3],
                        [   5, null],
                        [null,    9]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [5, 4, 8]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":17,\"caminho\":[[0,0],[0,1],[0,2]]}"},
            {"""
                    {"custos": [
                        [6, 8, 3, 2],
                        [7, 1, 4, 1]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":19,\"caminho\":[[0,0],[1,0],[1,1],[1,2],[1,3]]}"},
            {"""
                    {"custos": [
                        [   5,    9, 7,    1],
                        [   9, null, 6,    2],
                        [   8,    2, 7,    1],
                        [   1,    3, 6, null],
                        [null,    4, 9, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [6,    8,    9, 1,    4],
                        [8, null, null, 5,    5],
                        [1,    5, null, 9, null],
                        [9,    1,    4, 8, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [9]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":9,\"caminho\":[[0,0]]}"},
            {"""
                    {"custos": [
                        [3, null, null, null]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"},
            {"""
                    {"custos": [
                        [3,    1, 3,    9],
                        [8,    3, 6, null],
                        [3, null, 8,    6]
                    ]}""",
                    "{\"status\":\"ok\",\"custo\":27,\"caminho\":[[0,0],[0,1],[0,2],[1,2],[2,2],[2,3]]}"},
            {"""
                    {"custos": [
                        [null,    1,    4],
                        [null,    5,    3],
                        [   9, null, null],
                        [   3,    2,    8],
                        [   3,    9,    8]
                    ]}""",
                    "{\"status\":\"sem_caminho\",\"custo\":null,\"caminho\":[]}"}
    };
}
