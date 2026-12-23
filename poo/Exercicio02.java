package curso_java.poo;

/*
 * Fazer um programa para ler os dados de um produto (nome, preço e quantidade em estoque).
 * Em seguida, mostrar os dados do produto e o valor total em estoque.
 * Depois, adicionar uma quantidade de produtos ao estoque e mostrar os dados atualizados.
 * Por fim, remover uma quantidade de produtos do estoque e mostrar novamente os dados atualizados.
 */

import java.util.Scanner;
import java.util.Locale;

import curso_java.poo.entities.Produto;

public class Exercicio02 {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Produto produto = new Produto();
        System.out.println("Insira os dados do produto:");
        System.out.print("Nome: ");
        produto.nome = sc.nextLine();
        System.out.print("Preço: ");
        produto.preco = sc.nextDouble();
        System.out.print("Quantidade em estoque: ");
        produto.quantidade = sc.nextInt();

        System.out.println();
        System.out.println("Dados do produto: " + produto);

        System.out.println();
        System.out.print("Digite a quantidade de produtos a ser adicionada ao estoque: ");
        int quantidade = sc.nextInt();
        produto.adicionarProdutos(quantidade);

        System.out.println();
        System.out.println("Dados atualizados: " + produto);

        System.out.println();
        System.out.print("Digite a quantidade de produtos a ser removida do estoque: ");
        quantidade = sc.nextInt();
        produto.removerProdutos(quantidade);

        System.out.println();
        System.out.println("Dados atualizados: " + produto);

        sc.close();
    }
}
