package exerciciopoo;

public class Aluno {
    String nome;
    int idade;

    String informacoesDoAluno(){
    return String.format("""
        Informações do Aluno

        Nome do Aluno: %s
        Idade do Aluno: %d
    """,nome, idade);
    
    }
}
