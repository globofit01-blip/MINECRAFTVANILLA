package br.com.globofit.vanillaevolution.progress;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class PlayerProgress {
    public static final Codec<PlayerProgress> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.INT.fieldOf("arvoresCortadas")
                            .forGetter(PlayerProgress::getArvoresCortadas),

                    Codec.INT.fieldOf("troncosQuebrados")
                            .forGetter(PlayerProgress::getTroncosQuebrados),

                    Codec.INT.fieldOf("nivelMadeireiro")
                            .forGetter(PlayerProgress::getNivelMadeireiro)

            ).apply(instance, PlayerProgress::new));

    private int arvoresCortadas;
    private int troncosQuebrados;
    private int nivelMadeireiro;

    public PlayerProgress() {
    }

    public PlayerProgress(int arvoresCortadas, int troncosQuebrados, int nivelMadeireiro) {
        this.arvoresCortadas = arvoresCortadas;
        this.troncosQuebrados = troncosQuebrados;
        this.nivelMadeireiro = nivelMadeireiro;
    }

    public void adicionarArvore() {
        arvoresCortadas++;
    }

    public void adicionarTroncos(int quantidade) {
        troncosQuebrados += quantidade;
    }

    public void copiarDe(PlayerProgress outro) {
        this.arvoresCortadas = outro.arvoresCortadas;
        this.troncosQuebrados = outro.troncosQuebrados;
        this.nivelMadeireiro = outro.nivelMadeireiro;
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