package exerciciopoo;

public class ConversorTemperaturaPadrao implements ConversorTemperatura{

    @Override
    public void celsiusParaFahrenheit(double grauCelsiu) {
        double fah = (grauCelsiu*9/5)+32;
        System.out.println(fah+"°F");
        
    }

    @Override
    public void fahrenheitParaCelsius(double grauFahrenheit) {
        double celsiu = (grauFahrenheit-32)*5/9;
        System.out.println(celsiu+"°C");
        
    }
    

    
}
