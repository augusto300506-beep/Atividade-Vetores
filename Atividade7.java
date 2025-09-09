package Atividades;

import java.util.Scanner;

public class Atividade7 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String[] nomes = new String[15];

        System.out.println("Digite 15 nomes:");
        for (int i = 0; i < nomes.length; i++) {
            System.out.print("Nome " + (i + 1) + ": ");
            nomes[i] = scanner.nextLine();
        }

        System.out.println("Nomes na ordem inversa:");
        for (int i = nomes.length - 1; i >= 0; i--) {
            System.out.println("Posição " + i + ": " + nomes[i]);
        }
        scanner.close();
    }
}
