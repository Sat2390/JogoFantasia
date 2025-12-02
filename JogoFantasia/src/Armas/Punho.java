package Armas;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;
public class Punho implements Arma_IF {
    public Dano usarArma() {
        return new Dano(1, TipoDano.CONTUNDENTE);
    }

    public String getNome() {
        return "Punho";
    }
}
