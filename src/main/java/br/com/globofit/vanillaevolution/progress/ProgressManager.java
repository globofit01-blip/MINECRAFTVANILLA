package br.com.globofit.vanillaevolution.progress;

import br.com.globofit.vanillaevolution.progress.storage.ProgressStorage;

import java.util.UUID;

public final class ProgressManager {

    private ProgressManager() {
    }

    public static PlayerProgress get(UUID uuid) {
        return ProgressStorage.get(uuid);
    }

}