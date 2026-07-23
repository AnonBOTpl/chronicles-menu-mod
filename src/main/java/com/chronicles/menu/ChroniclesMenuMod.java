package com.chronicles.menu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ChroniclesMenuMod implements ClientModInitializer {
    public static final String MOD_ID = "chronicles-menu";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static final int TOTAL_TIPS = 15;

    public static final Identifier MENU_TEXTURE = Identifier.fromNamespaceAndPath("chronicles-menu", "textures/gui/menu.png");

    public static final Identifier[] SLIDESHOW = new Identifier[] {
        Identifier.fromNamespaceAndPath("chronicles-menu", "textures/gui/slideshow_0.png"),
        Identifier.fromNamespaceAndPath("chronicles-menu", "textures/gui/slideshow_1.png"),
        Identifier.fromNamespaceAndPath("chronicles-menu", "textures/gui/slideshow_2.png")
    };
    public static final long SLIDESHOW_INTERVAL_MS = 3000L;

    private boolean windowTitleSet = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (!windowTitleSet) {
                client.getWindow().setTitle("Chronicles of the Lost Lands");
                windowTitleSet = true;
            }
        });
        LOGGER.info("Chronicles Menu initialized");
    }

    public static Identifier getCurrentSlideshowTexture() {
        long now = System.currentTimeMillis();
        int index = (int) ((now / SLIDESHOW_INTERVAL_MS) % SLIDESHOW.length);
        return SLIDESHOW[index];
    }
}
