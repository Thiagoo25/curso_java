package curso_java.poo;

/*
 * Fazer um programa para ler a largura e a altura de um retângulo.
 * Em seguida, calcular e mostrar sua área, seu perímetro e sua diagonal.
 */

import java.util.Scanner;
import java.util.Locale;

import curso_java.poo.entities.Retangulo;

public class Exercicio03 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Retangulo retangulo = new Retangulo();
        System.out.println("Insira a largura e a altura do retângulo: ");
        retangulo.largura = sc.nextDouble();
        retangulo.altura = sc.nextDouble();

        System.out.printf("Área = %.2f%n", retangulo.area());
        System.out.printf("Perímetro = %.2f%n", retangulo.perimetro());
        System.out.printf("Diagonal = %.2f%n", retangulo.diagonal());

        sc.close();
    }
}
