package br.com.globofit.vanillaevolution.progress.reward;

import net.minecraft.server.level.ServerPlayer;

public interface Reward {

    void aplicar(ServerPlayer player);

}