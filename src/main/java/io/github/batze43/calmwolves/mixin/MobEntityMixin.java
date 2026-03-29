package io.github.batze43.calmwolves.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.entity.MobEntity;
import net.minecraft.entity.passive.SheepEntity;
import net.minecraft.entity.passive.WolfEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin {



    @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
    void noTargetSheep(Entity distance, CallbackInfo ci){
        MobEntity instance = (MobEntity) (Object) this;
        boolean thisIsWolf = instance instanceof WolfEntity;
        boolean targetIsSheep = distance instanceof SheepEntity;
        if(targetIsSheep && thisIsWolf){
            ci.cancel();
        }
    }

}