package br.com.globofit.vanillaevolution.tree;

import br.com.globofit.vanillaevolution.VanillaEvolution;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;

public final class TreeCapitator {

    private TreeCapitator() {
    }

    public static void registrar(IEventBus eventBus) {

        NeoForge.EVENT_BUS.register(new EventoQuebraArvore());

        VanillaEvolution.LOGGER.info("[TreeCapitator] Evento registrado.");

    }

}