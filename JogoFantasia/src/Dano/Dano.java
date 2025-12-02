package Dano;

public class Dano {
    private int valor;
    private TipoDano tipo;

    public Dano(int valor, TipoDano tipo) {
        this.valor = valor;
        this.tipo = tipo;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public TipoDano getTipo() {
        return tipo;
    }

}
