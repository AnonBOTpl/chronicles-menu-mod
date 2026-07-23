package com.chronicles.menu.mixin;

import com.chronicles.menu.ChroniclesMenuMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.GenericWaitingScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.dialog.WaitingForResponseScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.options.OptionsSubScreen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.renderer.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Screen.class)
public class ScreenBackgroundMixin {
    @Inject(method = "extractBackground", at = @At("HEAD"), cancellable = true)
    private void chronicles_menu$onExtractBackground(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        Screen self = (Screen) (Object) this;
        String className = self.getClass().getName();

        if (self instanceof SelectWorldScreen || self instanceof OptionsScreen || self instanceof OptionsSubScreen || self instanceof JoinMultiplayerScreen || self instanceof GenericWaitingScreen || self instanceof PackSelectionScreen || self instanceof WaitingForResponseScreen || className.equals("me.flashyreese.mods.reeses_sodium_options.client.gui.SodiumVideoOptionsScreen") || className.equals("net.caffeinemc.mods.sodium.client.gui.VideoSettingsScreen")) {
            int w = extractor.guiWidth();
            int h = extractor.guiHeight();
            if (w <= 0 || h <= 0) return;
            extractor.fill(0, 0, w, h, 0xFF000000);
            if (self instanceof GenericWaitingScreen) {
                extractor.blit(RenderPipelines.GUI_TEXTURED, ChroniclesMenuMod.getCurrentSlideshowTexture(), 0, 0, 0.0F, 0.0F, w, h, w, h);
            } else {
                extractor.blit(RenderPipelines.GUI_TEXTURED, ChroniclesMenuMod.MENU_TEXTURE, 0, 0, 0.0F, 0.0F, w, h, w, h);
            }
            ci.cancel();
        }
    }
}
