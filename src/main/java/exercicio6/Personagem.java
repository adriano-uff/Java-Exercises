package exercicio6;

public abstract class Personagem {
    
    protected String nome;
    protected int nivel;

    public Personagem(String nome, int nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }
    
    abstract void atacar();
    
    void exibirStatus(){
        System.out.println("Nome do Personagem: " + this.nome + ", nivel: " + this.nivel);
    }
}
