/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.qa
 * [去混淆] 新类: mx.addon.mixin.WindowMixin
 * [去混淆] 角色: Mixin；目标 com/mojang/blaze3d/platform/Window
 */
package mx.addon.mixin;

import mx.addon.render.WindowTitleBuilder;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ Window.class })
public abstract class WindowMixin {

    @Shadow
    @Final
    private long window;

    @Overwrite
    public void setTitle(String title) {
        String var2 = WindowTitleBuilder.a(Minecraft.getInstance());
        GLFW.glfwSetWindowTitle(this.window, var2 == null ? "" : var2);
    }
}
