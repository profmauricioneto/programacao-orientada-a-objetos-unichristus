package edu.unichristus.revisao_np3.questao50;

import java.util.List;

public class Baralho {
    private static int totalBaralho;
    private List<Carta> cartas;

    public Baralho (List<Carta> cartas) {
        if (cartas.size() > 52) {
            throw new IllegalArgumentException("Maáximo de 52 cartas por baralho!");
        }
        this.cartas = cartas;
    }

    public void embaralhar() {
        this.cartas.stream().unordered();
    }

    public List<Carta> distribuir(int quantidade) {
        return this.cartas.subList(0, quantidade);
    }

    public int cartasRestantes() {
        return this.cartas.size();
    }

    public static int getTotalBaralhos() {
        return totalBaralho;
    }

}
