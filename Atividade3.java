package Atividades;

public class Atividade3 {
    public static void main(String[] args) {

        int[] numeros = {5, 10};

        System.out.println("ANTES DA TROCA:");
        System.out.println("Posição 0: " + numeros[0]);
        System.out.println("Posição 1: " + numeros[1]);

        int aux = numeros[0];
        numeros[0] = numeros[1];
        numeros[1] = aux;

        System.out.println("DEPOIS DA TROCA:");
        System.out.println("Posição 0: " + numeros[0]);
        System.out.println("Posição 1: " + numeros[1]);
    }
}
