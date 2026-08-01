package exerciciopoo;

public class IdadePessoa {
    private String nome;
    private int idade;

    public void setIdade(int idade){
        this.idade = idade;
    } 

    public int getIdade(){
        return idade;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return nome;
    }
    public String maiormenor(){
        if (idade >= 18){
            return String.format("maior de idade");     
        }else{
            return String.format("menor de  idade");
        }
    }
}
