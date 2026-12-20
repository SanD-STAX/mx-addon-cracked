/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ja
 * [去混淆] 新类: mx.addon.accessor.ModelPartAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/model/geom/ModelPart
 */
package mx.addon.accessor;

import java.util.List;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ModelPart.class })
public interface ModelPartAccessor {

    @Accessor("cubes")
    List getCuboids();

    @Accessor("children")
    Map getChildren();
}
