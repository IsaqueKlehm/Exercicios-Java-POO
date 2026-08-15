package exerciciopoo;

public class TabuadaMultiplicacao implements Tabuada{

    @Override
    public void mostrarTabuada(int numero) {
        System.out.println("Tabuada de "+ numero);
        for (int i = 0; i<=10; i++){
            System.out.println(numero +" * " +i +" = "+ numero*i);
        }
        
    }
    
    
}
