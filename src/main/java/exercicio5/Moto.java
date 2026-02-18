package exercicio5;

import java.time.LocalDate;

public class Moto extends Veiculo {

    private double cilindrada;
    
    public Moto(String modelo, LocalDate dataFabricacao, double cilindrada) {
        super(modelo, dataFabricacao);
        this.cilindrada = cilindrada;
    }

    @Override
    public double calcularLicenciamento() {
        
        double valor = 0.0;
        if(cilindrada <= 150){
            valor = 180.00;
        }
        if(cilindrada > 150 && cilindrada <= 300){
            valor = 300.00;
        }
        if(cilindrada > 300){
            valor = 400.00;
        }
        return valor;
    }
}
