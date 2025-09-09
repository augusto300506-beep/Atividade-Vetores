package Atividades;

import java.util.Scanner;

public class Atividade8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] A = new int[8];
        int[] B = new int[8];

        System.out.println("Digite 8 números inteiros para o vetor A:");
        for (int i = 0; i < A.length; i++) {
            System.out.print("A[" + i + "]: ");
            A[i] = scanner.nextInt();
        }
        for (int i = 0; i < B.length; i++) {
            B[i] = A[i] * 3;
        }

        System.out.println("Elementos do vetor B (A[i] * 3):");
        for (int i = 0; i < B.length; i++) System.out.println("B[" + i + "] = " + B[i]);

        scanner.close();
    }
}

