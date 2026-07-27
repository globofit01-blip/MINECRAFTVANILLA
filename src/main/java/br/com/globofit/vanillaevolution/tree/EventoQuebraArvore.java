package br.com.globofit.vanillaevolution.tree;

import br.com.globofit.vanillaevolution.tree.service.TreeService;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.level.BlockEvent;

public class EventoQuebraArvore {

    @SubscribeEvent
    public void aoQuebrarBloco(BlockEvent.BreakEvent event) {

        TreeService.processar(event);

    }

}