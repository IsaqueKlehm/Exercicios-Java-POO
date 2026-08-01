package exerciciopoo;

public class PrincipalContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        ContaBancaria conta2 = new ContaBancaria();

        conta.setNumeroConta(123);
        conta.setSaldo(1500);
        conta.titular = "Klehm";

        System.out.println("Titular da conta: "+conta.titular);
        System.out.println("Numero da conta: "+conta.getNumeroConta()); 
        System.out.println("Saldo da conta: R$"+conta.getSaldo());    
        
        conta2.setNumeroConta(12123);
        conta2.setSaldo(1000000000);
        conta2.titular = "Isaque";

        System.out.println("Titular da conta: "+conta2.titular);
        System.out.println("Numero da conta: "+conta2.getNumeroConta()); 
        System.out.println("Saldo da conta: R$"+conta2.getSaldo());  

    }   
}
