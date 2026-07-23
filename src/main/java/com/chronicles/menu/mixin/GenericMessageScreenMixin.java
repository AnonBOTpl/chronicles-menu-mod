package com.chronicles.menu.mixin;

import com.chronicles.menu.ChroniclesMenuMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.GenericMessageScreen;
import net.minecraft.client.renderer.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GenericMessageScreen.class)
public class GenericMessageScreenMixin {
    @Inject(method = "extractBackground", at = @At("HEAD"), cancellable = true)
    private void chronicles_menu$onExtractBackground(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        int w = extractor.guiWidth();
        int h = extractor.guiHeight();
        if (w <= 0 || h <= 0) return;
        extractor.fill(0, 0, w, h, 0xFF000000);
        extractor.blit(RenderPipelines.GUI_TEXTURED, ChroniclesMenuMod.getCurrentSlideshowTexture(), 0, 0, 0.0F, 0.0F, w, h, w, h);
        ci.cancel();
    }
}
