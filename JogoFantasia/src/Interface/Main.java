package Interface;

import Armas.*;
import Classes.*;

public class Main {
    public static void main(String[] args) {
        InOut.MsgDeInformacao("Arena", "Bem-vindo ao jogo de combate!");

        Personagem jogador1 = criarPersonagem("Jogador 1");
        Personagem jogador2 = criarPersonagem("Jogador 2");

        InOut.MsgDeInformacao("Combate", jogador1.getNome() + " VS " + jogador2.getNome());
        
        while (jogador1.estaVivo() && jogador2.estaVivo()) {

            if (!jogador1.estaVivo()) break;
            jogador1.atacar(jogador2);
            if (!jogador2.estaVivo()) break;
            jogador2.atacar(jogador1);
        }

        String vencedor = jogador1.estaVivo() ? jogador1.getNome() : jogador2.getNome();
        InOut.MsgDeInformacao("Fim da luta", "O vencedor é: " + vencedor);
    }

    private static Personagem criarPersonagem(String nomeJogador) {
        String nome = "";
        while (nome.isEmpty()) {
            nome = InOut.leString("Digite o nome do " + nomeJogador + ":");
            if (nome.trim().isEmpty()) {
                InOut.MsgDeErro("Erro", "O nome não pode estar vazio!");
            }
        }

        Personagem p = null;
        boolean tipoValido = false;

        String especie = "";
        while (!tipoValido) {
            try {
                // Primeiro, pergunta o tipo base
                especie = InOut.leString("Seu personagem será:\n(Humanoide / Draconico)").toLowerCase();

                switch (especie) {
                    case "humanoide": {
                        // submenu de humanoides
                        String tipo = InOut.leString(
                                "Escolha o tipo de personagem humanoide:\n(Soldado / Mago / General / Lutador de sumo)"
                        ).toLowerCase();

                        switch (tipo) {
                            case "soldado":
                                p = new Soldado(nome);
                                tipoValido = true;
                                break;
                            case "mago":
                                p = new Mago(nome);
                                tipoValido = true;
                                break;
                            case "general":
                                p = new General(nome);
                                tipoValido = true;
                                break;
                            case "lutador de sumo":
                                p = new LutadorDeSumo(nome);
                                tipoValido = true;
                                break;
                            default:
                                throw new IllegalArgumentException("Tipo de personagem humanoide inválido!");
                        }
                        break;
                    }

                    case "draconico": {
                        // submenu dracônico (pode expandir futuramente)
                        String tipo = InOut.leString(
                                "Escolha o tipo de personagem dracônico:\n(Dragao de fogo)"
                        ).toLowerCase();

                        switch (tipo) {
                            case "dragao de fogo":
                                p = new Personagem_Draconico(nome);
                                tipoValido = true;
                                break;
                            default:
                                throw new IllegalArgumentException("Tipo de personagem dracônico inválido!");
                        }
                        break;
                    }

                    default:
                        throw new IllegalArgumentException("Espécie inválida! Digite 'Humanoide' ou 'Draconico'.");
                }
            } catch (IllegalArgumentException e) {
                InOut.MsgDeErro("Erro", e.getMessage());
            } catch (Exception e) {
                InOut.MsgDeErro("Erro inesperado", "Ocorreu um erro: " + e.getMessage());
            }
        }


        boolean armaValida = false;
        Arma_IF arma = new Punho();
        while (!armaValida) {
            try {

                if (especie.equalsIgnoreCase("Humanoide")) {

                    String armaEscolha = InOut.leString("Escolha a arma (Feitiço / Espada / Fuzil):").toLowerCase();
                    switch (armaEscolha) {
                        case "feitico":
                            arma = new Feitico();
                            armaValida = true;
                            break;
                        case "espada":
                            arma = new Espada();
                            armaValida = true;
                            break;
                        case "fuzil":
                            arma = new Fuzil();
                            armaValida = true;
                            break;
                        default:
                            throw new IllegalArgumentException("Tipo de arma inválido!");
                    }
                } else if (especie.equalsIgnoreCase("Draconico")) {
                    String armaEscolha = InOut.leString("Escolha a arma (Feitiço / Fogo / Rabada):").toLowerCase();
                    switch (armaEscolha) {
                        case "feitico":
                            arma = new Feitico();
                            armaValida = true;
                            break;
                        case "fogo":
                            arma = new Fogo();
                            armaValida = true;
                            break;
                        case "rabada":
                            arma = new Rabada();
                            armaValida = true;
                            break;
                        default:
                            throw new IllegalArgumentException("Tipo de arma inválido!");
                    }
                }
                p.setArma(arma);
                armaValida = true;

                InOut.MsgDeInformacao("Criação concluída",
                        p.getNome() + " criado com sucesso como " +
                                p.getClass().getSimpleName() + " com arma " + arma.getNome());
            } catch (IllegalArgumentException e) {
                InOut.MsgDeErro("Erro", e.getMessage());
            } catch (Exception e) {
                InOut.MsgDeErro("Erro inesperado", "Ocorreu um erro: " + e.getMessage());
            }
        }

        return p;
    }
}
