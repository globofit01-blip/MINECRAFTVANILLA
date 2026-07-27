package br.com.globofit.vanillaevolution.tree;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;

public final class ValidadorArvore {

    private ValidadorArvore() {
    }

    public static boolean ehArvore(Level level, BlockPos base) {

        int folhas = contarFolhas(level, base);

        return folhas >= 5;

    }

    private static int contarFolhas(Level level, BlockPos base) {

        int quantidade = 0;

        for (int x = -3; x <= 3; x++) {
            for (int y = 0; y <= 8; y++) {
                for (int z = -3; z <= 3; z++) {

                    BlockPos pos = base.offset(x, y, z);

                    if (level.getBlockState(pos).is(BlockTags.LEAVES)) {
                        quantidade++;
                    }

                }
            }
        }

        return quantidade;

    }

}