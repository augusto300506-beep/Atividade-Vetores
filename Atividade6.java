package Atividades;

import java.util.Scanner;

public class Atividade6 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Declaração do vetor
        int[] numeros = new int[10];

        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("Números pares digitados:");
        for (int num : numeros) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
        scanner.close();
    }
}
