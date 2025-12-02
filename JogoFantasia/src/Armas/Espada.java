package Armas;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;
public class Espada implements Arma_IF {
    public Dano usarArma() {
        return new Dano(20, TipoDano.CORTANTE);
    }

    public String getNome() {
        return "Espada";
    }
}
