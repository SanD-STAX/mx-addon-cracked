/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.qu
 * [去混淆] 新类: mx.addon.accessor.AbstractContainerMenuAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/world/inventory/AbstractContainerMenu
 */
package mx.addon.accessor;

import net.minecraft.world.inventory.AbstractContainerMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ AbstractContainerMenu.class })
public interface AbstractContainerMenuAccessor {

    @Accessor("stateId")
    int getRevision();

    @Accessor("stateId")
    void setRevision(int var1);
}
