package br.com.ifsul.campominado;

import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        String nomeJogador = JOptionPane.showInputDialog(null, "Digite seu nome:", "Campo Minado", JOptionPane.QUESTION_MESSAGE);
        if (nomeJogador == null || nomeJogador.trim().isEmpty()) {
            nomeJogador = "Jogador Anônimo";
        }

        Interface tela = new Interface(nomeJogador);
        CampoMinado campo = new CampoMinado(tela);
        tela.setCampoMinado(campo);
    }
}
