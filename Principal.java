package exerciciopoo;

public class Principal {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa();
        pessoa.saudacao();

// -----------

        Calculadora calculo = new Calculadora();
        System.out.println(calculo.dobro(2));

// -----------
        Musica musica = new Musica();
        musica.titulo = "Lamento";
        musica.artista = "Tim Maia";
        musica.anoDeLancamento = 2000;
        musica.calculoAvaliacao(2);
        musica.calculoAvaliacao(8);

        String texto = musica.fichatecnica();
        System.out.println(texto);

// -----------
        Carro meucarro = new Carro();

        meucarro.modeloDoCarro = "Corolla Fielder";
        meucarro.corDoCarro = "Prata";
        meucarro.anoDoCarro = 2005;

        String informacoes = meucarro.fichaTecnicaDoCarro();
        System.out.println(informacoes);


// -----------

        Aluno aluno = new Aluno();

        aluno.nome = "Joaquim";
        aluno.idade = 10;

        String informacoesAluno = aluno.informacoesDoAluno();
        System.out.println(informacoesAluno);
    }
}
