/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.tl
 * [去混淆] 新类: mx.addon.accessor.ItemRendererAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/renderer/entity/ItemRenderer
 */
package mx.addon.accessor;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.entity.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ ItemRenderer.class })
public interface ItemRendererAccessor {

    @Accessor("blockEntityRenderer")
    BlockEntityWithoutLevelRenderer hookGetBuiltinModelItemRenderer();

    @Invoker("renderModelLists")
    void hookRenderBakedItemModel(BakedModel var1, ItemStack var2, int var3, int var4, PoseStack var5, VertexConsumer var6);
}
