package exercicio4;

class Vendedor extends Funcionario {
    
    private double comissao;

    public Vendedor(String nome, String matricula, double salario_base, double comissao) {
        super(nome, matricula, salario_base);
        this.comissao = comissao;
    }

    @Override
    public double calculaSalario() {
        return salario_base + comissao;
    }
}
