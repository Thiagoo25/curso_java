package curso_java.poo;

/* Programa que realiza o cadastro de estudantes em quartos,
 * armazenando seus nomes e e-mails e apresentando ao final
 * um relatório dos quartos ocupados.
 */

import java.util.Locale;
import java.util.Scanner;

import curso_java.poo.entities.Aluguel;

public class Exercicio08 {

    public static void main(String[]args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Aluguel[] quartos = new Aluguel[10];

        System.out.print("Quantos quartos serão alugados? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println();
            System.out.println("Aluguel #" + (i+1) + ":");
            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.print("Email: ");
            String email = sc.next();
            System.out.print("Quarto: ");
            int numeroQuarto = sc.nextInt();

            quartos[numeroQuarto] = new Aluguel(nome, email);
        }

        System.out.println();
        System.out.println("Quartos ocupados:");
        for (int i = 0; i < 10; i++) {
            if (quartos[i] != null) {
                System.out.println(i + ": " + quartos[i]);
            }
        }
        sc.close();
    }
}
