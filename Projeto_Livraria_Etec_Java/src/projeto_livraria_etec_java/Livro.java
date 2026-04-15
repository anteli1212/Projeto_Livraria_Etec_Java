package projeto_livraria_etec_java;

public class Livro {
    String titulo;
    String autor;
    String editora;
    boolean disponivel;
    
    public Livro(String titulo, String autor, String editora){
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
    }
    
    public void Emprestar(){
        disponivel = false;
    }
    
    public void Devolver(){
        disponivel = true;
    }
}
