package net.minheur.easykits.storage;

import com.mojang.serialization.Codec;

public enum InventorySlots {
    HOTBAR_0, HOTBAR_1, HOTBAR_2, HOTBAR_3, HOTBAR_4, HOTBAR_5, HOTBAR_6, HOTBAR_7, HOTBAR_8,
    OFFHAND,
    HEAD, CHEST, LEGS, BOOTS,
    SLOT_0, SLOT_1, SLOT_2, SLOT_3, SLOT_4, SLOT_5, SLOT_6, SLOT_7, SLOT_8,
    SLOT_9, SLOT_10, SLOT_11, SLOT_12, SLOT_13, SLOT_14, SLOT_15, SLOT_16, SLOT_17,
    SLOT_18, SLOT_19, SLOT_20, SLOT_21, SLOT_22, SLOT_23, SLOT_24, SLOT_25, SLOT_26;

    public static final Codec<InventorySlots> CODEC =
            Codec.STRING.xmap(InventorySlots::valueOf, InventorySlots::name);
}
