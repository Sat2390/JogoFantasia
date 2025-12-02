package Classes;

import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;

public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome);
        tamanho = 0;
        resistencias.put(TipoDano.MAGICO, 0.5);
        resistencias.put(TipoDano.FOGO, 0.3);
        resistencias.put(TipoDano.CORTANTE, -0.3);
        resistencias.put(TipoDano.CONTUNDENTE, -0.2);
    }
}
