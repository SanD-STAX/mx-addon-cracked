/*
 * [去混淆] 原类: a.a.a.b.a.a.c.A
 * [去混淆] 新类: mx.addon.module.AutoTool
 * [去混淆] 真实模块名: AutoTool
 * [去混淆] 角色: Player 分类模块类（真实模块名: AutoTool）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.SoundPlayEvent;
import mx.addon.event.ClientUpdateEvent;
import java.awt.event.KeyEvent;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoTool extends mx.addon.module.Module {

    private boolean Wx;

    private final mx.addon.setting.BooleanSetting autoCast;

    private final mx.addon.setting.BooleanSetting mine = this.bA(new mx.addon.setting.BooleanSetting((String) "Mine", true));

    private final mx.addon.setting.DoubleSetting ticksThrow;

    private int WC;

    private final mx.addon.setting.DoubleSetting ticksCatch;

    private int Wz;

    private int WA;

    private final mx.addon.setting.DoubleSetting ticksAutoCast;

    private int Wy;

    private final mx.addon.setting.BooleanSetting splashDetection;

    private final mx.addon.setting.BooleanSetting fish = this.bA(new mx.addon.setting.BooleanSetting((String) "Fish", true).B());

    private final mx.addon.setting.DoubleSetting detectionRange;

    private boolean WB;

    public static boolean $skidonion$1519557716;

    @Override
    public void v() {
        this.Wx = false;
        this.WB = false;
        this.WC = 0;
    }

    public native void JX();

    @EventSubscribe
    private void JZ(KeyEvent event) {
        if (Bh.options.keyUse.isDown()) {
            this.Wx = false;
        }
    }

    public native void JY();

    @EventSubscribe
    private void zi(SoundPlayEvent event) {
        if (!bG()) {
            if (this.fish.u()) {
                SoundInstance var2 = event.ad;
                FishingHook var3 = Bh.player.fishing;
                if (var3 != null) {
                    if (var2.getLocation().getPath().equals((String) "entity.fishing_bobber.splash") && (!this.splashDetection.u() || mx.addon.math.GeometryUtils.n(var3.getX(), var3.getY(), var3.getZ(), var2.getX(), var2.getY(), var2.getZ()) <= this.detectionRange.O())) {
                        this.Wx = true;
                        this.Wy = this.ticksCatch.Q();
                        this.Wz = 0;
                    }
                }
            }
        }
    }

    public static native int xC(BlockPos pos);

    static {
        NativeLoader.___(462, AutoTool.class);
        NativeRegistration.___462_60(AutoTool.class);
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.JY();
        this.JX();
    }

    public AutoTool() {
        super((String) "AutoTool", mx.addon.module.Category.Player);
        this.autoCast = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoCast", true, this.fish::y));
        this.ticksAutoCast = this.bz(new mx.addon.setting.DoubleSetting((String) "TicksAutoCast", 10, 0, 60, this.fish::y));
        this.ticksCatch = this.bz(new mx.addon.setting.DoubleSetting((String) "TicksCatch", 6, 0, 60, this.fish::y));
        this.ticksThrow = this.bz(new mx.addon.setting.DoubleSetting((String) "TicksThrow", 14, 0, 60, this.fish::y));
        this.splashDetection = this.bA(new mx.addon.setting.BooleanSetting((String) "SplashDetection", false, this.fish::y));
        this.detectionRange = this.bz(new mx.addon.setting.DoubleSetting((String) "DetectionRange", 10, 0, 60, this.fish::y));
        this.aU((String) "自动工具");
    }

    private static native Object Ka(char var0);
}
