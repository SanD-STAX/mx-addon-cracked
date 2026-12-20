/*
 * [去混淆] 原类: a.a.a.b.a.a.h.g
 * [去混淆] 新类: mx.addon.module.AutoWeb
 * [去混淆] 真实模块名: AutoWeb
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoWeb）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.ArrayList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoWeb extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting placeRange;

    private final mx.addon.setting.BooleanSetting feetExtend;

    public final mx.addon.setting.DoubleSetting offset;

    public final mx.addon.setting.DoubleSetting ee;

    public static AutoWeb dZ;

    private final mx.addon.setting.BooleanSetting rotate;

    final ArrayList eh;

    private final mx.addon.setting.DoubleSetting fov;

    public final mx.addon.setting.DoubleSetting ed;

    public final mx.addon.setting.DoubleSetting cf;

    private final mx.addon.setting.BooleanSetting onlyLooking;

    private final mx.addon.setting.BooleanSetting face;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.BooleanSetting feet;

    private final mx.addon.setting.BooleanSetting detectMining;

    private final mx.addon.setting.EnumSetting timing;

    private final mx.addon.math.CooldownTimer O;

    public final mx.addon.setting.DoubleSetting cD;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.BooleanSetting usingPause;

    private final mx.addon.setting.BooleanSetting down;

    private final mx.addon.setting.HoldKeybindSetting holdOff;

    private final mx.addon.setting.BooleanSetting fallFlying;

    int cg;

    public final mx.addon.setting.DoubleSetting bJ;

    private final mx.addon.setting.BooleanSetting preferAnchor;

    private final mx.addon.setting.DoubleSetting priority;

    public final mx.addon.setting.EnumSetting ec = this.bB(new mx.addon.setting.EnumSetting((String) "Page", AutoWebPage.ok));

    public static boolean eb;

    public static boolean ea;

    public Vec3 cO;

    private final mx.addon.setting.BooleanSetting yawStep;

    public static boolean $skidonion$760810965;

    private native boolean fP(Vec3 directionVec);

    public native boolean fN(BlockPos pos, boolean rotate, int slot);

    @Override
    public void z() {
        ea = false;
    }

    private native boolean fK();

    private native boolean fM(BlockPos pos);

    private native void ci(int slot);

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (ea) {
                    eb = true;
                }
                this.ce();
                eb = false;
            }
        }
    }

    private native void ce();

    private native boolean fL(BlockPos pos, Player target);

    public native boolean fO(BlockPos pos, Direction side, boolean rotate, int slot);

    static {
        NativeLoader.___(49, AutoWeb.class);
        NativeRegistration.___49_290(AutoWeb.class);
    }

    private native int fQ();

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.rotate.u() && this.fK() && this.cO != null) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    public AutoWeb() {
        super((String) "AutoWeb", mx.addon.module.Category.Combat);
        this.ed = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 50, 0, 500, () -> this.ec.al() == AutoWebPage.ok));
        this.cf = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 2, 1, 10, () -> this.ec.al() == AutoWebPage.ok));
        this.bJ = this.bz(new mx.addon.setting.DoubleSetting((String) "PredictTicks", 2.0, 0.0, 50.0, 1.0, () -> this.ec.al() == AutoWebPage.ok));
        this.ee = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxWebs", 2.0, 1.0, 8.0, 1.0, () -> this.ec.al() == AutoWebPage.ok));
        this.offset = this.bz(new mx.addon.setting.DoubleSetting((String) "Offset", 0.25, 0.0, 0.3, 0.01, () -> this.ec.al() == AutoWebPage.ok));
        this.placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 5.0, 0.0, 6.0, 0.1, () -> this.ec.al() == AutoWebPage.ok));
        this.cD = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 8.0, 0.0, 8.0, 0.1, () -> this.ec.al() == AutoWebPage.ok));
        this.eh = new ArrayList();
        this.preferAnchor = this.bA(new mx.addon.setting.BooleanSetting((String) "PreferAnchor", true, () -> this.ec.al() == AutoWebPage.ok));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", true, () -> this.ec.al() == AutoWebPage.ok));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od, () -> this.ec.al() == AutoWebPage.ok));
        this.feet = this.bA(new mx.addon.setting.BooleanSetting((String) "Feet", true, () -> this.ec.al() == AutoWebPage.ok));
        this.feetExtend = this.bA(new mx.addon.setting.BooleanSetting((String) "FeetExtend", true, () -> this.ec.al() == AutoWebPage.ok));
        this.face = this.bA(new mx.addon.setting.BooleanSetting((String) "Face", true, () -> this.ec.al() == AutoWebPage.ok));
        this.down = this.bA(new mx.addon.setting.BooleanSetting((String) "Down", true, () -> this.ec.al() == AutoWebPage.ok));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true, () -> this.ec.al() == AutoWebPage.ok));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true, () -> this.ec.al() == AutoWebPage.ok));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.ec.al() == AutoWebPage.ol).B());
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, () -> this.rotate.y() && this.ec.al() == AutoWebPage.ol).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoWebPage.ol));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.3, 0.1, 1.0, 0.01, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoWebPage.ol));
        this.onlyLooking = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyLooking", true, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoWebPage.ol));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, () -> this.rotate.y() && this.yawStep.y() && this.onlyLooking.u() && this.ec.al() == AutoWebPage.ol));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, () -> this.rotate.y() && this.yawStep.y() && this.ec.al() == AutoWebPage.ol));
        this.holdOff = this.bD(new mx.addon.setting.HoldKeybindSetting((String) "HoldOff", -1, () -> this.ec.al() == AutoWebPage.ok).K((String) "长按关闭"));
        this.O = new mx.addon.math.CooldownTimer();
        this.cO = null;
        this.cg = 0;
        this.aU((String) "蜘蛛网光环");
        dZ = this;
    }

    @Override
    public String ak() {
        return this.eh.isEmpty() ? null : (String) "Working";
    }

    private static native Object fS(char var0);
}
