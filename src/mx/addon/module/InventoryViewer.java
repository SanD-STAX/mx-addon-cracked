/*
 * [去混淆] 原类: a.a.a.b.a.a.e.i
 * [去混淆] 新类: mx.addon.module.InventoryViewer
 * [去混淆] 真实模块名: InventoryViewer
 * [去混淆] 角色: HUD 分类模块类（真实模块名: InventoryViewer）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class InventoryViewer extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting pZ;

    public final mx.addon.setting.ColorSetting qa;

    public final mx.addon.setting.BooleanSetting pY = this.bA(new mx.addon.setting.BooleanSetting((String) "ShowHotbar", false)).D((String) "显示物品栏");

    public static InventoryViewer pX;

    public final mx.addon.setting.BooleanSetting qb;

    public static boolean $skidonion$1987964597;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        MxAddon.A.Pc.b(drawContext, tickDelta, null);
    }

    static {
        NativeLoader.___(138, InventoryViewer.class);
        NativeRegistration.___138_10(InventoryViewer.class);
    }

    public InventoryViewer() {
        super((String) "InventoryViewer", mx.addon.module.Category.HUD);
        this.pZ = this.bz(new mx.addon.setting.DoubleSetting((String) "SlotSize", 18.0, 8.0, 48.0, 1.0)).Z((String) "格子大小");
        this.qa = this.by(new mx.addon.setting.ColorSetting((String) "SlotColor", new Color(0, 0, 0, 80))).h((String) "格子颜色");
        this.qb = this.bA(new mx.addon.setting.BooleanSetting((String) "SlotBackground", true)).D((String) "格子背景");
        this.aU((String) "背包物品");
        pX = this;
    }

    private static native Object a(char var0);
}
