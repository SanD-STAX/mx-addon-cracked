/*
 * [去混淆] 原类: a.a.a.b.a.a.e.f
 * [去混淆] 新类: mx.addon.module.Armor
 * [去混淆] 真实模块名: Armor
 * [去混淆] 角色: HUD 分类模块类（真实模块名: Armor）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Armor extends mx.addon.module.Module {

    public static Armor kl;

    public final mx.addon.setting.BooleanSetting km = this.bA(new mx.addon.setting.BooleanSetting((String) "LockOnHotbar", true));

    public static boolean $skidonion$1313455578;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        MxAddon.A.OS.b(drawContext, tickDelta, null);
    }

    static {
        NativeLoader.___(92, Armor.class);
        NativeRegistration.___92_10(Armor.class);
    }

    public Armor() {
        super((String) "Armor", mx.addon.module.Category.HUD);
        this.aU((String) "盔甲");
        kl = this;
    }

    private static native Object a(char var0);
}
