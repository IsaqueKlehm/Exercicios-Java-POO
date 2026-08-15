package exerciciopoo;

public class ProdutoFisico implements Calculavel{

    @Override
    public double calcularPrecoFinal() {

        double preco = 150;
        double porcentagem = 15;
        double taxa = 0;
        double desconto = 0;

        desconto = preco*(porcentagem/100);
        preco -= desconto;
        taxa = preco*(porcentagem/100);
        preco += taxa;

        return preco;
    }
    
}
