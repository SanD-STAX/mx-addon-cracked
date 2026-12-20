/*
 * [去混淆] 原类: a.a.a.b.a.a.e.r
 * [去混淆] 新类: mx.addon.module.InGameHud
 * [去混淆] 真实模块名: InGameHud
 * [去混淆] 角色: HUD 分类模块类（真实模块名: InGameHud）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class InGameHud extends mx.addon.module.Module {

    public static InGameHud Sm;

    public static boolean $skidonion$1689030617;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        MxAddon.A.OV.b(drawContext, tickDelta, MxAddon.A.lU());
    }

    static {
        NativeLoader.___(400, InGameHud.class);
        NativeRegistration.___400_10(InGameHud.class);
    }

    public InGameHud() {
        super((String) "InGameHud", mx.addon.module.Category.HUD);
        this.aU((String) "在游戏界面");
        Sm = this;
    }

    private static native Object a(char var0);
}
