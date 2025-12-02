package Classes;

import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;

public class Personagem_Draconico extends Personagem {

    public Personagem_Draconico(String nome) {
        super(nome);
        // aumenta a resistência a fogo
        double resistenciaFogo = resistencias.getOrDefault(TipoDano.FOGO, 0.0);
        resistencias.put(TipoDano.FOGO, resistenciaFogo + 0.10);
    }

    @Override
    public void atacar(Personagem alvo) {
        if (arma == null) {
            InOut.MsgDeInformacao("INFORMAÇÃO", nome + " está desarmado!");
            return;
        }

        // pega o dano base
        Dano dano = arma.usarArma();

        // aumenta o dano de fogo
        if (dano.getTipo() == TipoDano.FOGO) {
            int valorOriginal = dano.getValor();
            int valorAumentado = (int) (valorOriginal * 1.15);
            dano.setValor(valorAumentado);

            InOut.MsgDeInformacao("PODER DRACÔNICO 🔥",
                    nome + " canalizou seu poder dracônico, aumentando o dano de fogo!\n" +
                            "Dano aumentado de " + valorOriginal + " → " + valorAumentado);
        }

        InOut.MsgDeInformacao("ATAQUE DE " + nome,
                nome + " atacou " + alvo.getNome() + " com " + arma.getNome() +
                        "\n(" + dano.getTipo() + " - " + dano.getValor() + " de dano)");
        alvo.receberDano(dano);
    }

    public void voar() {
        InOut.MsgDeInformacao("Voo dracônico", nome + " alçou voo e sobrevoa o campo de batalha!");
        // NAO USADO mas ta aqui :)
    }
}
