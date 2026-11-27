package net.tsuzuito.legacyghastanimation.client.mixin;

import net.minecraft.client.model.monster.ghast.GhastModel;
import net.minecraft.client.renderer.entity.state.GhastRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GhastModel.class)
public class GhastLegacyAnimationMixin {

    @Unique
    private float legacy$chargeProgress = 0.0F;

    @Inject(method = "setupAnim(Lnet/minecraft/client/renderer/entity/state/GhastRenderState;)V", at = @At("TAIL"))
    private void applyLegacyAnimation(GhastRenderState state, CallbackInfo ci) {
        GhastModel model = (GhastModel) (Object) this;


        if (state.isCharging) {
            legacy$chargeProgress += 0.05F;
            if (legacy$chargeProgress > 1.0F) {
                legacy$chargeProgress = 1.0F;
            }
        } else {
            legacy$chargeProgress -= 0.05F;
            if (legacy$chargeProgress < 0.0F) {
                legacy$chargeProgress = 0.0F;
            }
        }


        double factor = 1.0 / (Math.pow(legacy$chargeProgress, 5.0) * 2.0 + 1.0);

        float yScale = (float)((8.0 + factor) / 8.0);
        float xzScale = (float)((8.0 + 1.0 / factor) / 8.0);


        model.root().xScale = 4.5F * xzScale;
        model.root().yScale = 4.5F * yScale;
        model.root().zScale = 4.5F * xzScale;
    }
}