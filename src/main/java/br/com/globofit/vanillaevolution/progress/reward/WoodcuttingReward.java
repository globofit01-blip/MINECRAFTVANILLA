package br.com.globofit.vanillaevolution.progress.reward;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

public class WoodcuttingReward implements Reward {

    @Override
    public void aplicar(ServerPlayer player) {

        player.sendSystemMessage(
                Component.literal("§aRecompensas do Madeireiro serão implementadas em breve.")
        );
    }
}