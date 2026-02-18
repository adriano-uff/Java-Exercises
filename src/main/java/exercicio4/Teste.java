package exercicio4;

import java.util.ArrayList;

public class Teste {
    
    public static void main(String[] args) {
        
        ArrayList<Funcionario> lista = new ArrayList<>();
        
        lista.add(new Gerente("Ana", "001", 5000));
        lista.add(new Assistente("Bruno", "002", 3000));
        lista.add(new Vendedor("Adriano", "003", 2000, 800));

        double total = 0;
        for (Funcionario f : lista)
            total += f.calculaSalario();

        System.out.println("Total da folha: " + total);
    }
}