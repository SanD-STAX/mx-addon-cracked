/*
 * [去混淆] 原类: a.a.a.b.a.a.b.E
 * [去混淆] 新类: mx.addon.module.AutoSign
 * [去混淆] 真实模块名: AutoSign
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoSign）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.network.protocol.game.ServerboundSignUpdatePacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoSign extends mx.addon.module.Module {

    private boolean OD;

    private final String[] OC = new String[] { (String) "", (String) "", (String) "", (String) "" };

    private final mx.addon.setting.BooleanSetting keepEmpty;

    private final mx.addon.setting.BooleanSetting autoFill;

    private boolean OE;

    private final mx.addon.setting.BooleanSetting notify;

    private final mx.addon.setting.StringSetting preview;

    private static int OB;

    public static AutoSign OA;

    public static boolean $skidonion$1745226195;

    private native boolean En();

    private native void Er(String[] lines);

    @Override
    public void bt() {
        this.OE = false;
    }

    @Override
    public String ak() {
        if (!this.OD) {
            return this.En() ? (String) "无模板" : (String) "Empty";
        } else {
            String var1 = this.Eu(this.OC);
            if (var1.length() > 16) {
                var1 = var1.substring(0, 16) + "...";
            }
            return var1;
        }
    }

    static {
        NativeLoader.___(359, AutoSign.class);
        NativeRegistration.___359_40(AutoSign.class);
    }

    public AutoSign() {
        super((String) "AutoSign", (String) "自动告示牌", mx.addon.module.Category.Misc);
        this.OD = false;
        this.OE = false;
        this.autoFill = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoFill", true)).D((String) "自动填写");
        this.keepEmpty = this.bA(new mx.addon.setting.BooleanSetting((String) "KeepEmpty", true)).D((String) "空则沿用");
        this.notify = this.bA(new mx.addon.setting.BooleanSetting((String) "Notify", true)).D((String) "提示");
        this.preview = this.bx(new mx.addon.setting.StringSetting((String) "Preview", (String) "")).ah((String) "模板预览");
        this.aU((String) "自动告示牌");
        OA = this;
    }

    @EventSubscribe
    public void Eo(mx.addon.event.PacketSendEvent event) {
        if (!this.OE) {
            if (event.o() instanceof ServerboundSignUpdatePacket var3) {
                String[] var4 = var3.getLines();
                if (var4 != null && var4.length >= 4) {
                    this.Er(var4);
                }
            }
        }
    }

    public void Eq() {
        this.OE = false;
    }

    private native void Es();

    @Override
    public void z() {
        this.Es();
    }

    @Override
    public void v() {
        this.Et();
    }

    private native boolean Ev(String[] lines);

    private native String Eu(String[] lines);

    public native String[] Ep(String[] current);

    private static native String Ew(String value);

    private native void Et();

    private static native Object Ex(char var0);
}
