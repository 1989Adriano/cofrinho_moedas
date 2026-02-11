package cofrinho;

public class Real extends Moeda {

    // Construtor
    public Real(double valor){
        super(valor);
    }    

    @Override
    public void info(){
        // Valor convertido para mostrar ao usuário.
        System.out.printf("O Valor Real para Real: R$ %.2f\n", valor);
        System.out.printf("O Valor convertido: R$ %.2f\n", converter()); 
        System.out.println();
    }

    @Override
    public double converter(){
        return valor;
    }
}
