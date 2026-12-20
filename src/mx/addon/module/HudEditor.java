/*
 * [去混淆] 原类: a.a.a.b.a.a.i.n
 * [去混淆] 新类: mx.addon.module.HudEditor
 * [去混淆] 真实模块名: HudEditor
 * [去混淆] 角色: Client 分类模块类（真实模块名: HudEditor）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.awt.Color;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HudEditor extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting lF;

    public final mx.addon.setting.DoubleSetting rM;

    public final mx.addon.setting.DoubleSetting rK;

    public final mx.addon.setting.DoubleSetting rJ;

    public final mx.addon.setting.DoubleSetting rL;

    public final mx.addon.setting.DoubleSetting rI;

    public final mx.addon.setting.BooleanSetting rG;

    public static HudEditor rD;

    public final mx.addon.setting.EnumSetting rE = this.bB(new mx.addon.setting.EnumSetting((String) "HudStyle", HudStyle.at));

    public final mx.addon.setting.DoubleSetting rH;

    public final mx.addon.setting.ColorSetting rF = this.by(new mx.addon.setting.ColorSetting((String) "BlurColor", new Color(-16773595, true), () -> this.rE.aq(HudStyle.at) || this.rE.aq(HudStyle.av)));

    public static boolean $skidonion$675199263;

    static {
        NativeLoader.___(149, HudEditor.class);
        NativeRegistration.___149_10(HudEditor.class);
    }

    public HudEditor() {
        super((String) "HudEditor", (String) "HudEditor", mx.addon.module.Category.Client);
        this.rG = this.bA(new mx.addon.setting.BooleanSetting((String) "Light", true));
        this.rH = this.bz(new mx.addon.setting.DoubleSetting((String) "HudRound", 2.0, 1.0, 15.0));
        this.lF = this.bz(new mx.addon.setting.DoubleSetting((String) "Alpha", 0.9F, 0.0, 1.0, () -> this.rE.aq(HudStyle.au) || this.rE.aq(HudStyle.av)));
        this.rI = this.bz(new mx.addon.setting.DoubleSetting((String) "Blend", 10.0, 1.0, 15.0, () -> this.rE.aq(HudStyle.au) || this.rE.aq(HudStyle.av)));
        this.rJ = this.bz(new mx.addon.setting.DoubleSetting((String) "Outline", 0.5, 0.0, 2.5, () -> this.rE.aq(HudStyle.au) || this.rE.aq(HudStyle.av)));
        this.rK = this.bz(new mx.addon.setting.DoubleSetting((String) "Glow", 0.5, 0.0, 1.0, () -> this.rE.aq(HudStyle.au) || this.rE.aq(HudStyle.av)));
        this.rL = this.bz(new mx.addon.setting.DoubleSetting((String) "BlurOpacity", 0.55F, 0.0, 1.0, () -> this.rE.aq(HudStyle.at) || this.rE.aq(HudStyle.av)));
        this.rM = this.bz(new mx.addon.setting.DoubleSetting((String) "BlurStrength", 20.0, 5.0, 50.0, () -> this.rE.aq(HudStyle.at) || this.rE.aq(HudStyle.av)));
        this.aU((String) "界面编辑器");
        rD = this;
    }

    @Override
    public void v() {
        if (!(Bh.screen instanceof mx.addon.gui.ClickGuiScreen)) {
            Bh.setScreen(mx.addon.gui.ClickGuiScreen.o());
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (!(Bh.screen instanceof mx.addon.gui.ClickGuiScreen)) {
            this.bl();
        }
    }

    private static native Object a(char var0);
}
