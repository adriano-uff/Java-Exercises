package exercicio5;

import java.time.LocalDate;

public class Carro extends Veiculo{
    
    private double cilindrada;

    public Carro(String modelo, LocalDate dataFabricacao, double cilindrada) {
        super(modelo, dataFabricacao);
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularLicenciamento() {
        
        double valor = 0.0;
        
        if(cilindrada <= 1.0){
            valor = 350.00;
        }
        if(cilindrada >= 1.1 && cilindrada <= 1.6){
            valor = 450.00;
        }
        if(cilindrada > 1.6){
            valor = 550.00;
        }
        return valor;
    }
}
