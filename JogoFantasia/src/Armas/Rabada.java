package Armas;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;

public class Rabada implements Arma_IF {
    public Dano usarArma() {
        return new Dano(25, TipoDano.CONTUNDENTE);
    }

    public String getNome() {
        return "Rabada";
    }
}
