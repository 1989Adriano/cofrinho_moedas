package cofrinho;

public abstract class Moeda {
    
    // Atributo
    protected double valor;

    // Construtor
    public Moeda(double valor){
        this.valor = valor;
    }

    public abstract void info();
    public abstract double converter();
}
