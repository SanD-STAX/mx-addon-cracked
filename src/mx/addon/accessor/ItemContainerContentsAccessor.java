/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.nb
 * [去混淆] 新类: mx.addon.accessor.ItemContainerContentsAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/item/component/ItemContainerContents
 */
package mx.addon.accessor;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.component.ItemContainerContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ItemContainerContents.class })
public interface ItemContainerContentsAccessor {

    @Accessor("items")
    NonNullList getStacks();
}
