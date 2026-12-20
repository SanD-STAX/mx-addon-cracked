/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.lz
 * [去混淆] 新类: mx.addon.accessor.FireworkRocketEntityAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/entity/projectile/FireworkRocketEntity
 */
package mx.addon.accessor;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ FireworkRocketEntity.class })
public interface FireworkRocketEntityAccessor {

    @Accessor("attachedToEntity")
    LivingEntity getShooter();

    @Invoker("isAttachedToEntity")
    boolean hookWasShotByEntity();

    @Invoker("explode")
    void hookExplodeAndRemove();
}
