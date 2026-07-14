package exerciciopoo;

public class Carro {
    String modeloDoCarro;
    String corDoCarro;
    int anoDoCarro;

    int idadeCarro(){
        return 2026-anoDoCarro;
    }

    String fichaTecnicaDoCarro(){
        return String.format("""
            Informações do Carro

            Modelo do Carro: %s
            Cor do Carro: %s
            Ano do Carro: %d
            Idade do Carro: %d
        """, modeloDoCarro, corDoCarro, anoDoCarro, idadeCarro());
    }
}
