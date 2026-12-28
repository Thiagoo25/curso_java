package curso_java.poo;

/* Desenvolver um programa que simule a abertura e movimentação
 * de uma conta bancária, permitindo informar o número da conta,
 * cadastrar o titular, realizar um depósito inicial opcional,
 * consultar o saldo e efetuar operações de depósito e saque,
 * considerando uma taxa de R$ 5,00 por saque.
 */

import java.util.Scanner;
import java.util.Locale;

import curso_java.poo.entities.Conta;

public class Exercicio07 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Conta conta;

        System.out.print("Digite o número da conta: ");
        int numero = sc.nextInt();

        System.out.print("Digite o titular da conta: ");
        sc.nextLine();
        String titular = sc.nextLine();

        System.out.print("Existe um depósito inicial (s/n)? ");
        char resposta = sc.next().charAt(0);

        if (resposta == 's') {
            System.out.print("Digite o valor do depósito inicial: ");
            double depositoInicial = sc.nextDouble();
            conta = new Conta(numero, titular, depositoInicial);
        }
        else {
            conta = new Conta(numero, titular);
        }

        System.out.println();
        System.out.println("Dados da conta:");
        System.out.println(conta);

        System.out.println();
        System.out.print("Digite um valor para depósito: ");
        double valorDeposito = sc.nextDouble();
        conta.depositar(valorDeposito);

        System.out.println("Dados atualizados da conta:");
        System.out.println(conta);

        System.out.println();
        System.out.print("Digite um valor para saque: ");
        double valorSaque = sc.nextDouble();
        conta.sacar(valorSaque);

        System.out.println("Dados atualizados da conta:");
        System.out.println(conta);

        sc.close();
    }
}