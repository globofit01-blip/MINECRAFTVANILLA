package br.com.globofit.vanillaevolution.core;

import org.slf4j.Logger;

/**
 * Responsável por inicializar todos os módulos do Vanilla Evolution.
 *
 * Conforme o projeto crescer, novos módulos serão registrados aqui.
 */
public final class Modulos {

    private Modulos() {
        // Impede a criação de instâncias.
    }

    public static void inicializar(Logger logger) {

        logger.info("========================================");
        logger.info(" Vanilla Evolution");
        logger.info(" Inicializando módulos...");
        logger.info("========================================");

        // Em breve:
        // Configuração
        // Sistema de Skills
        // Tree Capitator
        // Vein Miner
        // Builder+
        // Fortress+

        logger.info("Módulos carregados com sucesso!");
    }
}