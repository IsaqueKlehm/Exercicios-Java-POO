package exerciciopoo;

public class PrincipalIdadePessoa {
    public static void main(String[] args) {



        IdadePessoa pessoa = new IdadePessoa();
        pessoa.setIdade(18);
        pessoa.setNome("Isaque");

        System.out.println("Olá "+pessoa.getNome());
        System.out.println("Sua idade atual é "+pessoa.getIdade()+" anos");
        System.out.println("E você é "+ pessoa.maiormenor());
    }


    
}
