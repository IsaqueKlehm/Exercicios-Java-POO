package exerciciopoo;

public class Mercado {
    private String nome;
    private int dataAbertura;
    private String categoria;
    private boolean status;

    public boolean isStatus() {
        return status;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getDataAbertura() {
        return dataAbertura;
    }
    public void setDataAbertura(int dataAbertura) {
        this.dataAbertura = dataAbertura;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void abertoFechado(){
        if (this.status == true){
            System.out.println("O mercado está aberto!");
        }else{
            System.out.println("O mercado está fechado");
        }
    }
    
}
