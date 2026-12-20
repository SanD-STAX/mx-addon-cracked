/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.vv
 * [去混淆] 新类: mx.addon.accessor.NativeImageAccessor
 * [去混淆] 角色: Accessor；目标 com/mojang/blaze3d/platform/NativeImage
 */
package mx.addon.accessor;

import com.mojang.blaze3d.platform.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ NativeImage.class })
public interface NativeImageAccessor {

    @Accessor("pixels")
    long getPointer();
}
