package curso_java.estrutura_sequencial;

/* Faça um programa que leia os dados de duas peças, contendo:
 * - Código da peça;
 * - Quantidade de peças;
 * - Valor unitário de cada peça.
 *
 * Em seguida, calcule o valor total de cada peça
 * e apresente o valor total a ser pago pela compra das duas peças.
 */

import java.util.Scanner;

public class Exercicio05 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o Código da Peça 1: ");
        int codigoPecaUm = sc.nextInt();
        System.out.print("Digite a Quantidade de Peças: ");
        int quantidadePecaUm = sc.nextInt();
        System.out.print("Digite o Valor Unitário da Peça: ");
        double valorPecaUm = sc.nextDouble();

        System.out.print("\nDigite o Código da Peça 2: ");
        int codigoPecaDois = sc.nextInt();
        System.out.print("Digite a Quantidade de Peças: ");
        int quantidadePecaDois = sc.nextInt();
        System.out.print("Digite o Valor Unitário da Peça: ");
        double valorPecaDois = sc.nextDouble();

        double total = (quantidadePecaUm * valorPecaUm) + (quantidadePecaDois * valorPecaDois);

        System.out.printf("Valor a Pagar: R$ %.2f%n", total);

        sc.close();
    }
}
