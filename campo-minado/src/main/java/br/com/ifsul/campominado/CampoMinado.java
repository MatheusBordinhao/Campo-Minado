package br.com.ifsul.campominado;

import java.util.Random;

public class CampoMinado {
    private Interface inter;
    private int[][] tela;
    private final int TAMANHO = 9;
    private final int BOMBAS = 10;

    public CampoMinado(Interface inter) {
        this.inter = inter;
        tela = new int[TAMANHO][TAMANHO];

        inicializaTela();
        inter.setCampoMinado(this);
    }

    public void setInterface(Interface inter) {
        this.inter = inter;
        inter.setCampoMinado(this);
    }

    public void posicaoEscolhida(int linha, int coluna) {
        if (tela[linha][coluna] == -1) {
            inter.clicouBomba(tela);
        } else if (tela[linha][coluna] == 0) {
            inter.clicouVazio(linha, coluna, tela);
        } else {
            inter.clicouNumero(linha, coluna, tela[linha][coluna]);
        }
    }

    public void reinicia() {
        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                tela[i][j] = 0;
            }
        }

        inicializaTela();
        inter.setCampoMinado(this);
    }

    public void inicializaTela() {
        Random rand = new Random();
        int bombasColocadas = 0;

        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                tela[i][j] = 0;
            }
        }

        while (bombasColocadas < BOMBAS) {
            int linha = rand.nextInt(TAMANHO);
            int coluna = rand.nextInt(TAMANHO);
            if (tela[linha][coluna] != -1) {
                tela[linha][coluna] = -1;
                bombasColocadas++;
            }
        }

        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                if (tela[i][j] == -1)
                    continue;
                int bombasAoRedor = 0;

                for (int x = -1; x <= 1; x++) {
                    for (int y = -1; y <= 1; y++) {
                        int ni = i + x;
                        int nj = j + y;
                        if (ni >= 0 && ni < TAMANHO && nj >= 0 && nj < TAMANHO) {
                            if (tela[ni][nj] == -1)
                                bombasAoRedor++;
                        }
                    }
                }
                tela[i][j] = bombasAoRedor;
            }
        }
    }

    public void imprimeTela() {
        for (int i = 0; i < TAMANHO; i++) {
            for (int j = 0; j < TAMANHO; j++) {
                if (tela[i][j] == -1) {
                    System.out.print(" * ");
                } else {
                    System.out.print(" " + tela[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public int[][] getTela() {
        return tela;
    }
}
