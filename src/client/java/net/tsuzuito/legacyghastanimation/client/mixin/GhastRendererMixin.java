package net.tsuzuito.legacyghastanimation.client.mixin;

import net.minecraft.client.renderer.entity.GhastRenderer;
import net.minecraft.client.renderer.entity.state.GhastRenderState;
import net.minecraft.world.entity.monster.Ghast;

import net.tsuzuito.legacyghastanimation.client.animation.GhastAnimationAccess;
import net.tsuzuito.legacyghastanimation.client.animation.GhastRenderStateAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GhastRenderer.class)
public abstract class GhastRendererMixin {

    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void legacyGhastAnimation$extractChargeProgress(Ghast entity, GhastRenderState state, float partialTicks, CallbackInfo ci) {
        float progress = ((GhastAnimationAccess) entity).legacyGhastAnimation$getChargeProgress(partialTicks);

        ((GhastRenderStateAccess) state).legacyGhastAnimation$setChargeProgress(progress);
    }
}