/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.sk
 * [去混淆] 新类: mx.addon.accessor.GameRendererAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/renderer/GameRenderer
 */
package mx.addon.accessor;

import net.minecraft.client.Camera;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ GameRenderer.class })
public interface GameRendererAccessor {

    @Invoker("renderItemInHand")
    void IRenderHand(Camera var1, float var2, Matrix4f var3);
}
