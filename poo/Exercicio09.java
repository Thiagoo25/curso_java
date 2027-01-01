package curso_java.poo;

/* Desenvolver um programa para cadastrar os funcionários de uma empresa,
 * informando o ID, nome e salário de cada um.
 *
 * Não permitir o cadastro de funcionários com IDs repetidos.
 *
 * Em seguida, solicitar o ID de um funcionário e a porcentagem de aumento
 * salarial que ele receberá.
 *
 * Caso o ID informado não exista, apresentar uma mensagem informando que
 * o funcionário não foi encontrado.
 *
 * Ao final, mostrar a lista de todos os funcionários cadastrados,
 * com seus respectivos IDs, nomes e salários atualizados.
 */

import java.util.Scanner;
import java.util.Locale;
import java.util.List;
import java.util.ArrayList;

import curso_java.poo.entities.Colaborador;

public class Exercicio09 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos funcionários serão registrados? ");
        int n = sc.nextInt();

        List<Colaborador> lista = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            System.out.println();
            System.out.println("Funcionário #" + (i + 1) + ":");

            System.out.print("ID: ");
            int id = sc.nextInt();

            boolean idExiste = false;

            for (int j = 0; j < lista.size(); j++) {
                if (lista.get(j).getId() == id) {
                    idExiste = true;
                    break;
                }
            }

            while (idExiste) {

                System.out.print("ID já cadastrado! Digite outro: ");
                id = sc.nextInt();

                idExiste = false;

                for (int j = 0; j < lista.size(); j++) {
                    if (lista.get(j).getId() == id) {
                        idExiste = true;
                        break;
                    }
                }
            }

            System.out.print("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();

            System.out.print("Salário: ");
            double salario = sc.nextDouble();

            Colaborador funcionario = new Colaborador(id, nome, salario);

            lista.add(funcionario);
        }

        System.out.println();
        System.out.print("Informe o ID do funcionário que receberá o aumento: ");
        int idSalario = sc.nextInt();

        boolean encontrado = false;
        Colaborador colaboradorEncontrado = null;

        for (int i = 0; i < lista.size(); i++) {

            if (lista.get(i).getId() == idSalario) {
                encontrado = true;
                colaboradorEncontrado = lista.get(i);
                break;
            }
        }

        if (encontrado) {

            System.out.print("Informe a porcentagem: ");
            double porcentagem = sc.nextDouble();

            colaboradorEncontrado.aumentarSalario(porcentagem);

        } else {
            System.out.println("Este ID não existe!");
        }

        System.out.println();
        System.out.println("Lista de funcionários:");

        for (int i = 0; i < lista.size(); i++) {

            System.out.println(lista.get(i).getId()
                    + ", " + lista.get(i).getNome()
                    + ", " + String.format("%.2f", lista.get(i).getSalario()));
        }

        sc.close();
    }
}
