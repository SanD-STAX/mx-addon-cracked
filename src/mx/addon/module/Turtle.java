/*
 * [去混淆] 原类: a.a.a.b.a.a.e.h
 * [去混淆] 新类: mx.addon.module.Turtle
 * [去混淆] 真实模块名: Turtle
 * [去混淆] 角色: HUD 分类模块类（真实模块名: Turtle）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Turtle extends mx.addon.module.Module {

    public static Turtle pm;

    public final mx.addon.setting.BooleanSetting km = this.bA(new mx.addon.setting.BooleanSetting((String) "LockOnHotbar", true));

    public static boolean $skidonion$1515539147;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        MxAddon.A.OU.b(drawContext, tickDelta, null);
    }

    static {
        NativeLoader.___(132, Turtle.class);
        NativeRegistration.___132_10(Turtle.class);
    }

    public Turtle() {
        super((String) "Turtle", mx.addon.module.Category.HUD);
        this.aU((String) "神龟");
        pm = this;
    }

    private static native Object a(char var0);
}
