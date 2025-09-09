package Atividades;

import java.util.Scanner;

public class Atividade4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] numeros = new int[3];

        System.out.println("Digite 3 números inteiros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Valores inseridos:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posição " + i + ": " + numeros[i]);
        }

        int soma = 0;
        for (int num : numeros) {
            soma += num;
        }
        double media = (double) soma / numeros.length;

        System.out.println("A média dos valores é: " + media);

        scanner.close();
    }
}

