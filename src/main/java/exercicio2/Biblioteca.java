package exercicio2;

import java.util.ArrayList;

public class Biblioteca {

    private String nome;
    private ArrayList<Livro> livros;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.livros = new ArrayList<Livro>();
    }
    
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void listarLivros() {
        System.out.println("Livros da Biblioteca:");

        for(int i=0;i<livros.size();i++){
            Livro livro = livros.get(i);
            System.out.println((i + 1) + ": " + livro.getTitulo());
        }
    }

    public void adicionarLivro(Livro livro) {
        this.livros.add(livro);
    }
    
}
