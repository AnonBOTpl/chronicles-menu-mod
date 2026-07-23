package com.chronicles.menu.mixin;

import com.chronicles.menu.ChroniclesMenuMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(LevelLoadingScreen.class)
public class LevelLoadingScreenMixin {
    @Unique
    private static final Random chronicles_menu$RANDOM = new Random();

    @Unique
    private int chronicles_menu$tipIndex = -1;

    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void chronicles_menu$onExtractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        try {
            int w = extractor.guiWidth();
            int h = extractor.guiHeight();
            if (w <= 0 || h <= 0) return;

            Identifier texture = ChroniclesMenuMod.getCurrentSlideshowTexture();
            extractor.fill(0, 0, w, h, 0xFF000000);
            extractor.blit(RenderPipelines.GUI_TEXTURED, texture, 0, 0, 0.0F, 0.0F, w, h, w, h);

            if (chronicles_menu$tipIndex == -1) {
                chronicles_menu$tipIndex = chronicles_menu$RANDOM.nextInt(ChroniclesMenuMod.TOTAL_TIPS);
            }

            int barHeight = 40;
            int barY = h - barHeight - 10;
            extractor.fill(0, barY, w, barY + barHeight, 0xAA000000);
            Component tip = Component.translatable("chronicles-menu.tip." + chronicles_menu$tipIndex);
            extractor.centeredText(Minecraft.getInstance().font, tip, w / 2, barY + 12, 0xFFFFFFFF);
        } catch (Exception e) {
            ChroniclesMenuMod.LOGGER.error("Failed to render level loading screen", e);
        }
    }
}
