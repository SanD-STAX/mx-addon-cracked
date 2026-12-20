/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ib
 * [去混淆] 新类: mx.addon.accessor.ExplosionAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/level/Explosion
 */
package mx.addon.accessor;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ Explosion.class })
public interface ExplosionAccessor {

    @Mutable
    @Accessor("x")
    void setX(double var1);

    @Mutable
    @Accessor("y")
    void setY(double var1);

    @Mutable
    @Accessor("z")
    void setZ(double var1);

    @Mutable
    @Accessor("radius")
    void setPower(float var1);

    @Mutable
    @Accessor("source")
    void setEntity(Entity var1);

    @Mutable
    @Accessor("level")
    Level getWorld();

    @Mutable
    @Accessor("level")
    void setWorld(Level var1);

    @Mutable
    @Accessor("damageSource")
    DamageSource getDamageSource();
}
