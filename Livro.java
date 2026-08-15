package exerciciopoo;

public class Livro implements Calculavel{

    @Override
    public double calcularPrecoFinal() {
        double preco = 200;
        double porcentagem = 12;
        double taxa = 0;
        double desconto = 0;

        desconto = preco*(porcentagem/100);
        preco -= desconto;
        taxa = preco*(porcentagem/100);
        preco += taxa;

        return preco;
    }


    
}
