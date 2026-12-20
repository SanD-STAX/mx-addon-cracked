/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.gp
 * [去混淆] 新类: mx.addon.accessor.CreativeModeInventoryScreenAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/gui/screens/inventory/CreativeModeInventoryScreen
 */
package mx.addon.accessor;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ CreativeModeInventoryScreen.class })
public interface CreativeModeInventoryScreenAccessor {

    @Accessor("selectedTab")
    static CreativeModeTab getSelectedTab() {
        return null;
    }
}
