package net.tsuzuito.legacyghastanimation.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.state.GhastRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

import net.tsuzuito.legacyghastanimation.client.animation.GhastRenderStateAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class LivingEntityRendererMixin {

    @Inject(method = "scale", at = @At("TAIL"))
    private void legacyGhastAnimation$scaleGhast(LivingEntityRenderState state, PoseStack poseStack, CallbackInfo ci) {
        //Big thanks to this repo!
        //https://github.com/pablo67340/Working-Minecraft-1.2.5-MCP-with-Forge/blob/master/src/minecraft/net/minecraft/src/RenderGhast.java

        if(!(state instanceof GhastRenderState ghastState)) { return; }

        float progress = ((GhastRenderStateAccess) ghastState).legacyGhastAnimation$getChargeProgress();

        double factor = 1.0 / (Math.pow(progress, 5.0) * 2.0 + 1.0);

        float yScale = (float) ((8.0 + factor) / 9.0);
        float xzScale = (float) ((8.0 + 1.0 / factor) / 9.0);

        poseStack.scale(xzScale, yScale, xzScale);
    }
}