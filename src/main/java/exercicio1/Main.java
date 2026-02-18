package exercicio1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        
        ArrayList<Aluno> alunos = new ArrayList<>();
        
        String mensagem = "1: Ingressar dados de um novo aluno\n" +
        "2: Mostrar infos de todos os alunos\n" +
        "3: Sair";

        System.out.println(mensagem);
        
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        
        while(!input.equals("3")){
            
            if(input.equals("1")){
            
                System.out.print("Nome do novo aluno: ");
                String nome = sc.nextLine();

                System.out.print("Matricula do novo aluno: ");
                String mat = sc.nextLine();

                System.out.print("Curso do novo aluno: ");
                String curso = sc.nextLine();

                Aluno aluno = new Aluno(nome, mat, curso);

                aluno.setDisciplinas();
                aluno.setNotas();
                
                alunos.add(aluno);
            }
            if(input.equals("2")){
                
                for(Aluno aluno : alunos){
                    
                    System.out.println("Informacoes de " + aluno.getNome());
                    
                    aluno.lerNotas();
                    aluno.verificarAprovacao();
                    aluno.mostrarInformacoes();
                }
            }
            
            System.out.println(mensagem);
            input = sc.nextLine();
        }
    }
}
