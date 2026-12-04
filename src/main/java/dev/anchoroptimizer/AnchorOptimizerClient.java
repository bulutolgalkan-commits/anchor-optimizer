package dev.anchoroptimizer;

import dev.anchoroptimizer.mixin.MinecraftClientAccessor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

/**
 * Removes the vanilla 4-tick right-click cooldown ONLY while the crosshair is on a charged
 * respawn anchor and you are not holding glowstone.
 *
 * It never presses use, never swaps items and never sends interaction packets itself:
 * the detonation still happens only when you hold/press right-click.
 */
public class AnchorOptimizerClient implements ClientModInitializer {
    private static boolean enabled = true;
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.anchoroptimizer.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_UNKNOWN,
                "category.anchoroptimizer"));

        ClientTickEvents.START_CLIENT_TICK.register(this::onTick);
    }

    private void onTick(MinecraftClient client) {
        while (toggleKey.wasPressed()) {
            enabled = !enabled;
            if (client.player != null) {
                client.player.sendMessage(
                        Text.literal("Anchor Optimizer: " + (enabled ? "ON" : "OFF")), true);
            }
        }

        if (!enabled || client.player == null || client.world == null || client.currentScreen != null) {
            return;
        }
        if (!(client.crosshairTarget instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            return;
        }

        BlockState state = client.world.getBlockState(hit.getBlockPos());
        if (!state.isOf(Blocks.RESPAWN_ANCHOR) || state.get(RespawnAnchorBlock.CHARGES) <= 0) {
            return;
        }
        // Holding glowstone means charging, not detonating -> leave vanilla timing alone.
        if (client.player.getMainHandStack().isOf(Items.GLOWSTONE)
                || client.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
            return;
        }

      MinecraftClientAccessor acc = (MinecraftClientAccessor) client;
if (acc.anchoroptimizer$getItemUseCooldown() > 2) {
    acc.anchoroptimizer$setItemUseCooldown(2);
}
    }
}
