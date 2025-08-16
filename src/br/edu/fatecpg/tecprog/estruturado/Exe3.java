package br.edu.fatecpg.tecprog.estruturado;

import java.util.Scanner;

public class Exe3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] palavras = new String[2][2];
        String[][] rPalavras = new String[2][2];

        for (int l = 0; l < 2; l++) {
            for (int c = 0; c < 2; c++) {
                System.out.println("Digite uma palavra");
                palavras[l][c] = sc.nextLine();
            }
        }

        for (int l = 0; l < 2; l++) {
            for (int c = 0; c < 2; c++) {
                rPalavras[c][l] = palavras[l][c];
            }
        }

        for (String[] linha : rPalavras) {
            for (String coluna : linha) {
                System.out.println(coluna);
            }
            System.out.println();
        }
    }
}