package br.com.globofit.vanillaevolution.progress;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class ProgressManager {

    private static final Map<UUID, PlayerProgress> JOGADORES = new HashMap<>();

    private ProgressManager() {
    }

    public static PlayerProgress get(UUID uuid) {

        return JOGADORES.computeIfAbsent(uuid, u -> new PlayerProgress());

    }

}