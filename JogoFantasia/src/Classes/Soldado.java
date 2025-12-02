package Classes;

import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;

public class Soldado extends Personagem {
    public Soldado(String nome) {
        super(nome);
        resistencias.put(TipoDano.CORTANTE, 0.1);
        resistencias.put(TipoDano.CONTUNDENTE, 0.1);
        resistencias.put(TipoDano.MAGICO, 0.1);
        resistencias.put(TipoDano.FOGO, 0.1);
        resistencias.put(TipoDano.PROJETIL, 0.1);
    }
}
