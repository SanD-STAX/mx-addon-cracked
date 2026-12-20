/*
 * [去混淆] 原类: a.a.a.b.a.a.d.c
 * [去混淆] 新类: mx.addon.module.MegaTP
 * [去混淆] 真实模块名: MegaTP
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: MegaTP）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.RotationRequestEvent;
import mx.addon.MxAddon;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MegaTP extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting setting0;

    private final mx.addon.math.CooldownTimer az;

    private Vec3 aB;

    private final mx.addon.setting.DoubleSetting setting0Double;

    private final mx.addon.setting.BooleanSetting nn;

    private boolean aC;

    private mx.addon.world.PlayerUtils02 aA;

    private final mx.addon.setting.BooleanSetting setting0Boolean;

    private final mx.addon.math.CooldownTimer ay;

    private final mx.addon.setting.DoubleSetting setting1;

    private final mx.addon.setting.DoubleSetting setting2;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", MegaTPMode.ki));

    public static boolean $skidonion$528659757;

    static {
        NativeLoader.___(29, MegaTP.class);
        NativeRegistration.___29_00(MegaTP.class);
    }

    @Override
    public void v() {
        this.aC = false;
    }

    @Override
    public void am() {
        this.aA = this.ao();
        if (this.aA.a != null && this.aA.b != null) {
            if (Bh.player.isPassenger()) {
                switch((MegaTPMode) this.mode.al()) {
                    case kj:
                        if (this.ay.e(this.setting1.O())) {
                            this.ay.a();
                            if (this.aC) {
                                if (this.az.e(this.setting2.O())) {
                                    this.az.a();
                                    this.aC = false;
                                    this.an(this.aB.x(), this.aB.y() + 0.5, this.aB.z());
                                }
                            } else {
                                this.aB = Bh.player.position();
                                this.an(this.aA.b.getX(), this.aA.b.getY(), this.aA.b.getZ());
                                this.aC = true;
                            }
                        }
                        break;
                    case ki:
                        if (this.ay.e(this.setting1.O())) {
                            this.an(this.aA.a.getX(), this.aA.a.getY() + this.setting0.O(), this.aA.a.getZ());
                            this.ay.a();
                        } else if (this.az.e(this.setting2.O())) {
                            this.an(this.aA.b.getX(), 1000.0, this.aA.b.getZ());
                            this.az.a();
                        }
                }
            }
        }
    }

    public native mx.addon.world.PlayerUtils02 ao();

    public MegaTP() {
        super((String) "MegaTP", mx.addon.module.Category.Exploit);
        this.setting1 = this.bz(new mx.addon.setting.DoubleSetting((String) "T1", 100.0, 0.0, 10000.0, 1.0));
        this.setting2 = this.bz(new mx.addon.setting.DoubleSetting((String) "T2", 100.0, 0.0, 10000.0, 1.0));
        this.setting0 = this.bz(new mx.addon.setting.DoubleSetting((String) "H0", 2.1, 0.0, 5.0, 0.01));
        this.setting0Double = this.bz(new mx.addon.setting.DoubleSetting((String) "P0", 4, 0, 20));
        this.setting0Boolean = this.bA(new mx.addon.setting.BooleanSetting((String) "R0", false));
        this.nn = this.bA(new mx.addon.setting.BooleanSetting((String) "NN", false));
        this.ay = new mx.addon.math.CooldownTimer();
        this.az = new mx.addon.math.CooldownTimer();
        this.aU((String) "神秘传送");
    }

    @Override
    public String ak() {
        return this.aA.a == null ? null : this.aA.a.getName().getString();
    }

    @EventSubscribe
    private void al(RotationRequestEvent event) {
        if (this.setting0Boolean.u() && this.mode.aq(MegaTPMode.kj) && this.aA.b != null) {
            if (Bh.player.isPassenger()) {
                MxAddon.m.Cl(this.aA.b.getEyePosition());
            } else {
                event.g(this.aA.b.getEyePosition(), 1.0F, 10.0F);
            }
        }
    }

    private native void an(double x, double y, double z);

    private static native Object ap(char var0);
}
