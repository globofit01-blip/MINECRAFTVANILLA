package br.com.globofit.vanillaevolution.core.util;

/**
 * Centraliza constantes utilizadas em todo o projeto.
 * Evita números "mágicos" espalhados pelo código.
 */
public final class Constantes {

    private Constantes() {
        // Impede instanciação.
    }

    /**
     * Quantidade máxima de blocos que um scanner pode visitar.
     */
    public static final int MAX_BLOCOS_ESCANEADOS = 256;

    /**
     * Distância máxima de procura inicial.
     */
    public static final int DISTANCIA_MAXIMA = 64;

    /**
     * Versão atual do mod.
     */
    public static final String VERSAO = "0.1.0-alpha";

    /**
     * Nome oficial do mod.
     */
    public static final String NOME_MOD = "Vanilla Evolution";

}