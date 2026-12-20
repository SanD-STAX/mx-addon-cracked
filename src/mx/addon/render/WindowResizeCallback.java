/*
 * [去混淆] 原类: a.a.a.a.b.b.d
 * [去混淆] 新类: mx.addon.render.WindowResizeCallback
 * [去混淆] 运行语义名: WindowResizeCallback（render；依据: Fabric window-resize callback lambda registered in RenderPipeline05）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import com.mojang.blaze3d.platform.Window;
import net.minecraft.client.Minecraft;
import mx.addon.protection.NativeInit;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

@FunctionalInterface
public interface WindowResizeCallback {

    Event<WindowResizeCallback> a = EventFactory.createArrayBacked(WindowResizeCallback.class,
            listeners -> (client, window) -> {
                for (WindowResizeCallback listener : listeners) {
                    listener.a(client, window);
                }
            });

    void a(Minecraft var1, Window var2);

    boolean __registered = NativeInit.register(77, WindowResizeCallback.class, "20");
}
