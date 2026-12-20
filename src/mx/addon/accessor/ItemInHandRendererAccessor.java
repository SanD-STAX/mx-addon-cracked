/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ln
 * [去混淆] 新类: mx.addon.accessor.ItemInHandRendererAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/renderer/ItemInHandRenderer
 */
package mx.addon.accessor;

import net.minecraft.world.item.ItemStack;
import net.minecraft.client.renderer.ItemInHandRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ItemInHandRenderer.class })
public interface ItemInHandRendererAccessor {

    @Accessor("mainHandHeight")
    float getEquippedProgressMainHand();

    @Accessor("mainHandHeight")
    void setEquippedProgressMainHand(float var1);

    @Accessor("offHandHeight")
    float getEquippedProgressOffHand();

    @Accessor("offHandHeight")
    void setEquippedProgressOffHand(float var1);

    @Accessor("mainHandItem")
    void setItemStackMainHand(ItemStack var1);

    @Accessor("offHandItem")
    void setItemStackOffHand(ItemStack var1);
}
