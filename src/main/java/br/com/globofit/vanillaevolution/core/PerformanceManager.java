package br.com.globofit.vanillaevolution.core;

public final class PerformanceManager {

    public static final int MAX_BLOCOS = 256;

    public static final int MAX_FOLHAS = 512;

    public static final int RAIO_BUSCA = 12;

    private PerformanceManager() {
    }

    public static boolean excedeuLimite(int quantidade) {
        return quantidade >= MAX_BLOCOS;
    }

}