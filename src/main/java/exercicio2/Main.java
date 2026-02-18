package exercicio2;

public class Main {

    public static void main(String[] args) {
        
        Autor autor1 = new Autor("JK Rowling");
        Editora editora1 = new Editora("Editora");
        Biblioteca biblioteca1 = new Biblioteca("Biblioteca de Magia");
        
        Livro livro1 = new Livro("Harry Potter e a Pedra Filosofal",autor1,editora1);
        Livro livro2 = new Livro("Harry Potter e a Ordem da Fenix",autor1,editora1);
        Livro livro3 = new Livro("Harry Potter e o Calice de Fogo",autor1,editora1);
        
        biblioteca1.adicionarLivro(livro1);
        biblioteca1.adicionarLivro(livro2);
        biblioteca1.adicionarLivro(livro3);
        
        biblioteca1.listarLivros();
    }
}
