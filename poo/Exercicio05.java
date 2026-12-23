package curso_java.poo;

/*
 * Fazer um programa para ler o nome de um aluno e as três notas que ele obteve
 * nos três trimestres do ano.
 *
 * O primeiro trimestre vale 30 pontos, enquanto o segundo e o terceiro valem
 * 35 pontos cada.
 *
 * Ao final, mostrar a nota final do aluno no ano e informar se ele foi aprovado
 * (PASS) ou reprovado (FAILED).
 *
 * Para ser aprovado, o aluno precisa obter no mínimo 60% da pontuação total.
 * Caso seja reprovado, informar quantos pontos faltaram para atingir a nota mínima.
 *
 */

import java.util.Scanner;
import java.util.Locale;

import curso_java.poo.entities.Aluno;

public class Exercicio05 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Aluno aluno = new Aluno();
        System.out.print("Nome do Aluno: ");
        aluno.nome = sc.nextLine();

        System.out.print("Digite a Nota do primeiro trimestre: ");
        aluno.primeiroTrimestre = sc.nextDouble();

        System.out.print("Digite a Nota do segundo trimestre: ");
        aluno.segundoTrimestre = sc.nextDouble();

        System.out.print("Digite a Nota do terceiro trimestre: ");
        aluno.terceiroTrimestre = sc.nextDouble();

        System.out.printf("Nota final: %.2f%n", aluno.notaFinal());

        if (aluno.notaFinal() < 60.0) {
            System.out.println("Reprovado");
            System.out.printf("Faltaram %.2f pontos%n", aluno.pontosFaltantes());
        }

        else {
            System.out.println("Aprovado");
        }

        sc.close();
    }
}
