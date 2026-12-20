/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.sb
 * [去混淆] 新类: mx.addon.accessor.MappedRegistryAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/core/MappedRegistry
 */
package mx.addon.accessor;

import java.util.Map;
import net.minecraft.core.MappedRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ MappedRegistry.class })
public interface MappedRegistryAccessor {

    @Accessor("byValue")
    Map getValueToEntry();
}
