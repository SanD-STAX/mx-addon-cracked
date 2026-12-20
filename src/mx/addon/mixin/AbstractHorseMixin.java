/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.zn
 * [去混淆] 新类: mx.addon.mixin.AbstractHorseMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/world/entity/animal/horse/AbstractHorse
 */
package mx.addon.mixin;

import mx.addon.module.EntityControl;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ AbstractHorse.class })
public abstract class AbstractHorseMixin extends Animal {

    protected AbstractHorseMixin(EntityType entityType, Level world) {
        super(entityType, world);
    }

    @Inject(method = { "Lnet/minecraft/world/entity/animal/horse/AbstractHorse;isSaddled()Z" }, at = { @At("HEAD") }, cancellable = true)
    public void onIsSaddled(CallbackInfoReturnable cir) {
        if (EntityControl.Ax.bb()) {
            cir.setReturnValue(true);
        }
    }
}
