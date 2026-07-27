package br.com.globofit.vanillaevolution.core.scanner;

import br.com.globofit.vanillaevolution.core.util.Constantes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;

/**
 * Responsável por localizar blocos conectados do mesmo tipo.
 *
 * Utilizado pelo Tree Capitator, Vein Miner e futuras ferramentas.
 */
public class ScannerBlocosConectados {

    public Set<BlockPos> escanear(Level mundo, BlockPos origem, Block blocoAlvo) {

        Set<BlockPos> encontrados = new HashSet<>();
        Queue<BlockPos> fila = new ArrayDeque<>();

        fila.add(origem);

        while (!fila.isEmpty()) {

            BlockPos atual = fila.poll();

            if (encontrados.contains(atual))
                continue;

            if (encontrados.size() >= Constantes.MAX_BLOCOS_ESCANEADOS)
                break;

            if (!mundo.getBlockState(atual).is(blocoAlvo))
                continue;

            encontrados.add(atual.immutable());

            for (Direction direcao : Direction.values()) {

                BlockPos vizinho = atual.relative(direcao);

                if (!encontrados.contains(vizinho)) {
                    fila.add(vizinho);
                }
            }
        }

        return encontrados;
    }

}