package net.minheur.easykits.storage;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Uuids;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;

public class Kit {

    private final UUID uuid;
    private final String name;
    private final Map<InventorySlots, Supplier<ItemStack>> items = new HashMap<>();

    public boolean has(InventorySlots slot) {
        return items.containsKey(slot);
    }
    public @Nullable ItemStack get(InventorySlots slot) {
        return items.get(slot).get();
    }
    public boolean put(InventorySlots slot, @NonNull ItemStack stack) {
        return items.put(slot, () -> stack) == null;
    }
    public boolean put(InventorySlots slot, @NonNull Supplier<ItemStack> stack) {
        return items.put(slot, stack) == null;
    }

    public String getName() {
        return name;
    }
    public UUID getUuid() {
        return uuid;
    }

    public boolean assertCorrect() {
        for (InventorySlots slot : InventorySlots.values()) if (!has(slot)) return false; // if a slot is missing
        return uuid != null && name != null; // if uuid or name is null
    }

    public Map<InventorySlots, Supplier<ItemStack>> getItems() {
        return Map.copyOf(items);
    }

    public static final Codec<Kit> CODEC =
            RecordCodecBuilder.create((instance) -> instance.group(
                    Uuids.CODEC.fieldOf("uuid").forGetter(state -> state.uuid),
                    Codec.STRING.fieldOf("name").forGetter(state -> state.name),
                    Codec.unboundedMap(
                            InventorySlots.CODEC,
                            ItemStack.CODEC.xmap(stack -> (Supplier<ItemStack>) () -> stack, Supplier::get)
                    ).fieldOf("items").forGetter(state -> state.items)
            ).apply(instance, Kit::new));

    public Kit(UUID uuid, String name, Map<InventorySlots, Supplier<ItemStack>> items) {
        this.uuid = uuid;
        this.name = name;
        this.items.putAll(items);
    }

}
