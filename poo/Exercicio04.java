package curso_java.poo;

/*
 * Fazer um programa para ler os dados de um funcionário (nome, salário bruto e imposto).
 * Em seguida, mostrar os dados do funcionário (nome e salário líquido).
 * Depois, aumentar o salário do funcionário com base em uma porcentagem informada,
 * considerando que somente o salário bruto será afetado pelo aumento.
 * Ao final, mostrar novamente os dados atualizados do funcionário.
 */

import java.util.Scanner;
import java.util.Locale;

import curso_java.poo.entities.Funcionario;

public class Exercicio04 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Funcionario funcionario = new Funcionario();
        System.out.print("Nome: ");
        funcionario.nome = sc.nextLine();
        System.out.print("Salário Bruto: ");
        funcionario.salarioBruto = sc.nextDouble();
        System.out.print("Taxa: ");
        funcionario.taxa = sc.nextDouble();

        System.out.println();
        System.out.println("Funcionário: " + funcionario);
        System.out.println();

        System.out.print("Qual a porcentagem de aumento no salário? ");
        double porcentagem = sc.nextDouble();
        funcionario.aumentarSalario(porcentagem);

        System.out.println();
        System.out.println("Dados atualizados: " + funcionario);

        sc.close();
    }
}
