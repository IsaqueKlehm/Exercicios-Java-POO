package exerciciopoo;

public class TesteCarro {
    public static void main(String[] args) {
        Carro meuCarro = new Carro();

        meuCarro.definirModelo("Sedan");
        meuCarro.definirPrecos(30000, 32000, 35000);
        meuCarro.exibirInfo();
    }
}
