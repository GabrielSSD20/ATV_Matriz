package br.edu.fatecpg.tecprog.estruturado;

public class Exe1 {
    public static void main(String[] args) {
        int[][] matrizA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int[][] matrizB = {
            {10, 11, 12},
            {13, 14, 15},
            {16, 17, 18}
        };

        int[][] matrizResultado = new int[3][3];

        for (int c = 0; c < 3; c++) {
            for (int j = 0; j < 3; j++) {
                matrizResultado[c][j] = matrizA[c][j] + matrizB[c][j];
            }
        }

        System.out.print("Resultado: ");
        for (int c = 0; c < 3; c++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrizResultado[c][j] + " ");
            }
        }
    }
}