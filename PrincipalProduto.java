package exerciciopoo;

public class PrincipalProduto{
    public static void main(String[] args) {
        Produto produto = new Produto();

        produto.setNome("Maçã");
        produto.setPreco(9.90);
  

        System.out.println("O preço da "+ produto.getNome() + " é de R$"+produto.getPreco());
        System.out.println(String.format("Desconto de R$%.2f",produto.aplicarDesconto(10)));
    }
}