package exercicio6;

import java.util.Scanner;

public class Teste {

    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Insira o nome do Arqueiro: ");
        String nome = input.nextLine();
        System.out.print("Insira o nivel do Arqueiro: ");
        int nivel = Integer.parseInt(input.nextLine());

        Arqueiro arqueiro = new Arqueiro(nome, nivel);
        
        System.out.print("Insira o nome do Barbaro: ");
        nome = input.nextLine();
        System.out.print("Insira o nivel do Barbaro: ");
        nivel = Integer.parseInt(input.nextLine());

        Barbaro barbaro = new Barbaro(nome, nivel);
        
        Personagem[] lista = {arqueiro, barbaro};

        System.out.println();

        arqueiro.exibirStatus();
        barbaro.exibirStatus();
        
        System.out.println();
        
        arqueiro.atacar();
        barbaro.atacar();
        arqueiro.usarHabilidadeEspecial();
        barbaro.usarHabilidadeEspecial();
    }
}
