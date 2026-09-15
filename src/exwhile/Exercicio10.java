package exwhile;

import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        double somaNotas = 0.0;
        int quantidadeAlunos = 0;
        char resposta;

        do {
            System.out.print("Informe o nome do aluno: ");
            String nome = scanner.next();

            System.out.print("Informe a nota do aluno: ");
            double nota = scanner.nextDouble();

            somaNotas += nota;
            quantidadeAlunos++;

            System.out.print("Deseja cadastrar outro aluno? (S/N): ");
            resposta = scanner.next().toUpperCase().charAt(0);
            System.out.println();

        } while (resposta == 'S');

        if (quantidadeAlunos > 0) {
            double media = somaNotas / quantidadeAlunos;
            System.out.printf("Média das notas informadas: %.2f%n", media);
        } else {
            System.out.println("Nenhum aluno foi cadastrado.");
        }

        scanner.close();
    }
}
