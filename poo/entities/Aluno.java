package curso_java.poo.entities;

public class Aluno {

    public String nome;
    public double primeiroTrimestre;
    public double segundoTrimestre;
    public double terceiroTrimestre;

    public double notaFinal() {

        return primeiroTrimestre + segundoTrimestre + terceiroTrimestre;
    }

    public double pontosFaltantes() {

        if (notaFinal() < 60.0) {
            return 60.0 - notaFinal();
        }
        else {
            return 0.0;
        }
    }
}
