/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.gj
 * [去混淆] 新类: mx.addon.accessor.EntityAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/entity/Entity
 */
package mx.addon.accessor;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.EntityDimensions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ Entity.class })
public interface EntityAccessor {

    @Mutable
    @Accessor("position")
    void setPos(Vec3 var1);

    @Accessor("dimensions")
    EntityDimensions getDimensions();
}
