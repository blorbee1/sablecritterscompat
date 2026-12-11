package com.blorbee.sablecrittercompat.mixin.client;

import com.blorbee.sablecrittercompat.client.GrappleRenderContext;
import com.mojang.blaze3d.vertex.PoseStack;
import io.github.bonsaistudi0s.crittersandcompanions.common.entity.GrapplingHookEntity;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {
    @Inject(method = "renderEntity", at = @At("HEAD"))
    private void sablecrittercompat$beginHookRender(Entity entity, double camX, double camY, double camZ, float partialTick, PoseStack poseStack, MultiBufferSource buffers, CallbackInfo ci) {
        if (entity instanceof GrapplingHookEntity) {
            GrappleRenderContext.CURRENT.set(new GrappleRenderContext(poseStack.last().pose(), camX, camY, camZ));
        }
    }

    @Inject(method = "renderEntity", at = @At("RETURN"))
    private void sablecrittercompat$endHookRender(Entity entity, double camX, double camY, double camZ, float partialTick, PoseStack poseStack, MultiBufferSource buffers, CallbackInfo ci) {
        if (entity instanceof GrapplingHookEntity) {
            GrappleRenderContext.CURRENT.remove();
        }
    }
}
