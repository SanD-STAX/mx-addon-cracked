/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.aa
 * [去混淆] 新类: mx.addon.accessor.PlayerModelAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/model/PlayerModel
 */
package mx.addon.accessor;

import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ PlayerModel.class })
public interface PlayerModelAccessor {

    @Accessor("leftPants")
    ModelPart getLeftPants();

    @Accessor("rightPants")
    ModelPart getRightPants();

    @Accessor("leftSleeve")
    ModelPart getLeftSleeve();

    @Accessor("rightSleeve")
    ModelPart getRightSleeve();

    @Accessor("jacket")
    ModelPart getJacket();
}
