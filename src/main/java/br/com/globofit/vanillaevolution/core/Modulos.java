package br.com.globofit.vanillaevolution.core;

import br.com.globofit.vanillaevolution.tree.TreeCapitator;
import net.neoforged.bus.api.IEventBus;

public final class Modulos {

    private Modulos() {
    }

    public static void registrar(IEventBus eventBus) {

        TreeCapitator.registrar(eventBus);

    }

}