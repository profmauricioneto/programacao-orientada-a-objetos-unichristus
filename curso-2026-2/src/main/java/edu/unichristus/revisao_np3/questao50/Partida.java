package edu.unichristus.revisao_np3.questao50;

import java.util.List;

public class Partida {
    private static int totalPartidas;
    private int numero;
    private Baralho baralho;
    private List<Jogador> jogadores;
    private int rodadaAtual;
    private boolean encerrada;

    public Partida (int numero, List<Jogador> jogadores) {
        if (jogadores.size() < 2) {
            throw new IllegalArgumentException("Número mínimo de jogadores é 2!");
        }
        this.numero = numero;
        this.jogadores = jogadores;
        this.encerrada = false;
        addPartida();
    }

    public void iniciar() {
        // todo!
    }

    public void jogarRodada() {
        // todo!
    }

    public Jogador getVencedor()
    {
        int pontuacaoMaior = -1;
        Jogador jogador = null;
        for (Jogador j: jogadores) {
            if (j.getPontuacao() > pontuacaoMaior) {
                pontuacaoMaior = j.getPontuacao();
                jogador = j;
            }
        }
        return jogador;
    }

    public static int getTotalPartidas() {
        return totalPartidas;
    }

    private static void addPartida () {
        totalPartidas++;
    }
}
