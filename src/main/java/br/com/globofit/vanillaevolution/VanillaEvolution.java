package br.com.globofit.vanillaevolution;

import br.com.globofit.vanillaevolution.core.Modulos;
import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(VanillaEvolution.MODID)
public class VanillaEvolution {

    public static final String MODID = "vanillaevolution";
    public static final Logger LOGGER = LogUtils.getLogger();

    public VanillaEvolution(IEventBus eventBus, ModContainer modContainer) {

        LOGGER.info("========================================");
        LOGGER.info("Carregando Vanilla Evolution...");
        LOGGER.info("========================================");

        // Inicializa todos os módulos do mod
        Modulos.inicializar(LOGGER);

        // Arquivo de configuração
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

        LOGGER.info("Vanilla Evolution iniciado com sucesso!");
    }
}