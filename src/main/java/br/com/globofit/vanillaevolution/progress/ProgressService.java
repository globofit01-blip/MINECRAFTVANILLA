package br.com.globofit.vanillaevolution.progress;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public final class ProgressService {

    private ProgressService() {
    }

    public static void registrarArvore(ServerPlayer player, int troncos) {

        PlayerProgress progresso = ProgressManager.get(player.getUUID());

        progresso.adicionarArvore();
        progresso.adicionarTroncos(troncos);

        int antigoNivel = progresso.getNivelMadeireiro();
        int novoNivel = SkillCalculator.calcularNivelMadeireiro(progresso);

        if (novoNivel > antigoNivel) {

            progresso.setNivelMadeireiro(novoNivel);

            player.sendSystemMessage(
                    Component.literal("§6🌳 Madeireiro nível " + novoNivel + " alcançado!")
            );
        }
    }
}