package exerciciopoo;

public class Principal {

    static public void precofinal(Calculavel cal){
          System.out.println(cal.calcularPrecoFinal());  
    }

    public static void main(String[] args) {

        ConversorMoeda conversor = new ConversorMoeda();

        double total = conversor.converterDolarParaReal(20);
        System.out.println(String.format("Você tem R$%.2f", total));          
        

// -----------

        CalculadoraSalaRetangular calculadoraSalaRetangular = new CalculadoraSalaRetangular();

        calculadoraSalaRetangular.calcularArea(5, 8);
        calculadoraSalaRetangular.calcularPerimetro(5, 8);
        

// -----------

        TabuadaMultiplicacao tabuadaMultiplicacao = new TabuadaMultiplicacao();
        tabuadaMultiplicacao.mostrarTabuada(10); 


// -----------

        ConversorTemperaturaPadrao conversorTemperaturaPadrao = new ConversorTemperaturaPadrao();

        conversorTemperaturaPadrao.celsiusParaFahrenheit(100);
        conversorTemperaturaPadrao.fahrenheitParaCelsius(32);        


// -----------

        Livro livro = new Livro();
        ProdutoFisico produtoFisico = new ProdutoFisico();

        precofinal(produtoFisico);
        precofinal(livro);


// -----------

        Servico servico = new Servico();

        servico.setPrecoHora(10);
        servico.aplicarDesconto(10);
        double precoTotal = servico.calcularPrecoTotal(100);

        Produto produto = new Produto();
        produto.setPrecoUnitario(10);
        produto.setNome("Livro");
        
        produto.aplicarDesconto(10);

        System.out.println(precoTotal);






    }
}
