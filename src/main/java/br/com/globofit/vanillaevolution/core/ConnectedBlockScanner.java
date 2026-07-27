package br.com.globofit.vanillaevolution.core;

import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.*;

public final class ConnectedBlockScanner {

    private ConnectedBlockScanner() {
    }

    public static Set<BlockPos> encontrarTroncos(Level level, BlockPos inicio, int limite) {

        Set<BlockPos> encontrados = new HashSet<>();
        Queue<BlockPos> fila = new LinkedList<>();

        fila.add(inicio);

        while (!fila.isEmpty()
                && encontrados.size() < limite
                && !PerformanceManager.excedeuLimite(encontrados.size())) {

            BlockPos atual = fila.poll();

            if (encontrados.contains(atual))
                continue;

            BlockState state = level.getBlockState(atual);

            if (!state.is(BlockTags.LOGS))
                continue;

            encontrados.add(atual);

            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    for (int z = -1; z <= 1; z++) {

                        if (x == 0 && y == 0 && z == 0)
                            continue;

                        fila.add(atual.offset(x, y, z));

                    }
                }
            }
        }

        return encontrados;
    }
}