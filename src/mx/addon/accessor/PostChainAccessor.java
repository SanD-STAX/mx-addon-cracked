/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.sx
 * [去混淆] 新类: mx.addon.accessor.PostChainAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/renderer/PostChain
 */
package mx.addon.accessor;

import java.util.List;
import net.minecraft.client.renderer.PostChain;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ PostChain.class })
public interface PostChainAccessor {

    @Accessor
    List getPasses();
}
