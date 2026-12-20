/*
 * [去混淆] 原类: a.a.a.b.a.a.e.s
 * [去混淆] 新类: mx.addon.module.Radar
 * [去混淆] 真实模块名: Radar
 * [去混淆] 角色: HUD 分类模块类（真实模块名: Radar）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Radar extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting lh = this.bz(new mx.addon.setting.DoubleSetting((String) "Size", 80, 20, 300));

    public static Radar Th;

    private final mx.addon.setting.ColorSetting playerColor;

    private final mx.addon.setting.ColorSetting color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(-15724528)));

    public static boolean $skidonion$1298271251;

    private int aH() {
        return MxAddon.A.OY.h();
    }

    private int aI() {
        return MxAddon.A.OY.i();
    }

    @Override
    public void D(GuiGraphics context, float tickDelta) {
        mx.addon.render.RenderUtils.eS(context.pose(), this.aH(), this.aI(), (float) this.lh.O(), (float) this.lh.O(), (float) mx.addon.module.HudEditor.rD.rH.O());
        if (mx.addon.module.HudEditor.rD.rE.aq(mx.addon.module.HudStyle.at)) {
            mx.addon.render.RenderUtils.eM(context.pose(), this.aH(), (float) (this.aI() + (this.lh.O() / 2.0 + 0.25)), (float) (this.aH() + this.lh.O()), (float) (this.aI() + this.lh.O() / 2.0 - 0.25), new Color(1426063359, true));
            mx.addon.render.RenderUtils.eM(context.pose(), (float) (this.aH() + (this.lh.O() / 2.0 - 0.25)), this.aI() - 0.5F, (float) (this.aH() + this.lh.O() / 2.0 + 0.25), (float) (this.aI() + this.lh.O() - 1.0), new Color(1426063359, true));
        } else {
            mx.addon.render.RenderUtils.eN(context.pose(), (float) (this.aH() + (this.lh.O() / 2.0 - 0.5)), (float) (this.aI() + 3.5), (float) (this.aH() + (this.lh.O() / 2.0 + 0.2)), (float) (this.aI() + this.lh.O() - 3.5), this.color.a(), this.color.a(), this.color.a(), this.color.a());
            mx.addon.render.RenderUtils.eN(context.pose(), this.aH() + 3.5F, (float) (this.aI() + (this.lh.O() / 2.0 - 0.2F)), (float) (this.aH() + this.lh.O() - 3.5), (float) (this.aI() + (this.lh.O() / 2.0 + 0.5)), this.color.a(), this.color.a(), this.color.a(), this.color.a());
        }
        for (Player var4 : Bh.level.players()) {
            if (var4 != Bh.player) {
                float var5 = (float) (var4.xo + (var4.xo - var4.getX()) * mx.addon.render.WorldRenderHelper.Dz() - Bh.player.getX()) * 2.0F;
                float var6 = (float) (var4.zo + (var4.zo - var4.getZ()) * mx.addon.render.WorldRenderHelper.Dz() - Bh.player.getZ()) * 2.0F;
                float var7 = (float) Math.cos(Bh.player.getViewYRot(mx.addon.render.WorldRenderHelper.Dz()) * 0.017453292);
                float var8 = (float) Math.sin(Bh.player.getViewYRot(mx.addon.render.WorldRenderHelper.Dz()) * 0.017453292);
                float var9 = -(var6 * var7 - var5 * var8);
                float var10 = -(var5 * var7 + var6 * var8);
                if (var9 > this.lh.O() / 2.0 - 6.0) {
                    var9 = (float) (this.lh.O() / 2.0 - 6.0);
                } else if (var9 < -(this.lh.O() / 2.0 - 8.0)) {
                    var9 = (float) (-(this.lh.O() / 2.0 - 8.0));
                }
                if (var10 > this.lh.O() / 2.0 - 5.0) {
                    var10 = (float) (this.lh.O() / 2.0 - 5.0);
                } else if (var10 < -(this.lh.O() / 2.0 - 5.0)) {
                    var10 = (float) (-(this.lh.O() / 2.0 - 5.0));
                }
                mx.addon.render.RenderUtils.fw(context.pose(), (float) (this.aH() + this.lh.O() / 2.0 + var10 - 2.0), (float) (this.aI() + this.lh.O() / 2.0 + var9 - 2.0), 4.0F, 4.0F, 2.0F, this.playerColor.a());
            }
        }
    }

    public Radar() {
        super((String) "Radar", mx.addon.module.Category.HUD);
        this.playerColor = this.by(new mx.addon.setting.ColorSetting((String) "PlayerColor", new Color(-979657829)));
        this.aU((String) "雷达");
        Th = this;
    }

    static {
        NativeLoader.___(415, Radar.class);
        NativeRegistration.___415_40(Radar.class);
    }

    private static native Object a(char var0);
}
