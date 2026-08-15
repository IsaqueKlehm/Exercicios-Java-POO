package exerciciopoo;

public class ConversorMoeda implements ConversaoFinanceira {

    @Override
    public double converterDolarParaReal(double real) {
        double dolar = 5.20;
        return real*dolar;
    }
    
    
    
}

