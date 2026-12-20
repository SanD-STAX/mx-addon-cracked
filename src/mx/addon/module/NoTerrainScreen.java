/*
 * [去混淆] 原类: a.a.a.b.a.a.b.I
 * [去混淆] 新类: mx.addon.module.NoTerrainScreen
 * [去混淆] 真实模块名: NoTerrainScreen
 * [去混淆] 角色: Misc 分类模块类（真实模块名: NoTerrainScreen）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.client.gui.screens.ProgressScreen;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoTerrainScreen extends mx.addon.module.Module {

    public static boolean $skidonion$509967618;

    @EventSubscribe
    public void to(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if (Bh.screen instanceof ReceivingLevelScreen || Bh.screen instanceof ProgressScreen) {
                Bh.screen = null;
            }
        }
    }

    static {
        NativeLoader.___(382, NoTerrainScreen.class);
        NativeRegistration.___382_10(NoTerrainScreen.class);
    }

    public NoTerrainScreen() {
        super((String) "NoTerrainScreen", mx.addon.module.Category.Misc);
        this.aU((String) "没有加载界面");
    }

    private static native Object a(char var0);
}
