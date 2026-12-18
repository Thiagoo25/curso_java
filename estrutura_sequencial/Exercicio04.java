package curso_java.estrutura_sequencial;

/* Fazer um programa que leia o número de um funcionário, seu número de horas trabalhadas, o valor que recebe por
 * hora e calcula o salário desse funcionário. A seguir, mostre o número e o salário do funcionário, com duas casas
 * decimais.
 */

import java.util.Scanner;
import java.util.Locale;

public class Exercicio04 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o seu número do crachá: ");
        int numeroFuncionario = sc.nextInt();

        System.out.print("Digite suas horas trabalhadas: ");
        int horasTrabalhadas = sc.nextInt();

        System.out.print("Digite o seu salário por hora trabalhada: ");
        double salarioHora = sc.nextDouble();

        double salario = horasTrabalhadas * salarioHora;

        System.out.println("Number = " + numeroFuncionario);
        System.out.printf("Salary = $ %.2f%n", salario);

        sc.close();
    }
}
