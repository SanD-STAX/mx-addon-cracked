/*
 * [去混淆] 原类: dev.mx.addon.asm.accessors.kp
 * [去混淆] 新类: mx.addon.accessor.ScreenAccessor
 * [去混淆] 角色: Accessor；目标 net/minecraft/client/gui/screens/Screen
 */
package mx.addon.accessor;

import java.util.List;
import net.minecraft.client.gui.screens.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ Screen.class })
public interface ScreenAccessor {

    @Accessor("renderables")
    List getDrawables();
}
