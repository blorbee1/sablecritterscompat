package com.blorbee.sablecrittercompat.mixin;

import dev.ryanhcode.sable.Sable;
import io.github.bonsaistudi0s.crittersandcompanions.common.entity.GrapplingHookEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = GrapplingHookEntity.class, remap = false)
public abstract class GrapplingHookEntityMixin {
    @Unique
    private static Vec3 sablecrittercompat$worldPosition(Entity entity) {
        return Sable.HELPER.projectOutOfSubLevel(entity.level(), entity.position());
    }

    @Redirect(
        method = {"tick", "pull"},
        at = @At(
            value = "INVOKE",
            target = "Lio/github/bonsaistudi0s/crittersandcompanions/common/entity/GrapplingHookEntity;position()Lnet/minecraft/world/phys/Vec3;"
        )
    )
    private Vec3 sablecrittercompat$hookPosition(GrapplingHookEntity hook) {
        return sablecrittercompat$worldPosition(hook);
    }

    @Redirect(
        method = {"tick", "pull"},
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;position()Lnet/minecraft/world/phys/Vec3;"
        )
    )
    private Vec3 sablecrittercompat$ownerPosition(Entity owner) {
        return sablecrittercompat$worldPosition(owner);
    }

    @Redirect(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lio/github/bonsaistudi0s/crittersandcompanions/common/entity/GrapplingHookEntity;distanceToSqr(Lnet/minecraft/world/entity/Entity;)D"
        )
    )
    private double sablecrittercompat$distanceSquared(GrapplingHookEntity hook, Entity owner) {
        return sablecrittercompat$worldPosition(hook).distanceToSqr(sablecrittercompat$worldPosition(owner));
    }

    @Redirect(
        method = "pull",
        at = @At(
            value = "INVOKE",
            target = "Lio/github/bonsaistudi0s/crittersandcompanions/common/entity/GrapplingHookEntity;distanceTo(Lnet/minecraft/world/entity/Entity;)F"
        )
    )
    private float sablecrittercompat$distance(GrapplingHookEntity hook, Entity owner) {
        return (float) sablecrittercompat$worldPosition(hook).distanceTo(sablecrittercompat$worldPosition(owner));
    }

    @Redirect(
        method = "pull",
        at = @At(
            value = "INVOKE",
            target = "Lio/github/bonsaistudi0s/crittersandcompanions/common/entity/GrapplingHookEntity;getY()D"
        )
    )
    private double sablecrittercompat$hookY(GrapplingHookEntity hook) {
        return sablecrittercompat$worldPosition(hook).y;
    }

    @Redirect(
        method = "pull",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;getY()D"
        )
    )
    private double sablecrittercompat$ownerY(Entity owner) {
        return sablecrittercompat$worldPosition(owner).y;
    }
}
