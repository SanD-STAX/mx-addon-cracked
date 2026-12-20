/*
 * [去混淆] 原类: a.a.a.b.a.a.a.f
 * [去混淆] 新类: mx.addon.module.VClipMace
 * [去混淆] 真实模块名: VClipMace
 * [去混淆] 角色: Mace 分类模块类（真实模块名: VClipMace）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.RotationRequestEvent;
import mx.addon.module.Criticals;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class VClipMace extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting attackDelay;

    private boolean oI;

    private final mx.addon.setting.DoubleSetting fov;

    private final mx.addon.setting.DoubleSetting height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 8.0, 3.0, 15.0, 0.5).X((String) "m").Z((String) "高度"));

    private final mx.addon.setting.DoubleSetting attackRange;

    private Entity oJ;

    private final mx.addon.setting.DoubleSetting returnOffset;

    private final mx.addon.setting.BooleanSetting holdAura;

    public static VClipMace ow;

    private long oH;

    private final mx.addon.setting.DoubleSetting minFall;

    private final mx.addon.setting.BooleanSetting playerOnly;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting requireMace;

    private final mx.addon.setting.DoubleSetting loopDelay;

    private VClipMacePhase oF;

    private final mx.addon.setting.BooleanSetting swing;

    private long oG;

    private final mx.addon.setting.DoubleSetting upStep = this.bz(new mx.addon.setting.DoubleSetting((String) "UpStep", 1.0, 0.5, 4.0, 0.1).Z((String) "上升步长"));

    private final mx.addon.setting.BooleanSetting yawStep;

    private Vec3 cO;

    private final mx.addon.setting.DoubleSetting fallStep = this.bz(new mx.addon.setting.DoubleSetting((String) "FallStep", 2.0, 0.5, 6.0, 0.1).Z((String) "下落步长"));

    private final mx.addon.setting.BooleanSetting checkFov;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.BooleanSetting autoSwitch;

    private final mx.addon.setting.DoubleSetting priority;

    private final mx.addon.setting.BooleanSetting requireAura;

    public static boolean $skidonion$519528380;

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG() && !event.s()) {
            if (this.mY()) {
                if (this.oF == VClipMacePhase.gD) {
                    if (System.currentTimeMillis() - this.oH >= (long) this.loopDelay.O()) {
                        this.oJ = this.nc();
                        if (this.oJ != null) {
                            this.oF = VClipMacePhase.gE;
                        }
                    }
                } else {
                    this.mZ();
                }
            }
        }
    }

    private native boolean nd();

    public static native boolean mN();

    @EventSubscribe(c = 250)
    public void C(PacketSendEvent event) {
        if (!bG() && !this.oI && this.holdAura.u()) {
            if (event.o() instanceof ServerboundInteractPacket var3) {
                if (Criticals.BZ(var3) == ActionType.ATTACK) {
                    Entity var5 = Criticals.ox(var3);
                    Entity var4 = this.lC();
                    if (var5 != null && var5 == var4) {
                        event.p();
                    }
                }
            }
        }
    }

    @Override
    public String ak() {
        return String.format((String) "%.1f", this.height.O());
    }

    private native Entity lC();

    public VClipMace() {
        super((String) "VClipMace", (String) "VClips up, fly-steps back down, and attacks Aura's target for mace damage.", mx.addon.module.Category.Mace);
        this.returnOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "ReturnOffset", 0.1, 0.0, 0.5, 0.01).X((String) "m").Z((String) "悬浮偏移"));
        this.attackRange = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackRange", 6.0, 1.0, 7.0, 0.1).X((String) "m").Z((String) "攻击距离"));
        this.minFall = this.bz(new mx.addon.setting.DoubleSetting((String) "MinFall", 1.5, 0.0, 6.0, 0.1).X((String) "m").Z((String) "最小下落"));
        this.attackDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "AttackDelay", 0.0, 0.0, 1000.0, 10.0).X((String) "ms").Z((String) "攻击延迟"));
        this.loopDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "LoopDelay", 0.0, 0.0, 1000.0, 10.0).X((String) "ms").Z((String) "循环延迟"));
        this.requireAura = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireAura", true).D((String) "需要杀戮"));
        this.requireMace = this.bA(new mx.addon.setting.BooleanSetting((String) "RequireMace", true).D((String) "需要重锤"));
        this.autoSwitch = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoSwitch", false, () -> this.requireMace.u()).D((String) "自动切换"));
        this.holdAura = this.bA(new mx.addon.setting.BooleanSetting((String) "HoldAura", true).D((String) "拦截杀戮"));
        this.playerOnly = this.bA(new mx.addon.setting.BooleanSetting((String) "PlayerOnly", true).D((String) "仅玩家"));
        this.swing = this.bA(new mx.addon.setting.BooleanSetting((String) "Swing", true).D((String) "挥动手臂"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true).B().D((String) "旋转"));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false, this.rotate::y).D((String) "偏航步进"));
        this.checkFov = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckFov", true, () -> this.rotate.y() && this.yawStep.u()).D((String) "检查视野"));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 35.0, 0.0, 180.0, 1.0, () -> this.rotate.y() && this.yawStep.u() && this.checkFov.u()).Z((String) "视野角度"));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.2, 0.01, 1.0, 0.01, () -> this.rotate.y() && this.yawStep.u()).Z((String) "旋转步数"));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 80.0, 0.0, 100.0, 1.0, () -> this.rotate.y() && this.yawStep.u()).Z((String) "优先级"));
        this.oF = VClipMacePhase.gD;
        this.aU((String) "tp上升锤");
        ow = this;
    }

    @EventSubscribe
    public void al(RotationRequestEvent event) {
        Entity var2 = this.lC();
        if (var2 != null && this.rotate.u() && this.yawStep.u()) {
            this.cO = this.mW(var2);
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    private native Entity nc();

    private native double mV(Entity target);

    private native void na();

    private native boolean mY();

    private native boolean mU(Entity target);

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            this.oG = 0L;
            this.oH = 0L;
            this.oI = false;
            this.oJ = null;
            this.cO = null;
            this.oF = VClipMacePhase.gD;
        }
    }

    private native Vec3 mW(Entity target);

    static {
        NativeLoader.___(126, VClipMace.class);
        NativeRegistration.___126_200(VClipMace.class);
    }

    @Override
    public void z() {
        this.oF = VClipMacePhase.gD;
        this.oJ = null;
        this.cO = null;
    }

    private native boolean fP(Vec3 vec);

    private native void ne(int slot);

    private native void nb(double x, double y, double z, double offset);

    private native int nf();

    private native void mZ();

    private static native Object ng(char var0);
}
