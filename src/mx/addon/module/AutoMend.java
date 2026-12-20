/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aG
 * [去混淆] 新类: mx.addon.module.AutoMend
 * [去混淆] 真实模块名: AutoMend
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoMend）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.item.Items;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoMend extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting onlyGround;

    private final mx.addon.setting.BooleanSetting instant;

    public static AutoMend Td;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private boolean bP;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.math.CooldownTimer bO;

    boolean Tf;

    public final mx.addon.setting.BooleanSetting onlyBroken;

    public final mx.addon.setting.BooleanSetting eH;

    public final mx.addon.setting.EnumSetting Pn;

    public final mx.addon.setting.BooleanSetting rotation = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotation", true).B());

    private final mx.addon.setting.BooleanSetting usingPause;

    int Tg;

    public static boolean $skidonion$2110600873;

    @Override
    public void v() {
        boolean var1 = this.Tf = !this.rotation.u() || this.instant.u();
        if (bG()) {
            this.bl();
        } else {
            this.Tg = mx.addon.nativebridge.NativeBridge03.yV(Items.EXPERIENCE_BOTTLE);
        }
    }

    public native boolean HC();

    @Override
    public String ak() {
        return String.valueOf(this.Tg);
    }

    @EventSubscribe(c = -200)
    public native void HB(mx.addon.event.RotationApplyEvent event);

    static {
        NativeLoader.___(414, AutoMend.class);
        NativeRegistration.___414_50(AutoMend.class);
    }

    public native void HA();

    public native boolean bN();

    @Override
    public void z() {
        this.bP = false;
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.bP = this.HC();
        if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
            if (this.Tf && this.bN() && this.bO.h(this.delay.Q() * 20L) && (!this.onlyGround.u() || Bh.player.onGround())) {
                this.Tg = mx.addon.nativebridge.NativeBridge03.yV(Items.EXPERIENCE_BOTTLE) - 1;
                if (this.rotation.u() && this.instant.u()) {
                    MxAddon.m.Cn(MxAddon.m.MU, 88.0F);
                }
                this.HA();
                if (this.rotation.u() && this.instant.u()) {
                    MxAddon.m.Ck();
                }
            }
            if (this.eH.u() && !this.bN()) {
                this.bl();
            }
        }
    }

    public AutoMend() {
        super((String) "AutoMend", mx.addon.module.Category.Combat);
        this.instant = this.bA(new mx.addon.setting.BooleanSetting((String) "Instant", false, this.rotation::y));
        this.onlyBroken = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyBroken", true));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 3, 0, 5));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.Pn = this.bB(new mx.addon.setting.EnumSetting((String) "InteractSwing", mx.addon.module.enums.EventSide.ax));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true));
        this.onlyGround = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", true));
        this.eH = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true));
        this.bO = new mx.addon.math.CooldownTimer();
        this.Tf = false;
        this.Tg = 0;
        this.bP = false;
        this.aU((String) "自动经验瓶");
        Td = this;
    }

    private static native Object HF(char var0);
}
