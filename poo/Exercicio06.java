package curso_java.poo;

/*
 * Programa que lê a cotação do dólar e a quantidade de dólares que uma pessoa deseja comprar.
 * Calcula o valor total a ser pago em reais, considerando o acréscimo de 6% de IOF.
 * Utiliza uma classe com método estático para realizar os cálculos.
 */

import java.util.Scanner;
import java.util.Locale;

import curso_java.poo.entities.ConversorMoeda;

public class Exercicio06 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual é a cotação do dólar? ");
        double cotacaoDolar = sc.nextDouble();

        System.out.print("Quantos dólares serão comprados? ");
        double quantidadeDolares = sc.nextDouble();

        double valorFinal = ConversorMoeda.calcularValorEmReais(cotacaoDolar, quantidadeDolares);

        System.out.printf("Valor a ser pago em reais = %.2f%n", valorFinal);

        sc.close();
    }
}