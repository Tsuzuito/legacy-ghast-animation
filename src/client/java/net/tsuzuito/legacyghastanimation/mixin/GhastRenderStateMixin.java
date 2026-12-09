package net.tsuzuito.legacyghastanimation.client.mixin;

import net.minecraft.client.renderer.entity.state.GhastRenderState;
import net.tsuzuito.legacyghastanimation.client.animation.GhastRenderStateAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(GhastRenderState.class)
public abstract class GhastRenderStateMixin implements GhastRenderStateAccess {

    @Unique
    private float legacyGhastAnimation$chargeProgress;

    @Override
    public void legacyGhastAnimation$setChargeProgress(float progress) {
        this.legacyGhastAnimation$chargeProgress = progress;
    }

    @Override
    public float legacyGhastAnimation$getChargeProgress() {
        return this.legacyGhastAnimation$chargeProgress;
    }
}