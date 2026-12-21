package curso_java.estrutura_condicional;

/* Leia 2 valores inteiros (A e B). Após, o programa deve mostrar uma mensagem "Sao Multiplos" ou "Nao sao
 * Multiplos", indicando se os valores lidos são múltiplos entre si. Atenção: os números devem poder ser digitados em
 * ordem crescente ou decrescente.
 */

import java.util.Scanner;

public class Exercicio03 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int a = sc.nextInt();

        System.out.print("Digite outro número: ");
        int b = sc.nextInt();

        if (a == 0 && b == 0) {
            System.out.println("Não são múltiplos.");
        }
        else if (a == 0 || b == 0) {

            if (a == 0) {
                System.out.println("São múltiplos.");
            }
            else {
                System.out.println("Não são múltiplos.");
            }

        }
        else if (a % b == 0 || b % a == 0) {
            System.out.println("São múltiplos.");
        }
        else {
            System.out.println("Não são múltiplos.");
        }

        sc.close();
    }
}