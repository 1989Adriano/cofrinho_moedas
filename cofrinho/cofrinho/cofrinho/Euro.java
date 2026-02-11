package cofrinho;

public class Euro extends Moeda{
   
    // Construtor
    public Euro(double valor){
        super(valor);
    }    

    @Override
    public void info(){
        // Valor convertido para mostrar ao usuário.
        System.out.printf("O Valor Euro para Real: EUR %.2f\n", valor);
        System.out.printf("O Valor convertido para Real: R$ %.2f\n", converter());
        System.out.println();
    }

    @Override
    public double converter(){       
        return valor * 6.14;   // valor do Euro em novembro 2025
    } 
}
