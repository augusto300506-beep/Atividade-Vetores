package Atividades;

import java.util.Scanner;

public class Atividade9 {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

         String[] modelos = new String[5];
         double[] consumo = new double[5];

         System.out.println("Cadastro de carros:");
         for (int i = 0; i < modelos.length; i++) {
             System.out.print("Digite o modelo do carro " + (i + 1) + ": ");
             modelos[i] = scanner.nextLine();

             System.out.print("Digite o consumo (km/l) do " + modelos[i] + ": ");
             consumo[i] = scanner.nextDouble();
             scanner.nextLine();
         }

         int indiceMaisEconomico = 0;
         for (int i = 1; i < consumo.length; i++) {
             if (consumo[i] > consumo[indiceMaisEconomico]) {
                 indiceMaisEconomico = i;
             }
         }

         System.out.println("(a) O carro mais econômico é: "
                 + modelos[indiceMaisEconomico]
                 + " (" + consumo[indiceMaisEconomico] + " km/l)");

         System.out.println("(b) Consumo para percorrer 1000 km:");
         for (int i = 0; i < modelos.length; i++) {
             double litros = 1000 / consumo[i];
             System.out.println(modelos[i] + " consome " + litros + " litros.");
         }

         scanner.close();
    }
}
