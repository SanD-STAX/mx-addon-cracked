/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ay
 * [去混淆] 新类: mx.addon.accessor.ModelPartCubeAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/model/geom/ModelPart$Cube
 */
package mx.addon.accessor;

import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Cube;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ Cube.class })
public interface ModelPartCubeAccessor {

    @Accessor("polygons")
    Polygon[] getSides();
}
