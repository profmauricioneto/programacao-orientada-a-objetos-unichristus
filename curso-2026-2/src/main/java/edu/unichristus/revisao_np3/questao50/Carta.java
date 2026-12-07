package edu.unichristus.revisao_np3.questao50;

public class Carta {
    private int valor;
    private String naipe;
    private boolean virada;

    public Carta(int valor, String naipe) {
        this.valor = valor;
        this.naipe = naipe;
        this.virada = false;
    }

    public int getValor() {
        return valor;
    }

    public String getNaipe() {
        return naipe;
    }

    public void virar() {
        this.virada = true;
    }

    @Override
    public String toString() {
        return "Valor = " + getValor() + " Naipe = " + getNaipe() + "Estado = " + virada;
    }
}
