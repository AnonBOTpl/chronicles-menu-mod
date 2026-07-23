package com.chronicles.menu.mixin;

import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "updateTitle", at = @At("TAIL"))
    private void chronicles_menu$onUpdateTitle(CallbackInfo ci) {
        Minecraft.getInstance().getWindow().setTitle("Chronicles of the Lost Lands");
    }
}
