package Armas;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;
public class Fogo implements Arma_IF {
    public Dano usarArma() {
        return new Dano(30, TipoDano.FOGO);
    }

    public String getNome() {
        return "Sopro de fogo";
    }
}
