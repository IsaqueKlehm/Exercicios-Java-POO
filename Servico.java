package exerciciopoo;

public class Servico implements Vendaval{
    private String descricao;
    private double precoHora;
    
    public String getDescricao() {
        return descricao;
    }
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
    public double getPrecoHora() {
        return precoHora;
    }
    public void setPrecoHora(double precoHora) {
        this.precoHora = precoHora;
    }

    @Override
    public double calcularPrecoTotal(int quantidade) {
        return precoHora*quantidade;
    }

    @Override
    public void aplicarDesconto(double prcentualDesconto) {
        precoHora -= precoHora*(prcentualDesconto/100);
        
    }

    

    
}
