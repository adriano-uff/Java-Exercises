package exercicio2;

public class Livro {
    
    private String titulo;
    private Autor autor;
    private Editora editora;

    public Livro(String titulo, Autor autor, Editora editora){
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public Editora getEditora() {
        return editora;
    }

    public void setEditora(Editora editora) {
        this.editora = editora;
    }
  
}
