package br.com.ifsul.campominado.persistencia;

import java.util.ArrayList;
import java.util.List;

public class PartidaDAO {
    private static List<Partida> partidas = new ArrayList<>();

    public void salvarPartida(Partida partida) {
        partidas.add(partida);
        System.out.println("Partida salva: Jogador: " + partida.getNomeJogador() + ", Tempo: " + partida.getTempo() + "ms, Resultado: " + partida.getResultado());
    }

    public List<Partida> listarPartidas() {
        return partidas;
    }
}
