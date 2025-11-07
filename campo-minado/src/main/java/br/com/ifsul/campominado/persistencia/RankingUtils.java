package br.com.ifsul.campominado.persistencia;

import java.util.List;

public class RankingUtils {
    public static void imprimirRanking(PartidaDAO dao) {
        System.out.println("=================== Ranking de Partidas ===================");
        List<Partida> partidas = dao.listarPartidas();
        for (Partida p : partidas) {
            System.out.println("Jogador: " + p.getNomeJogador() + ", Tempo: " + p.getTempo() + "ms, Resultado: " + p.getResultado());
        }
        System.out.println("===========================================================");
    }
}
