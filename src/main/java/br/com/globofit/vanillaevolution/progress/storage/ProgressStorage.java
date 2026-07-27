package br.com.globofit.vanillaevolution.progress.storage;

import br.com.globofit.vanillaevolution.progress.PlayerProgress;

import java.util.UUID;

public final class ProgressStorage {

    private static final PlayerProgressData DATA = new PlayerProgressData();

    private ProgressStorage() {
    }

    public static PlayerProgress get(UUID uuid) {
        return DATA.getOrCreate(uuid);
    }

}