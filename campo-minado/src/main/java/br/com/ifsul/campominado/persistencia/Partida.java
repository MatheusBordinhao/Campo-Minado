package br.com.ifsul.campominado.persistencia;

public class Partida {
    private String nomeJogador;
    private int tempo; // em ms
    private String resultado; // "vitória" ou "derrota"

    public Partida(String nomeJogador, int tempo, String resultado) {
        this.nomeJogador = nomeJogador;
        this.tempo = tempo;
        this.resultado = resultado;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public int getTempo() {
        return tempo;
    }

    public String getResultado() {
        return resultado;
    }
}
