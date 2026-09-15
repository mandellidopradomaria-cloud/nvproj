package exwhile;

import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int senha;

        do {
            System.out.print("Digite a senha: ");
            senha = scanner.nextInt();
        } while (senha != 1234); // Repete se a senha for diferente de 1234

        System.out.println("Senha correta!");
        System.out.println("Acesso permitido.");

        scanner.close();
    }
}
