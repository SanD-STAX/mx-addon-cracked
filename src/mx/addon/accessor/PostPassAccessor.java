/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.ke
 * [去混淆] 新类: mx.addon.accessor.PostPassAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/renderer/PostPass
 */
package mx.addon.accessor;

import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ PostPass.class })
public interface PostPassAccessor {

    @Mutable
    @Accessor("inTarget")
    void setInput(RenderTarget var1);

    @Mutable
    @Accessor("outTarget")
    void setOutput(RenderTarget var1);
}
