package Classes;

import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;

public class General extends Personagem {
    public General(String nome) {
        super(nome);
        resistencias.put(TipoDano.PROJETIL, 0.3);
        resistencias.put(TipoDano.CONTUNDENTE, -0.3);
    }
}
