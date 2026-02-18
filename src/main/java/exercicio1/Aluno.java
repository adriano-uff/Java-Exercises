package exercicio1;

import java.util.Scanner;

public class Aluno {

    private String nome;
    private String matricula;
    private String curso;
    private String[] disciplinas;
    private float[][] notas;
    
    public Aluno(String nome, String matricula, String curso){
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
    
    public void setDisciplinas(){
        Scanner sc = new Scanner(System.in);
        String[] disciplinas = new String[3];

        for(int i=0;i<3;i++){
            System.out.print("Digite o nome da disciplina " + (i+1) + ": ");
            disciplinas[i] = sc.nextLine();
        }
        this.disciplinas = disciplinas;
    }
    
    public void setNotas() {
        float[][] notas = new float[3][4];
        Scanner sc = new Scanner(System.in);

        for(int i=0;i<3;i++){
            System.out.println("Disciplina " + disciplinas[i] + ":");

            for(int j=0;j<3;j++){
                System.out.print("Digite a nota " + (j+1) + ": ");
                notas[i][j] = sc.nextFloat();
            }
        }
        
        System.out.println();
        
        this.notas = notas;
        calcularMedia();
    }

    private void calcularMedia() {
        for(int i=0;i<3;i++){
            float soma = 0;
            for(int j=0;j<3;j++){
                soma += notas[i][j];
            }
            notas[i][3] = soma / 3;
        }
    }

    public void lerDisciplinas(){
    
        for (String disciplina : disciplinas){
            System.out.println(disciplina);
        }
        
        System.out.println();
    }
    
    public void lerNotas() {
      
        System.out.println("Notas:\t\t\tNota 1\t\tNota2\t\tNota 3\t\tMedia");
        
        for(int i=0;i<3;i++){
            System.out.print(disciplinas[i] + ":\t\t");
            for(int j=0;j<4;j++){
                System.out.print(notas[i][j] + "\t\t");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public void verificarAprovacao(){
        
        for(int i=0;i<3;i++){
            if(notas[i][3] >= 7.0){
                System.out.println("Aprovado em " + disciplinas[i]);
            }
            else{
                System.out.println("Reprovado em " + disciplinas[i]);
            }
        }
        
        System.out.println();
    }
    
    public void mostrarInformacoes(){
        
        System.out.println("Informacoes do Aluno: ");
        
        System.out.println("Nome: " + this.nome);
        System.out.println("Matricula: " + this.matricula);
        System.out.println("Curso: " + this.curso);
        
        System.out.println();
    }
}
