package Classes;

import Dano.TipoDano;

public class LutadorDeSumo extends Personagem {
    public LutadorDeSumo(String nome) {
        super(nome);
        resistencias.put(TipoDano.CONTUNDENTE, 0.3);
        resistencias.put(TipoDano.PROJETIL, 0.3);
    }
}
