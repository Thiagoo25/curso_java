package curso_java.estrutura_sequencial;

/* Faça um programa para ler dois valores inteiros, e depois mostrar na tela a soma desses números com uma
 * mensagem explicativa, conforme exemplos.
 */

import java.util.Scanner;

public class Exercicio01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um valor: ");
        int n1 = sc.nextInt();
        System.out.print("Digite mais um valor: ");
        int n2 = sc.nextInt();

        int soma = n1 + n2;

        System.out.println("SOMA = " + soma);

        sc.close();

    }
}
