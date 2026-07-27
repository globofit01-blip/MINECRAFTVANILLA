package br.com.globofit.vanillaevolution.progress.storage;

import br.com.globofit.vanillaevolution.progress.PlayerProgress;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PlayerProgressData {

    public static final Codec<PlayerProgressData> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                    Codec.unboundedMap(
                                    Codec.STRING.xmap(UUID::fromString, UUID::toString),
                                    PlayerProgress.CODEC
                            ).fieldOf("players")
                            .forGetter(PlayerProgressData::getPlayers)
            ).apply(instance, PlayerProgressData::new));

    private final Map<UUID, PlayerProgress> players;

    public PlayerProgressData() {
        this.players = new HashMap<>();
    }

    public PlayerProgressData(Map<UUID, PlayerProgress> players) {
        this.players = new HashMap<>(players);
    }

    public Map<UUID, PlayerProgress> getPlayers() {
        return players;
    }

    public PlayerProgress getOrCreate(UUID uuid) {
        return players.computeIfAbsent(uuid, id -> new PlayerProgress());
    }
}