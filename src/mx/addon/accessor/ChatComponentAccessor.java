/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.oa
 * [去混淆] 新类: mx.addon.accessor.ChatComponentAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/gui/components/ChatComponent
 */
package mx.addon.accessor;

import java.util.List;
import net.minecraft.client.gui.components.ChatComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ ChatComponent.class })
public interface ChatComponentAccessor {

    @Mutable
    @Accessor("trimmedMessages")
    void setVisibleMessages(List var1);

    @Mutable
    @Accessor("allMessages")
    void setMessages(List var1);
}
