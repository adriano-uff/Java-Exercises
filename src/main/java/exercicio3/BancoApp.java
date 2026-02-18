package exercicio3;

public class BancoApp {
    public static void main(String[] args){
        
        ContaBancaria.definirTaxaManutencao(15.0);
        
        ContaBancaria c1 = new ContaBancaria(101, "Alice", 500.0, 200.0);
        ContaBancaria c2 = new ContaBancaria(102, "Bruno", 300.0, 150.0);
        ContaBancaria c3 = new ContaBancaria(103, "Adriano", 1000.0, 300.0);

        c1.depositar(200);
        c2.sacar(50);
        c3.transferir(c1, 300);

        c1.aplicarManutencao();
        c2.aplicarManutencao();
        c3.aplicarManutencao();

        System.out.println("Dados das Contas:");
        System.out.println("Conta " + c1.getNumero() + " - " + c1.getTitular() + " | Saldo: " + c1.getSaldo());
        System.out.println("Conta " + c2.getNumero() + " - " + c2.getTitular() + " | Saldo: " + c2.getSaldo());
        System.out.println("Conta " + c3.getNumero() + " - " + c3.getTitular() + " | Saldo: " + c3.getSaldo());

        System.out.println("\nTotal de contas criadas: " + ContaBancaria.getTotalContasCriadas());
    }
}

