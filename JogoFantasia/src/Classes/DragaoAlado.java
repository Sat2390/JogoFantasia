package Classes;

import Dano.TipoDano;

import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;

public class DragaoAlado extends Personagem {
    public DragaoAlado(String nome) {
        super(nome);
        tamanho = 4;
        resistencias.put(TipoDano.FOGO, 0.7);
        resistencias.put(TipoDano.CORTANTE, 0.2);
        resistencias.put(TipoDano.MAGICO, -0.5);
    }
}
