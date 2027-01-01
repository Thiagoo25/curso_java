package curso_java.poo.entities;

public class Colaborador {

    private int id;
    private String nome;
    private double salario;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalario() {
        return salario;
    }

    public Colaborador(int id, String nome, double salario) {
        this.id = id;
        this.nome = nome;
        this.salario = salario;
    }

    public void aumentarSalario(double porcentagem) {

        salario += salario * porcentagem / 100.0;
    }
}
