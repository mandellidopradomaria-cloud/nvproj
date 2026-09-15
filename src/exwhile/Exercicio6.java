package exwhile;

import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o número de início: ");
        int inicio = scanner.nextInt();

        System.out.print("Digite o número de finalização: ");
        int fim = scanner.nextInt();

        int i = inicio;

        do {
            System.out.print(i + " ");
            i++;
        } while (i <= fim); // Testa a condição ao final do bloco

        System.out.println();
        scanner.close();
    }
}
