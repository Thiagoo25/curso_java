package curso_java.estrutura_sequencial;

/* Faça um programa para ler o valor do raio de um círculo, e depois mostrar o valor da área deste círculo com quatro
 * casas decimais conforme exemplos.
 *
 * Fórmula da área: area = π . raio2
 * Considere o valor de π = 3.14159
 */

import java.util.Scanner;
import java.util.Locale;

public class Exercicio02 {

    public static void main(String[] args) {

     Locale.setDefault(Locale.US);
     Scanner sc = new Scanner(System.in);

     System.out.print("Entrada: ");
     double raio = sc.nextDouble();
     double pi = 3.14159;
     double area = pi * Math.pow(raio, 2);

     System.out.printf("Área = %.4f%n", area);

     sc.close();
    }
}
