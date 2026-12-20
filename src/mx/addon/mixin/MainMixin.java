/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.kn
 * [去混淆] 新类: mx.addon.mixin.MainMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/main/Main
 */
package mx.addon.mixin;

import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({ Main.class })
public class MainMixin {

    @Redirect(method = { "<clinit>" }, at = @At(value = "INVOKE", target = "Ljava/lang/System;setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"), require = 0)
    private static String hookStaticInit(String key, String value) {
        return System.setProperty("java.awt.headless", "false");
    }
}
