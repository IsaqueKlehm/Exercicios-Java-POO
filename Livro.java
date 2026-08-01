package exerciciopoo;

public class Livro {
    private String autor;
    private String titulo;

    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void exibirDetalher(){
        System.out.println(autor);
        System.out.println(titulo);
    }

    
}
