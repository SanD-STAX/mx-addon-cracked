/*
 * [去混淆] 原类: a.a.a.b.a.a.e.g
 * [去混淆] 新类: mx.addon.module.Totem
 * [去混淆] 真实模块名: Totem
 * [去混淆] 角色: HUD 分类模块类（真实模块名: Totem）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Totem extends mx.addon.module.Module {

    public static Totem kR;

    public final mx.addon.setting.BooleanSetting km = this.bA(new mx.addon.setting.BooleanSetting((String) "LockOnHotbar", true));

    public static boolean $skidonion$1295991640;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        MxAddon.A.OT.b(drawContext, tickDelta, null);
    }

    static {
        NativeLoader.___(97, Totem.class);
        NativeRegistration.___97_10(Totem.class);
    }

    public Totem() {
        super((String) "Totem", mx.addon.module.Category.HUD);
        this.aU((String) "图腾");
        kR = this;
    }

    private static native Object a(char var0);
}
