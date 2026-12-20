/*
 * [去混淆] 原类: a.a.a.b.a.a.f.x
 * [去混淆] 新类: mx.addon.module.Crosshair
 * [去混淆] 真实模块名: Crosshair
 * [去混淆] 角色: Render 分类模块类（真实模块名: Crosshair）
 */
package mx.addon.module;

import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Crosshair extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting thickness;

    public final mx.addon.setting.DoubleSetting sb;

    public final mx.addon.setting.DoubleSetting lJ = this.bz(new mx.addon.setting.DoubleSetting((String) "Length", 1.4, 0.0, 20.0, 0.1));

    public static Crosshair IZ;

    private final mx.addon.setting.ColorSetting color;

    public static boolean $skidonion$508788170;

    public void yX(GuiGraphics context) {
        PoseStack var2 = context.pose();
        float var3 = Bh.getWindow().getGuiScaledWidth() / 2.0F;
        float var4 = Bh.getWindow().getGuiScaledHeight() / 2.0F;
        mx.addon.render.RenderUtils.dI(var2, var3 - this.thickness.P() / 2.0F, var4 - this.lJ.P() - this.sb.P(), this.thickness.P(), this.lJ.P(), this.color.a());
        mx.addon.render.RenderUtils.dI(var2, var3 - this.thickness.P() / 2.0F, var4 + this.sb.P(), this.thickness.P(), this.lJ.P(), this.color.a());
        mx.addon.render.RenderUtils.dI(var2, var3 + this.sb.P(), var4 - this.thickness.P() / 2.0F, this.lJ.P(), this.thickness.P(), this.color.a());
        mx.addon.render.RenderUtils.dI(var2, var3 - this.sb.P() - this.lJ.P(), var4 - this.thickness.P() / 2.0F, this.lJ.P(), this.thickness.P(), this.color.a());
    }

    static {
        NativeLoader.___(292, Crosshair.class);
        NativeRegistration.___292_10(Crosshair.class);
    }

    public Crosshair() {
        super((String) "Crosshair", mx.addon.module.Category.Render);
        this.thickness = this.bz(new mx.addon.setting.DoubleSetting((String) "Thickness", 0.8, 0.0, 20.0, 0.1));
        this.sb = this.bz(new mx.addon.setting.DoubleSetting((String) "Interval", 1.0, 0.0, 20.0, 0.1));
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color"));
        this.aU((String) "准星");
        IZ = this;
    }

    private static native Object yY(char var0);
}
