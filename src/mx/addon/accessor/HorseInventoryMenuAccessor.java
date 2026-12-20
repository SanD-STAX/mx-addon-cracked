/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ht
 * [去混淆] 新类: mx.addon.accessor.HorseInventoryMenuAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/inventory/HorseInventoryMenu
 */
package mx.addon.accessor;

import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.inventory.HorseInventoryMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ HorseInventoryMenu.class })
public interface HorseInventoryMenuAccessor {

    @Accessor("horse")
    AbstractHorse getEntity();
}
