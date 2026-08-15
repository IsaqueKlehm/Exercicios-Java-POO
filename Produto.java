package exerciciopoo;

public class Produto implements Vendaval{
    private String nome;
    private double precoUnitario;

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getPrecoUnitario() {
        return precoUnitario;
    }
    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    @Override
    public void aplicarDesconto(double prcentualDesconto) {
        precoUnitario -= precoUnitario*(prcentualDesconto/100);
        System.out.println("Preço Unitario com Desconto"+precoUnitario);
    }

    

    



    
}
