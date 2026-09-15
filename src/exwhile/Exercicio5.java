package exwhile;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        // Continua enquanto o número for positivo ou zero
        while (numero >= 0) {
            soma += numero; // Soma o número digitado
            System.out.print("Digite um número: ");
            numero = scanner.nextInt(); // Lê o próximo número
        }

        System.out.println("Soma = " + soma);
        scanner.close();
    }
}
