package net.tsuzuito.legacyghastanimation.client.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Ghast;

import net.tsuzuito.legacyghastanimation.client.animation.GhastAnimationAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityTickMixin {

    //update every tick
    @Inject(method = "tick", at = @At("TAIL"))
    private void legacyGhastAnimation$updateGhastAnimation(CallbackInfo ci) {
        if((Object) this instanceof Ghast ghast && ghast.level().isClientSide()){
            GhastAnimationAccess animation = (GhastAnimationAccess) ghast;

            animation.legacyGhastAnimation$tickAnimation(ghast.isCharging());
        }
    }
}