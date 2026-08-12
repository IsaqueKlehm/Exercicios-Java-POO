package exerciciopoo;

public class NumerosPrimos {
    public boolean verificarPrimalidade(int numero){
        if(numero <= 1){
            return false;
        }
        for (int i = 2; i*i <= numero; i++){ // vai testar a raiz quadrada
            if (numero % i == 0){
                return false;
            }
        }
        return true;
    }

    public void listarPrimos(int limiteSuperior){
        System.out.println("Números Primos até " +limiteSuperior + ": ");
        for (int i = 2; i<= limiteSuperior; i++){
            if (verificarPrimalidade(i)){
                System.out.println(i +" ");
            }
        }
        System.out.println();
    }
}
