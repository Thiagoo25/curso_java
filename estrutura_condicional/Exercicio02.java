package curso_java.estrutura_condicional;

/* Fazer um programa para ler um número inteiro e dizer se este número é par ou ímpar.
 */

import java.util.Scanner;

public class Exercicio02 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("Número Par.");
        }
        else {
            System.out.println("Número Impar.");
        }

        sc.close();
    }
}
