package ru.obabok.client;

import fi.dy.masa.malilib.config.options.ConfigBooleanHotkeyed;
import fi.dy.masa.malilib.config.options.ConfigInteger;
import fi.dy.masa.tweakeroo.config.FeatureToggle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.item.ItemStack;

public class HandRestockAddonClient implements ClientModInitializer {

	public static final ConfigBooleanHotkeyed shiftRestock = new ConfigBooleanHotkeyed(
			"shiftRestock", false, ""
	).apply("handrestock.addon");
	public static final ConfigInteger shiftRestockThreshold = new ConfigInteger(
			"shiftRestockThreshold", 32, ""
	).apply("handrestock.addon");

	@Override
	public void onInitializeClient() {
		UseItemCallback.EVENT.register((player, level, hand) -> {
			if (hand == InteractionHand.MAIN_HAND && shiftRestock.getBooleanValue() && FeatureToggle.TWEAK_HAND_RESTOCK.getBooleanValue()) {
				ItemStack stack = player.getMainHandItem();
				if (!stack.isEmpty() && stack.getCount() <= shiftRestockThreshold.getIntegerValue()) {
					restockFullStack(player);
				}
			}
			return InteractionResult.PASS;
		});


		UseBlockCallback.EVENT.register((player, level, hand, hitResult) -> {
			if (hand == InteractionHand.MAIN_HAND && shiftRestock.getBooleanValue() && FeatureToggle.TWEAK_HAND_RESTOCK.getBooleanValue()) {
				ItemStack stack = player.getMainHandItem();
				if (!stack.isEmpty() && stack.getCount() <= shiftRestockThreshold.getIntegerValue()) {
					restockFullStack(player);
				}
			}
			return InteractionResult.PASS;
		});
	}

	private void restockFullStack(Player player) {
		Minecraft mc = Minecraft.getInstance();
		if (mc.gameMode == null || mc.player == null) return;
		if (!player.containerMenu.getCarried().isEmpty()) {
			mc.gameMode.handleContainerInput(
					player.containerMenu.containerId,
					36 + player.getInventory().getSelectedSlot(),
					0,
					ContainerInput.PICKUP,
					player
			);
			return;
		}

		ItemStack currentStack = player.getMainHandItem();
		if (currentStack.isEmpty() || currentStack.getCount() >= currentStack.getMaxStackSize()) {
			return;
		}

		int selectedSlot = player.getInventory().getSelectedSlot();
		int currentSlotIndex = 36 + selectedSlot;
		for (int i = 9; i <= 44; i++) {
			if (i == currentSlotIndex) continue;

			ItemStack slotStack = player.containerMenu.slots.get(i).getItem();

			if (!slotStack.isEmpty() && ItemStack.isSameItemSameComponents(slotStack, currentStack)) {
				mc.gameMode.handleContainerInput(
						player.containerMenu.containerId,
						i,
						0,
						ContainerInput.QUICK_MOVE,
						player
				);
				break;
			}
		}
	}


}