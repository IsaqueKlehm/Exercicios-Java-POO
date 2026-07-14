package exerciciopoo;

public class Musica {
    String titulo;
    String artista;
    int anoDeLancamento;
    double avaliacao;
    double numAvaliacoes;

    void calculoAvaliacao(double nota){
        avaliacao += nota;
        numAvaliacoes++;
    }

    double mediaAvaliacoes(){
        return avaliacao / numAvaliacoes;
    }

    String fichatecnica(){
        String texto = String.format("%s é uma musica do artista %s lançada no ano de %d com um media de avaliações de %.2f", 
        titulo, 
        artista, 
        anoDeLancamento, 
        mediaAvaliacoes());
        
        return texto; 
    }
}