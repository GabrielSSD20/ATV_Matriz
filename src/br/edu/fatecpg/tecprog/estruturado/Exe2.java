package br.edu.fatecpg.tecprog.estruturado;

import java.util.Scanner;

public class Exe2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[][] users = {
            {"Eduardo", "123457"},
            {"Kopa", "123"},
            {"L7NN", "2006"},
            {"Felca", "123457"},
            {"zézinho", "7714"},
            {"Robson", "7890"}
        };

        boolean acessoPermitido = false;

        do {
            System.out.println("Digite o login");
            String login = scan.next();

            System.out.println("Digite a sua senha");
            String senha = scan.next();

            for (int c = 0; c < users.length; c++) {
                if (users[c][0].equals(login) && users[c][1].equals(senha)) {
                    acessoPermitido = true;
                    break;
                }
            }

            if (acessoPermitido) {
                System.out.println("Acesso LIBERADO!!!");
            } else {
                System.out.println("Acesso NEGADO!!!");
            }
        } while (!acessoPermitido);

        scan.close();
    }
}