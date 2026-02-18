package exercicio5;

import java.time.LocalDate;

public class Teste {

    public static void main(String[] args) {
        
        Carro carro1 = new Carro("Civic", LocalDate.parse("2015-03-10"), 2.0);
        Moto moto1 = new Moto("Hornet", LocalDate.parse("2018-07-21"), 600);
        
        Veiculo[] lista = {carro1, moto1};
        
        for(Veiculo veiculo : lista){
            System.out.println("Modelo:" + veiculo.modelo + ", Idade: " + veiculo.getIdadeDoVeiculo() + ", Valor do Licenciamento: " + veiculo.calcularLicenciamento());            
        }
        
    }
    
}
