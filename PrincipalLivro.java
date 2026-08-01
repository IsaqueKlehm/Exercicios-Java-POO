package exerciciopoo;

public class PrincipalLivro {
    public static void main(String[] args) {
        Livro livro = new Livro();

        livro.setAutor("Maurício de Souza");
        livro.setTitulo("Turma da Mônica");

        livro.exibirDetalher();
    }
}
