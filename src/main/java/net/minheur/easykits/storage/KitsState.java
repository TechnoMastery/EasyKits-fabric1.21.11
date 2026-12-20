package net.minheur.easykits.storage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;
import net.minecraft.world.PersistentStateType;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Unmodifiable;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class KitsState extends PersistentState {
    private static final String DATA_ID = "kits";

    private final Set<Kit> kits;

    private static final Codec<KitsState> CODEC =
            RecordCodecBuilder.create((instance) -> instance.group(
                    Kit.CODEC.listOf().<Set<Kit>>xmap(HashSet::new, ArrayList::new)
                            .fieldOf("kits")
                            .forGetter(state -> state.kits)
            ).apply(instance, KitsState::new));

    private static final PersistentStateType<KitsState> TYPE =
            new PersistentStateType<>(DATA_ID, KitsState::new, CODEC, null);

    public KitsState(Set<Kit> kits) {
        this.kits = new HashSet<>(kits);
    }
    public KitsState() {
        this.kits = new HashSet<>();
    }

    public static KitsState get(@NonNull MinecraftServer server) {
        ServerWorld overworld = server.getOverworld();
        if (overworld == null) throw new IllegalStateException("Overworld is missing");
        return overworld.getPersistentStateManager().getOrCreate(TYPE);
    }

    public boolean addKit(@NonNull Kit kit) {
        if (!kit.assertCorrect()) return false;
        if (getByUUID(kit.getUuid()) != null) return false;
        if (kits.add(kit)) {
            markDirty();
            return true;
        } else return false;
    }
    public boolean updateKit(@NonNull Kit kit) {
        if (!kit.assertCorrect()) return false;
        if (getByUUID(kit.getUuid()) == null) return false;
        kits.add(kit);
        markDirty();
        return true;
    }
    public boolean removeByUUID(UUID uuid) {
        for (Kit kit : kits) if (kit.getUuid().equals(uuid)) {
            kits.remove(kit);
            markDirty();
            return true;
        }
        return false;
    }
    public @Nullable Kit getByUUID(UUID uuid) {
        for (Kit kit : getKits())  if (kit.getUuid().equals(uuid)) return kit;
        return null;
    }

    @Contract(pure = true)
    public @NonNull @Unmodifiable Set<Kit> getKits() {
        return Set.copyOf(kits);
    }
}
