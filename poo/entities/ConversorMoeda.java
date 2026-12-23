package curso_java.poo.entities;

public class ConversorMoeda {

    public static double calcularValorEmReais(double cotacaoDolar, double quantidadeDolares) {

        double valorCompra = cotacaoDolar * quantidadeDolares;

        return valorCompra * 1.06;
    }
}
