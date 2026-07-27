package br.com.globofit.vanillaevolution.progress;

public class PlayerProgress {

    private int arvoresCortadas;
    private int troncosQuebrados;
    private int nivelMadeireiro;

    public void adicionarArvore() {
        arvoresCortadas++;
    }

    public void adicionarTroncos(int quantidade) {
        troncosQuebrados += quantidade;
    }

    public int getArvoresCortadas() {
        return arvoresCortadas;
    }

    public int getTroncosQuebrados() {
        return troncosQuebrados;
    }

    public int getNivelMadeireiro() {
        return nivelMadeireiro;
    }

    public void setNivelMadeireiro(int nivelMadeireiro) {
        this.nivelMadeireiro = nivelMadeireiro;
    }
}