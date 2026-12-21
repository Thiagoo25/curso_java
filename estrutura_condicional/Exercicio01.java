package curso_java.estrutura_condicional;

/* Fazer um programa para ler um número inteiro, e depois dizer se este número é negativo ou não
 */

import java.util.Scanner;

public class Exercicio01 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = sc.nextInt();

        if (numero >= 0) {
            System.out.println("O número digitado não é negativo.");
        }
        else {
            System.out.println("O número digitado é negativo.");
        }

        sc.close();
    }
}
