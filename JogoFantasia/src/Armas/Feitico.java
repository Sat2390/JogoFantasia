package Armas;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;
public class Feitico implements Arma_IF {
    public Dano usarArma() {
        return new Dano(25, TipoDano.MAGICO);
    }

    public String getNome() {
        return "Feitiço";
    }
}
