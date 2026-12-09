package net.tsuzuito.legacyghastanimation.client.mixin;

import net.minecraft.world.entity.monster.Ghast;

import net.tsuzuito.legacyghastanimation.client.animation.GhastAnimationAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(Ghast.class)
public abstract class GhastAnimationMixin implements GhastAnimationAccess {

    @Unique
    private float legacyGhastAnimation$previousChargeProgress = 0.0F;

    @Unique
    private float legacyGhastAnimation$chargeProgress = 0.0F;

    @Override
    public void legacyGhastAnimation$tickAnimation(boolean charging) {
        legacyGhastAnimation$previousChargeProgress = legacyGhastAnimation$chargeProgress;

        float speed = 1.0F / 9.0F;

        //make ghast bigger if charging and reverse if not
        if(charging){
            legacyGhastAnimation$chargeProgress = Math.min(legacyGhastAnimation$chargeProgress + speed, 1.0F);
        } else {
            legacyGhastAnimation$chargeProgress = Math.max(legacyGhastAnimation$chargeProgress - speed, 0.0F);
        }
    }

    @Override
    public float legacyGhastAnimation$getChargeProgress(float partialTicks) {
        //some interpolation magic
        return legacyGhastAnimation$previousChargeProgress + (legacyGhastAnimation$chargeProgress - legacyGhastAnimation$previousChargeProgress) * partialTicks;
    }
}