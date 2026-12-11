package com.blorbee.sablecrittercompat.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import io.github.bonsaistudi0s.crittersandcompanions.client.renderer.GrapplingHookRenderer;
import io.github.bonsaistudi0s.crittersandcompanions.common.entity.GrapplingHookEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = GrapplingHookRenderer.class, remap = false)
public abstract class GrapplingHookRendererMixin {
    @Inject(
        method = "render(Lio/github/bonsaistudi0s/crittersandcompanions/common/entity/GrapplingHookEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At(
            value = "INVOKE",
            target = "Lio/github/bonsaistudi0s/crittersandcompanions/client/renderer/GrapplingHookRenderer;stringVertex(FFFLcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;FF)V",
            ordinal = 0
        )
    )
    private void sablecrittercompat$fixString(
        GrapplingHookEntity hook, float yaw, float partialTick,
        PoseStack matrices, MultiBufferSource buffers, int light, CallbackInfo ci,
        @Local(index = 19) double handX, @Local(index = 21) double handY,
        @Local(index = 23) double handZ, @Local(index = 25) float handYOffset,
        @Local(index = 26) double hookX, @Local(index = 28) double hookY,
        @Local(index = 30) double hookZ, @Local(index = 32) LocalFloatRef dx,
        @Local(index = 33) LocalFloatRef dy, @Local(index = 34) LocalFloatRef dz
    ) {
        Entity owner = hook.getOwner();
        if (owner == null)
            return;

        SubLevel hookSubLevel = Sable.HELPER.getContaining(hook.level(), hook.position());
        SubLevel ownerSubLevel = Sable.HELPER.getContaining(owner.level(), owner.position());
        if (hookSubLevel == null && ownerSubLevel == null)
            return;

        Vec3 hand = new Vec3(handX, handY + handYOffset, handZ);
        if (ownerSubLevel instanceof ClientSubLevel subLevel) {
            hand = subLevel.renderPose(partialTick).transformPosition(hand);
        }
        if (hookSubLevel instanceof ClientSubLevel subLevel) {
            hand = subLevel.renderPose(partialTick).transformPositionInverse(hand);
        }

        dx.set((float) (hand.x - hookX));
        dy.set((float) (hand.y - hookY));
        dz.set((float) (hand.z - hookZ));
    }
}
