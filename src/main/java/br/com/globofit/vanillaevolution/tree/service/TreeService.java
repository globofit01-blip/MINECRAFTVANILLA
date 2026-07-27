package br.com.globofit.vanillaevolution.tree.service;

import br.com.globofit.vanillaevolution.VanillaEvolution;
import br.com.globofit.vanillaevolution.core.ConnectedBlockScanner;
import br.com.globofit.vanillaevolution.progress.ProgressService;
import br.com.globofit.vanillaevolution.tree.DerrubadorArvore;
import br.com.globofit.vanillaevolution.tree.ValidadorArvore;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.level.BlockEvent;

import java.util.Set;

public final class TreeService {

    private TreeService() {
    }

    public static void processar(BlockEvent.BreakEvent event) {

        ItemStack ferramenta = event.getPlayer().getMainHandItem();

        if (!(ferramenta.getItem() instanceof AxeItem))
            return;

        if (!(event.getLevel() instanceof Level level))
            return;

        BlockPos inicio = event.getPos();

        BlockState bloco = event.getState();

        if (!bloco.is(BlockTags.LOGS))
            return;

        if (!ValidadorArvore.ehArvore(level, inicio)) {

            VanillaEvolution.LOGGER.info("[TreeCapitator] Estrutura ignorada.");
            return;
        }

        Set<BlockPos> troncos =
                ConnectedBlockScanner.encontrarTroncos(level, inicio, 256);

        VanillaEvolution.LOGGER.info(
                "[TreeCapitator] {} troncos encontrados.",
                troncos.size());

        if (event.getLevel() instanceof ServerLevel serverLevel) {

            DerrubadorArvore.derrubar(serverLevel, troncos);

            if (event.getPlayer() instanceof ServerPlayer serverPlayer) {
                ProgressService.registrarArvore(serverPlayer, troncos.size());
            }
        }
    }
}