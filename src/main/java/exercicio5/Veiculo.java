package exercicio5;

import java.time.LocalDate;

public abstract class Veiculo {
    
    protected String modelo;
    protected LocalDate dataFabricacao;

    public Veiculo(String modelo, LocalDate dataFabricacao) {
        this.modelo = modelo;
        this.dataFabricacao = dataFabricacao;
    }
    
    public int getIdadeDoVeiculo(){
        return (LocalDate.now().getYear() - dataFabricacao.getYear());
    }
    
    public abstract double calcularLicenciamento();
    
}
