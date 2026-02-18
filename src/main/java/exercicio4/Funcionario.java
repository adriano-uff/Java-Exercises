package exercicio4;

abstract class Funcionario {
    
    protected String nome;
    protected String matricula;
    protected double salario_base;

    public Funcionario(String nome, String matricula, double salario_base) {
        this.nome = nome;
        this.matricula = matricula;
        this.salario_base = salario_base;
    }

    public abstract double calculaSalario();
}