package exercicio6;

public class Barbaro extends Personagem implements HabilidadeEspecial {

    public Barbaro(String nome, int nivel) {
        super(nome, nivel);
    }

    @Override
    void atacar() {
        System.out.println("Barbaro " + this.nome + " golpeia com machado pesado!");
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println("Barbaro entra em FURIA! Forca aumentada!");
    }
    
}
