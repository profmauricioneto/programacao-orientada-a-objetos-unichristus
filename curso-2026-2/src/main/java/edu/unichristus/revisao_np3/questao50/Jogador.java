package edu.unichristus.revisao_np3.questao50;

import java.util.ArrayList;
import java.util.List;

public abstract class Jogador implements Jogavel {
    public static int totalJogadores;
    private int id;
    private String nome;
    private List<Carta> mao;
    private int pontuacao;

    public Jogador(int id, String nome) {
        if (id == 0) {
            throw new IllegalArgumentException("id não pode ser zero.");
        }

        if (nome.isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio!");
        }
        this.id = id;
        this.nome = nome;
        this.mao = new ArrayList<>();
        this.pontuacao = 0;
        adicionarJogador();
    }

    public void receberCarta(Carta carta) {
        this.mao.add(carta);
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public String getNome() {
        return nome;
    }

    private static void adicionarJogador() {
        totalJogadores++;
    }

    public static int getTotalJogadores() {
        return totalJogadores;
    }

    public abstract String getEstrategia();
    public abstract int jogar(Carta carta);
}
