package org.merl.mixin.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.locale.Language;
import org.merl.MerlEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Language.class)
public class EffectMixinClient {

    @Inject(method = "Lnet/minecraft/locale/Language;getOrDefault(Ljava/lang/String;)Ljava/lang/String;", at = @At("HEAD"), cancellable = true)
    public void onGetOrDefault(String key, CallbackInfoReturnable<String> cir) {
        LocalPlayer player = Minecraft.getInstance().player;

        if (player != null && player.hasEffect(MerlEffect.MERL)) {
            cir.setReturnValue("I don't know");
        }
    }
}