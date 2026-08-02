package ru.obabok.client.mixin;

import fi.dy.masa.tweakeroo.util.InventoryUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.obabok.client.HandRestockAddonClient;

@Mixin(InventoryUtils.class)
public class InventoryUtilsMixin {

    @Inject(method = "preRestockHand", at = @At("HEAD"), cancellable = true)
    private static void preRestockHand(CallbackInfo ci){
        if(HandRestockAddonClient.shiftRestock.getBooleanValue()) ci.cancel();
    }
}
