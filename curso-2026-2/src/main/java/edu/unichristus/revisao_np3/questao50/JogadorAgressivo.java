package edu.unichristus.revisao_np3.questao50;

public class JogadorAgressivo extends Jogador {
    private int multiplicadorAtaque;

    public JogadorAgressivo(int multiplicadorAtaque, int id, String nome) {
        super(id, nome);
        this.multiplicadorAtaque = multiplicadorAtaque;
    }

    @Override
    public String getEstrategia() {
        return "Jogador Agressivo";
    }

    @Override
    public int jogar(Carta carta) {
        return carta.getValor() * multiplicadorAtaque;
    }

    @Override
    public String getDescricaoJogada() {
        return "Jogada Agressiva: valor * multiplicador!";
    }
}
