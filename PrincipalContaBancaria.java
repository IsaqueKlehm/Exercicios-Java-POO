package exerciciopoo;

public class PrincipalContaBancaria {
    public static void main(String[] args) {

        ContaCorrente contaCorrente = new ContaCorrente();

        contaCorrente.depositar(1000);
        contaCorrente.sacar(500);
        contaCorrente.cobrarTarifaMensal();
        contaCorrente.consultarSaldo();
    }   
}
