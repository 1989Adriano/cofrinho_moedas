package cofrinho;

public class Dolar extends Moeda {

    // Construtor
    public Dolar(double valor){
        super(valor);
    }    

    @Override
    public void info(){
        // Valor convertido para mostrar ao usuário.
        System.out.printf("O Valor Dolar para Real: US$ %.2f\n", valor);
        System.out.printf("O Valor convertido para Real: R$ %.2f\n", converter());
        System.out.println();
    }

    @Override
    public double converter(){       
        return valor * 5.70;   // valor do Dolar em novembro 2025
    }
}

