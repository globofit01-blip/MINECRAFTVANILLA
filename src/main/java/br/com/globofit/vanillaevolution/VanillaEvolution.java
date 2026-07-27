package br.com.globofit.vanillaevolution;

import br.com.globofit.vanillaevolution.core.Modulos;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

@Mod(VanillaEvolution.MODID)
public class VanillaEvolution {

    public static final String MODID = "vanillaevolution";
    public static final Logger LOGGER = LogUtils.getLogger();

    public VanillaEvolution(IEventBus eventBus, ModContainer container) {

        LOGGER.info("======================================");
        LOGGER.info("Inicializando Vanilla Evolution...");
        LOGGER.info("Versão: 0.1.0-alpha");
        LOGGER.info("======================================");

        Modulos.registrar(eventBus);

        LOGGER.info("Vanilla Evolution iniciado com sucesso.");
    }
}