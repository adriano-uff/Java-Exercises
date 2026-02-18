package exercicio3;

public class ContaBancaria {
    
    private int numero;
    private String titular;
    private double saldo;
    private double limite;
    private static int totalContasCriadas = 0;
    private static double taxaManutencaoMensal = 0.0;
    
    public ContaBancaria(int numero, String titular, double saldoInicial, double limite) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldoInicial;
        this.limite = limite;

        totalContasCriadas++;
    }
    
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public double sacar(double valor) {
        if (valor > 0 && this.saldo + this.limite >= valor) {
            this.saldo -= valor;
            return valor;
        }
        return 0;
    }

    public void transferir(ContaBancaria destino, double valor) {
        if (this.sacar(valor) > 0){
            destino.depositar(valor);
        }
    }

    public void aplicarManutencao() {
        this.saldo -= taxaManutencaoMensal;
    }

    public static void definirTaxaManutencao(double novaTaxa) {
        taxaManutencaoMensal = novaTaxa;
    }

    public static int getTotalContasCriadas() {
        return totalContasCriadas;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitular() {
        return titular;
    }
}

