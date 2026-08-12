package exerciciopoo;

import exerciciopoo.Mercado;

public class Principal2 {
    public static void main(String[] args) {
        Mercado mercado = new Mercado();

        mercado.setNome("Vizinhão");
        mercado.setCategoria("Atacarejo");
        mercado.setDataAbertura(2014);
        mercado.setStatus(false);

        System.out.println(
            String.format(
            "O %s"+" foi fundado em %d e a ele é da categoria %s", 
            mercado.getNome(),
            mercado.getDataAbertura(), 
            mercado.getCategoria()
        ));
            mercado.abertoFechado();
        
        }

    

    
    
}
