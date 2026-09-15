package exwhile;

public class Exercicio3 {
    public static void main(String[] args) {
        int i = 1;
        int soma = 0; // Variável acumuladora

        while (i <= 100) {
            soma += i; // É o mesmo que: soma = soma + i
            i++;
        }

        System.out.println("Soma = " + soma);
    }
}
