/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.hr
 * [去混淆] 新类: mx.addon.accessor.MinecraftAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/Minecraft
 */
package mx.addon.accessor;

import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ Minecraft.class })
public interface MinecraftAccessor {

    @Mutable
    @Accessor("user")
    void setSession(User var1);

    @Invoker("startUseItem")
    void invokeDoItemUse();
}
