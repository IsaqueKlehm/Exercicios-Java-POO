package exerciciopoo;

public class ContaBancaria {
    protected double saldo;
    
    public double getSaldo() {
        return saldo;
    }


    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double depositar(double deposito){
        this.saldo += deposito;
        return saldo;
    }

    public double sacar(double saque){
        if (saque > saldo){
            System.out.println("Você não tem saldo suficiente!");
        }else{
            saldo -= saque;
            System.out.println("Dinheiro sacado com sucesso!");
        }
        return saldo;
    }

    public void consultarSaldo(){
        System.out.println("Saldo da Conta: "+ saldo);
    }


    
}
