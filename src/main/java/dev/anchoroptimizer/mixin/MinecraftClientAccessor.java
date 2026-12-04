package dev.anchoroptimizer.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
    @Accessor("itemUseCooldown")
    int anchoroptimizer$getItemUseCooldown();

    @Accessor("itemUseCooldown")
    void anchoroptimizer$setItemUseCooldown(int value);
}
