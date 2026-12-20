/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.oj
 * [去混淆] 新类: mx.addon.accessor.LivingEntityAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/entity/LivingEntity
 */
package mx.addon.accessor;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ LivingEntity.class })
public interface LivingEntityAccessor {

    @Accessor("attackStrengthTicker")
    int getLastAttackedTicks();

    @Accessor("noJumpDelay")
    int getLastJumpCooldown();

    @Accessor("noJumpDelay")
    void setLastJumpCooldown(int var1);

    @Accessor("swimAmount")
    float getLeaningPitch();

    @Accessor("swimAmount")
    void setLeaningPitch(float var1);

    @Accessor("swimAmountO")
    void setLastLeaningPitch(float var1);
}
