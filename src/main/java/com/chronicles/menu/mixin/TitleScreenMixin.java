package com.chronicles.menu.mixin;

import com.chronicles.menu.ChroniclesMenuMod;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.FriendsButton;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.renderer.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Shadow
    private com.mojang.realmsclient.gui.screens.RealmsNotificationsScreen realmsNotificationsScreen;

    @Shadow
    private FriendsButton friends;

    @Inject(method = "init", at = @At("TAIL"))
    private void chronicles_menu$afterInit(CallbackInfo ci) {
        this.realmsNotificationsScreen = null;
        if (this.friends != null) {
            this.friends.visible = false;
            this.friends.active = false;
        }
    }

    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void chronicles_menu$onExtractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float partialTick, CallbackInfo ci) {
        int w = extractor.guiWidth();
        int h = extractor.guiHeight();
        if (w <= 0 || h <= 0) return;
        extractor.fill(0, 0, w, h, 0xFF000000);
        extractor.blit(RenderPipelines.GUI_TEXTURED, ChroniclesMenuMod.MENU_TEXTURE, 0, 0, 0.0F, 0.0F, w, h, w, h);
    }
}
