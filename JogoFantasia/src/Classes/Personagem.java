package Classes;

import java.util.HashMap;
import java.util.Map;
import Interface.*;
import Dano.*;
import Armas.*;
import Classes.*;
public abstract class Personagem {
    protected String nome;
    protected int vida;
    protected Arma_IF arma;
    protected Map<TipoDano, Double> resistencias = new HashMap<>();
    int tamanho = 1;
    public Personagem(String nome) {
        this.nome = nome;
        this.vida = 100;
        inicializarResistencias();
    }

    protected void inicializarResistencias() {
        // padrao
        for (TipoDano t : TipoDano.values()) {
            resistencias.put(t, 0.0);
        }
    }

    public void setArma(Arma_IF arma) {
        this.arma = arma;
    }

    public String getNome() {
        return nome;
    }

    public int getVida() {
        return vida;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void atacar(Personagem alvo) {
        if (arma == null) {
            InOut.MsgDeInformacao("⚠️ INFORMAÇÃO", "⚔️ " + nome + " está desarmado e não pode atacar!");
            return;
        }
        String inicioAtaque = "⚔️ " + nome.toUpperCase() + " parte para o ataque! ⚔️\n\n"
                + "🎯 Alvo: " + alvo.getNome() + "\n"
                + "🪓 Arma utilizada: " + arma.getNome();
        InOut.MsgDeInformacao("🔥 ATAQUE DE " + nome.toUpperCase(), inicioAtaque);
        Dano dano = arma.usarArma();
        String resultado = "💥 Golpe lançado com sucesso! 💥\n\n"
                + "💣 Tipo de dano: " + dano.getTipo().toString().toUpperCase() + "\n"
                + "💫 Força base: " + dano.getValor() + "\n"
                + "🧮 Dano adicional aleatório será calculado na defesa.";
        InOut.MsgDeInformacao("🎯 RESULTADO DO ATAQUE DE " + nome.toUpperCase(), resultado);
        alvo.receberDano(dano);
    }


    public void receberDano(Dano dano) {
        double resistencia = resistencias.getOrDefault(dano.getTipo(), 0.0);
        int danoDado = (int)(Math.random() * (dano.getValor() / 2));
        int danoBruto = (int)(dano.getValor()) + danoDado;
        int danoFinal = (int)(danoBruto * (1 - resistencia));


        if (chances_de_desviar()) {

            String msg = "💥 " + nome.toUpperCase() + " foi atingido! 💥\n\n"
                    + "🩸 Tipo de dano: " + dano.getTipo().toString().toUpperCase() + "\n"
                    + "🛡️ Resistência: " + String.format("%.0f", resistencia * 100) + "%\n"
                    + "⚔️ Dano bruto: " + danoBruto + "\n"
                    + "💔 Dano final sofrido: " + danoFinal + "\n\n"
                    + "❤️ Vida restante: " + vida;
            InOut.MsgDeInformacao("🛡️ DEFESA DE " + nome.toUpperCase(), msg);
            vida -= danoFinal;
            if (vida < 0) vida = 0;
        } else {
            InOut.MsgDeInformacao(getNome() + " Desviou com sucesso!",
                    getNome() + " conseguiu desviar do ataque com sucesso");
        }
    }

    public boolean chances_de_desviar() {

        int chanceBase = 50; // chance padrão de 50%
        int bonus = tamanho * 10; // cada ponto de tamanho adiciona 10% de chance
        int chanceFinal = Math.min(chanceBase + bonus, 95); // limite de 95%

        int rolagem = (int)(Math.random() * 100) + 1;

        return rolagem <= chanceFinal;
    }

}
