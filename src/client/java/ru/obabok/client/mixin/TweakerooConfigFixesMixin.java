package ru.obabok.client.mixin;

import com.google.common.collect.ImmutableList;
import fi.dy.masa.malilib.config.IConfigBase;
import fi.dy.masa.tweakeroo.config.Configs;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.obabok.client.HandRestockAddonClient;

import java.util.ArrayList;
import java.util.List;

@Mixin(Configs.Generic.class)
public class TweakerooConfigFixesMixin {
	@Shadow(remap = false)
	@Final
	@Mutable
	public static ImmutableList<IConfigBase> OPTIONS;


	@Inject(method = "<clinit>", at = @At("RETURN"))
	private static void onClinit(CallbackInfo ci) {
        List<IConfigBase> newOptionsList = new ArrayList<>(OPTIONS);
		newOptionsList.add(HandRestockAddonClient.shiftRestock);
		newOptionsList.add(HandRestockAddonClient.shiftRestockThreshold);
		OPTIONS = ImmutableList.copyOf(newOptionsList);
	}
}