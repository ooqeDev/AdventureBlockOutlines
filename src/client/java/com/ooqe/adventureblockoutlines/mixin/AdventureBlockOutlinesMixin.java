package com.ooqe.adventureblockoutlines.mixin;

import com.ooqe.adventureblockoutlines.AdventureBlockOutlines;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.world.GameMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(WorldRenderer.class)
public class AdventureBlockOutlinesMixin {
    @ModifyVariable(method = "render(Lnet/minecraft/client/util/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)V", at = @At("HEAD"), argsOnly = true, name = "renderBlockOutline")
    private boolean render(boolean render) {
        if (AdventureBlockOutlines.Toggled) {
            if (MinecraftClient.getInstance().interactionManager != null && MinecraftClient.getInstance().interactionManager.getCurrentGameMode() == GameMode.ADVENTURE) {
                return true;
            }
        } else {
            if (MinecraftClient.getInstance().interactionManager != null && MinecraftClient.getInstance().interactionManager.getCurrentGameMode() == GameMode.ADVENTURE) {
                return false;
            }
        }
        return render;
    }
}