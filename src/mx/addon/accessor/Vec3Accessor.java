/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.pz
 * [去混淆] 新类: mx.addon.accessor.Vec3Accessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/phys/Vec3
 */
package mx.addon.accessor;

import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ Vec3.class })
public interface Vec3Accessor {

    @Mutable
    @Accessor("x")
    void setX(double var1);

    @Mutable
    @Accessor("y")
    void setY(double var1);

    @Mutable
    @Accessor("z")
    void setZ(double var1);
}
