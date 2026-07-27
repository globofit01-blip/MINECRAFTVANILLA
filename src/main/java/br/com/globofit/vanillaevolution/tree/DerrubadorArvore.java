package br.com.globofit.vanillaevolution.tree;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import java.util.Set;

public final class DerrubadorArvore {

    private DerrubadorArvore() {
    }

    public static void derrubar(ServerLevel level, Set<BlockPos> blocos) {

        for (BlockPos pos : blocos) {

            level.destroyBlock(pos, true);

        }

    }

}