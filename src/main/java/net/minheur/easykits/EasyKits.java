package net.minheur.easykits;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.ClickEvent;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minheur.easykits.config.EasyKitsConfig;

import java.net.URI;

public final class EasyKits implements ModInitializer {

    public static final String MODID = "easykits";

    @Override
    public void onInitialize() {
        EasyKitsConfig.init();

        // reg welcome message
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            if (!EasyKitsConfig.displayWelcomeMessage.get()
                    || (!server.isSingleplayer() && !server.getPlayerManager().isOperator(handler.player.getPlayerConfigEntry())))
                return; // no message
            // else send message depending on installed mods:
            ServerPlayerEntity player = handler.player;
            server.execute(() -> {
                player.sendMessage(Text.literal("Thank you for using EasyKits !"));
                player.sendMessage(Text.literal("You can join our discord here !")
                                .formatted(Formatting.BLUE)
                        .styled(style -> style.withClickEvent(new ClickEvent.OpenUrl(
                                URI.create("https://discord.gg/Hvr5Pa22NW")
                        )).withUnderline(true)));
                player.sendMessage(Text.literal("You can disable this message in the config."));
            });
        });
    }
}
