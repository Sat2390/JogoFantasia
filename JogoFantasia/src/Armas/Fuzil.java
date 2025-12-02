package Armas;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;
public class Fuzil implements Arma_IF {
    public Dano usarArma() {
        return new Dano(20, TipoDano.PROJETIL);
    }

    public String getNome() {
        return "Fuzil";
    }
}
