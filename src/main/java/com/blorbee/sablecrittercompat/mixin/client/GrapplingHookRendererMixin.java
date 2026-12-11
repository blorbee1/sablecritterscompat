package com.blorbee.sablecrittercompat.mixin.client;

import com.blorbee.sablecrittercompat.client.GrappleRenderContext;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;
import dev.ryanhcode.sable.Sable;
import dev.ryanhcode.sable.sublevel.ClientSubLevel;
import dev.ryanhcode.sable.sublevel.SubLevel;
import io.github.bonsaistudi0s.crittersandcompanions.client.renderer.GrapplingHookRenderer;
import io.github.bonsaistudi0s.crittersandcompanions.common.entity.GrapplingHookEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(value = GrapplingHookRenderer.class, remap = false)
public abstract class GrapplingHookRendererMixin {
    @ModifyArgs(
        method = "render(Lio/github/bonsaistudi0s/crittersandcompanions/common/entity/GrapplingHookEntity;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V",
        at = @At(
            value = "INVOKE",
            target = "Lio/github/bonsaistudi0s/crittersandcompanions/client/renderer/GrapplingHookRenderer;stringVertex(FFFLcom/mojang/blaze3d/vertex/VertexConsumer;Lcom/mojang/blaze3d/vertex/PoseStack$Pose;FF)V"
        )
    )
    private void sablecrittercompat$fixString(
        Args args, @Local(argsOnly = true) GrapplingHookEntity hook,
        @Local(argsOnly = true, ordinal = 1) float partialTick,
        @Local(index = 19) double handX, @Local(index = 21) double handY,
        @Local(index = 23) double handZ, @Local(index = 25) float handYOffset
    ) {
        Entity owner = hook.getOwner();
        if (owner == null)
            return;

        SubLevel hookSubLevel = Sable.HELPER.getContaining(hook.level(), hook.position());
        SubLevel ownerSubLevel = Sable.HELPER.getContaining(owner.level(), owner.position());
        if (hookSubLevel == null && ownerSubLevel == null) return;

        GrappleRenderContext context = GrappleRenderContext.CURRENT.get();
        if (context == null) return;

        // critters subtracts 0.4 from the hook height and adds 0.25 in
        // stringVertex, so its normal hand endpoint is 0.15 blocks lower
        Vec3 hand = new Vec3(handX, handY + handYOffset - 0.15d, handZ);
        if (ownerSubLevel instanceof ClientSubLevel subLevel) {
            hand = subLevel.renderPose(partialTick).transformPosition(hand);
        }

        PoseStack.Pose ropePose = args.get(4);
        Matrix4f toRope = new Matrix4f(ropePose.pose()).invert().mul(context.worldMatrix());
        Vector3f endpoint = toRope.transformPosition((float) (hand.x - context.cameraX()), (float) (hand.y - context.cameraY()), (float) (hand.z - context.cameraZ()), new Vector3f());
        args.set(0, endpoint.x);
        args.set(1, endpoint.y - 0.25F); // critters adds 0.25 to both string vertices
        args.set(2, endpoint.z);
    }
}
