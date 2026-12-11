package com.blorbee.sablecrittercompat.client;

import org.joml.Matrix4f;

public record GrappleRenderContext(Matrix4f worldMatrix, double cameraX, double cameraY, double cameraZ) {
    public static final ThreadLocal<GrappleRenderContext> CURRENT = new ThreadLocal<>();

    public GrappleRenderContext(Matrix4f worldMatrix, double cameraX, double cameraY, double cameraZ) {
        this.worldMatrix = new Matrix4f(worldMatrix);
        this.cameraX = cameraX;
        this.cameraY = cameraY;
        this.cameraZ = cameraZ;
    }
}
