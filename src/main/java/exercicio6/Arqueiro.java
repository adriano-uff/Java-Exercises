package exercicio6;

public class Arqueiro extends Personagem implements HabilidadeEspecial {

    public Arqueiro(String nome, int nivel) {
        super(nome, nivel);
    }
    
    @Override
    public void atacar(){
        System.out.println("Arqueiro " + this.nome + " dispara uma flecha precisa!");
    }
    
    @Override
    public void usarHabilidadeEspecial(){
        System.out.println("Arqueiro usa Flecha Explosiva!");
    }

}
