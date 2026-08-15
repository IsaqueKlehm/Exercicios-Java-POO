package exerciciopoo;

public class TesteNumerosPrimos {
    public static void main(String[] args) {

        VerificadorPrimo verificador = new VerificadorPrimo();
        verificador.verificarSeEhPrimo(100);

        GeradorPrimo gerador = new GeradorPrimo();
        gerador.gerarProximoPrimo(17);


        NumerosPrimos numerosPrimos = new NumerosPrimos();
        numerosPrimos.listarPrimos(200);
    }
}
