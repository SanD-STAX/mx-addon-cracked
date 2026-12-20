/*
 * [去混淆] 原类: a.a.a.b.a.a.h.az
 * [去混淆] 新类: mx.addon.module.CombatAssistant
 * [去混淆] 真实模块名: CombatAssistant
 * [去混淆] 角色: Combat 分类模块类（真实模块名: CombatAssistant）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CombatAssistant extends mx.addon.module.Module {

    private Vec3 Qn;

    private Player jc;

    private int Qx;

    private final mx.addon.setting.DoubleSetting burrowStationarySpeed;

    private CombatAssistantState Qs;

    private final mx.addon.setting.BooleanSetting autoBurrow;

    private final mx.addon.math.CooldownTimer QA;

    private final mx.addon.setting.BooleanSetting regearAnywhere;

    private final mx.addon.setting.BooleanSetting burrowStationary;

    private final mx.addon.setting.BooleanSetting autoWeb;

    private final mx.addon.setting.DoubleSetting holeRange;

    private final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", CombatAssistantPage.db));

    private final mx.addon.setting.DoubleSetting defenseRange;

    private final mx.addon.setting.DoubleSetting totemMin;

    private BlockPos QH;

    private int Qy;

    private Vec3 QM;

    private final mx.addon.setting.BooleanSetting apple;

    private boolean Qp;

    private final mx.addon.setting.DoubleSetting regearRetries;

    private final mx.addon.setting.DoubleSetting jumpDistance;

    private final mx.addon.setting.DoubleSetting turtleMin;

    private int QC;

    private final mx.addon.setting.BooleanSetting stepAssist;

    private final mx.addon.setting.BooleanSetting chase;

    private final mx.addon.setting.BooleanSetting autoJump;

    private final mx.addon.setting.DoubleSetting pearlRange;

    private final mx.addon.math.CooldownTimer Qz;

    private BlockPos QF;

    private final mx.addon.setting.BooleanSetting voidHammer;

    private final mx.addon.setting.BooleanSetting pearlChase;

    private final mx.addon.setting.DoubleSetting appleHealth;

    private boolean QJ;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting autoCrystal;

    private final mx.addon.setting.BooleanSetting autoPot;

    private final mx.addon.math.CooldownTimer Qr;

    private final mx.addon.math.CooldownTimer QI;

    private final Map Qm;

    private final mx.addon.setting.BooleanSetting lowWalk;

    public static CombatAssistant Pt;

    private final mx.addon.setting.BooleanSetting scaffoldFallback;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.DoubleSetting burrowDelay;

    private CombatAssistantMode QK;

    private final mx.addon.setting.BooleanSetting lowHole;

    private final mx.addon.setting.BooleanSetting pistonCrystal;

    private final mx.addon.setting.DoubleSetting rotatePriority;

    private final mx.addon.setting.DoubleSetting stopDistance;

    private final mx.addon.setting.BooleanSetting webBreak;

    private boolean QB;

    private final mx.addon.setting.DoubleSetting stuckTicks;

    private final mx.addon.setting.DoubleSetting targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 20.0, 0.0, 64.0, 0.5, () -> this.page.al() == CombatAssistantPage.db).X((String) "m").Z((String) "追击范围"));

    private final mx.addon.setting.DoubleSetting predict;

    private final mx.addon.math.CooldownTimer QD;

    private int QL;

    private final mx.addon.setting.BooleanSetting autoRegear;

    private boolean Qv;

    private final mx.addon.setting.BooleanSetting autoMine;

    private final mx.addon.math.CooldownTimer Qt;

    private boolean Qo;

    private int Qw;

    private final mx.addon.setting.DoubleSetting moveSpeed;

    private boolean Qu;

    private final Set Ql;

    private final mx.addon.setting.DoubleSetting lowWalkRange;

    private final mx.addon.setting.DoubleSetting regearTimeout;

    private final mx.addon.setting.BooleanSetting holeOnRegear;

    private final mx.addon.math.CooldownTimer jV;

    private final mx.addon.math.CooldownTimer QN;

    private final mx.addon.setting.BooleanSetting cevBreaker;

    private final mx.addon.setting.DoubleSetting eatTimeout;

    private final mx.addon.setting.DoubleSetting hammerTime;

    private final mx.addon.math.CooldownTimer QE;

    private final mx.addon.setting.BooleanSetting chaseDefense;

    private final mx.addon.setting.DoubleSetting relocateMs;

    private final mx.addon.math.CooldownTimer QG;

    private Vec3 Qq;

    private final mx.addon.setting.DoubleSetting burrowRange;

    private final mx.addon.setting.BooleanSetting burrowTwice;

    public static boolean $skidonion$263376720;

    private native double Fi();

    private native boolean Fx(Player enemy);

    private native void EZ();

    private native BlockPos EP();

    private native boolean EW();

    private native void Ff();

    private native void ER();

    private native void EX();

    private native void Fn();

    private native void Ft();

    private native BlockPos EN();

    private native BlockPos Fu();

    private native void Fb();

    private native void Fj();

    private native void Fd();

    private native boolean Fq();

    private native boolean Fe();

    @EventSubscribe
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (!bG()) {
            if (!mx.addon.module.HoleSnap.rm.bb()) {
                if (!Bh.player.isHandsBusy() && !Bh.player.getAbilities().flying && !Bh.player.isFallFlying()) {
                    Vec3 var2 = this.Qq != null ? this.Qq : this.Qn;
                    boolean var3 = this.Qq != null;
                    if (var2 != null && (var3 || this.chase.u())) {
                        if (!var3 && this.jc == null) {
                            this.Fj();
                        } else {
                            double var4 = var2.x - Bh.player.getX();
                            double var6 = var2.z - Bh.player.getZ();
                            double var8 = Math.sqrt(var4 * var4 + var6 * var6);
                            if (var8 < this.Fi()) {
                                this.Fj();
                            } else {
                                Bh.player.input.forwardImpulse = 1.0F;
                                Bh.player.input.leftImpulse = 0.0F;
                                Bh.player.setSprinting(true);
                                this.QJ = true;
                                double var10 = mx.addon.nativebridge.NativeBridge01.ai(true);
                                if (Bh.player.isSprinting()) {
                                    var10 *= 1.3;
                                }
                                double var12 = var10 * (this.moveSpeed.O() / 100.0);
                                var12 = Math.min(var12, var8);
                                event.N(var4 / var8 * var12);
                                event.P(var6 / var8 * var12);
                                if (Bh.player.onGround()) {
                                    if (var2.y > Bh.player.getY() + 0.6) {
                                        Bh.player.input.jumping = true;
                                    } else if (!var3 && !this.Qp && this.autoJump.u() && var8 > this.jumpDistance.O()) {
                                        Bh.player.input.jumping = true;
                                    }
                                }
                            }
                        }
                    } else {
                        this.Fj();
                    }
                }
            }
        }
    }

    private native void EM();

    private native int Fz();

    private native boolean hJ(ItemStack stack);

    @Override
    public String ak() {
        if (this.QB) {
            return (String) "Regear";
        } else if (this.QK != CombatAssistantMode.il) {
            return this.QK == CombatAssistantMode.im ? (String) "Step" : (String) "Scaffold";
        } else {
            return this.jc == null ? null : this.jc.getName().getString();
        }
    }

    private native BlockPos Fv(boolean requireLow);

    private native void ET();

    private native void Fh();

    private native Vec3 EQ(Player enemy);

    public CombatAssistant() {
        super((String) "CombatAssistant", mx.addon.module.Category.Combat);
        this.chase = this.bA(new mx.addon.setting.BooleanSetting((String) "Chase", true, () -> this.page.al() == CombatAssistantPage.db).D((String) "自动走位追敌"));
        this.moveSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "MoveSpeed", 130.0, 10.0, 300.0, 1.0, () -> this.page.al() == CombatAssistantPage.db).X((String) "%").Z((String) "走位速度"));
        this.stopDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "StopDistance", 2.5, 0.5, 6.0, 0.1, () -> this.page.al() == CombatAssistantPage.db).X((String) "m").Z((String) "停止距离"));
        this.autoJump = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoJump", true, () -> this.page.al() == CombatAssistantPage.db && this.chase.u()).D((String) "追击起跳"));
        this.jumpDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "JumpDistance", 3.0, 1.0, 8.0, 0.5, () -> this.page.al() == CombatAssistantPage.db && this.chase.u() && this.autoJump.u()).X((String) "m").Z((String) "起跳距离"));
        this.predict = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict", 2, 0, 20, () -> this.page.al() == CombatAssistantPage.db).X((String) "t").Z((String) "目标预测tick"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, () -> this.page.al() == CombatAssistantPage.db).D((String) "注视目标"));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.5, 0.1, 1.0, 0.01, () -> this.page.al() == CombatAssistantPage.db && this.rotate.u()).Z((String) "旋转步进"));
        this.rotatePriority = this.bz(new mx.addon.setting.DoubleSetting((String) "RotatePriority", 1.0, 0.0, 100.0, 1.0, () -> this.page.al() == CombatAssistantPage.db && this.rotate.u()).Z((String) "旋转优先级"));
        this.chaseDefense = this.bA(new mx.addon.setting.BooleanSetting((String) "ChaseDefense", true, () -> this.page.al() == CombatAssistantPage.db).D((String) "追人防守"));
        this.defenseRange = this.bz(new mx.addon.setting.DoubleSetting((String) "DefenseRange", 3.0, 1.0, 8.0, 0.5, () -> this.page.al() == CombatAssistantPage.db && this.chaseDefense.u()).X((String) "m").Z((String) "防守距离"));
        this.autoCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoCrystal", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "自动水晶"));
        this.autoWeb = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoWeb", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "蜘蛛网光环"));
        this.autoPot = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoPot", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "自动药水"));
        this.autoMine = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoMine", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "自动挖掘"));
        this.webBreak = this.bA(new mx.addon.setting.BooleanSetting((String) "WebBreak", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "挖脚下蛛网"));
        this.pistonCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "PistonCrystal", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "活塞水晶"));
        this.cevBreaker = this.bA(new mx.addon.setting.BooleanSetting((String) "CevBreaker", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "自动炸头"));
        this.pearlChase = this.bA(new mx.addon.setting.BooleanSetting((String) "PearlChase", true, () -> this.page.al() == CombatAssistantPage.dc).D((String) "珍珠追人"));
        this.pearlRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PearlRange", 32.0, 5.0, 64.0, 1.0, () -> this.page.al() == CombatAssistantPage.dc && this.pearlChase.u()).X((String) "m").Z((String) "珍珠检测范围"));
        this.autoBurrow = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoBurrow", true, () -> this.page.al() == CombatAssistantPage.dd).D((String) "卡黑曜石"));
        this.burrowTwice = this.bA(new mx.addon.setting.BooleanSetting((String) "BurrowTwice", true, () -> this.page.al() == CombatAssistantPage.dd && this.autoBurrow.u()).D((String) "连续两次"));
        this.burrowRange = this.bz(new mx.addon.setting.DoubleSetting((String) "BurrowRange", 4.0, 1.0, 8.0, 0.5, () -> this.page.al() == CombatAssistantPage.dd && this.autoBurrow.u()).X((String) "m").Z((String) "卡位距离"));
        this.burrowDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "BurrowDelay", 1000.0, 100.0, 5000.0, 50.0, () -> this.page.al() == CombatAssistantPage.dd && this.autoBurrow.u()).X((String) "ms").Z((String) "卡位间隔"));
        this.stepAssist = this.bA(new mx.addon.setting.BooleanSetting((String) "StepAssist", true, () -> this.page.al() == CombatAssistantPage.dd).D((String) "步行辅助脱困"));
        this.scaffoldFallback = this.bA(new mx.addon.setting.BooleanSetting((String) "ScaffoldFallback", true, () -> this.page.al() == CombatAssistantPage.dd).D((String) "自动搭路兜底"));
        this.stuckTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "StuckTicks", 8, 2, 60, () -> this.page.al() == CombatAssistantPage.dd).Z((String) "卡住判定"));
        this.holeOnRegear = this.bA(new mx.addon.setting.BooleanSetting((String) "HoleOnRegear", true, () -> this.page.al() == CombatAssistantPage.dd).D((String) "补给时进坑拉坑"));
        this.lowHole = this.bA(new mx.addon.setting.BooleanSetting((String) "LowHole", true, () -> this.page.al() == CombatAssistantPage.dd && this.holeOnRegear.u()).D((String) "只找低处坑"));
        this.holeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "HoleRange", 8.0, 1.0, 24.0, 0.5, () -> this.page.al() == CombatAssistantPage.dd && this.holeOnRegear.u()).X((String) "m").Z((String) "找坑范围"));
        this.lowWalk = this.bA(new mx.addon.setting.BooleanSetting((String) "LowWalk", true, () -> this.page.al() == CombatAssistantPage.dd).D((String) "走位入低坑"));
        this.lowWalkRange = this.bz(new mx.addon.setting.DoubleSetting((String) "LowWalkRange", 6.0, 2.0, 16.0, 0.5, () -> this.page.al() == CombatAssistantPage.dd && this.lowWalk.u()).X((String) "m").Z((String) "低坑范围"));
        this.burrowStationary = this.bA(new mx.addon.setting.BooleanSetting((String) "BurrowStationary", true, () -> this.page.al() == CombatAssistantPage.dd && this.autoBurrow.u()).D((String) "敌人不动也卡"));
        this.burrowStationarySpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "BurrowStationarySpeed", 0.05, 0.0, 0.5, 0.01, () -> this.page.al() == CombatAssistantPage.dd && this.autoBurrow.u() && this.burrowStationary.u()).X((String) "/t").Z((String) "不动判定速度"));
        this.autoRegear = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoRegear", true, () -> this.page.al() == CombatAssistantPage.de).D((String) "自动补给"));
        this.regearAnywhere = this.bA(new mx.addon.setting.BooleanSetting((String) "RegearAnywhere", true, () -> this.page.al() == CombatAssistantPage.de).D((String) "无敌人也补给"));
        this.turtleMin = this.bz(new mx.addon.setting.DoubleSetting((String) "TurtleMin", 2, 0, 10, () -> this.page.al() == CombatAssistantPage.de).Z((String) "神龟阈值"));
        this.totemMin = this.bz(new mx.addon.setting.DoubleSetting((String) "TotemMin", 2, 0, 10, () -> this.page.al() == CombatAssistantPage.de).Z((String) "图腾阈值"));
        this.regearRetries = this.bz(new mx.addon.setting.DoubleSetting((String) "RegearRetries", 3, 1, 10, () -> this.page.al() == CombatAssistantPage.de && this.autoRegear.u()).Z((String) "补给重试次数"));
        this.regearTimeout = this.bz(new mx.addon.setting.DoubleSetting((String) "RegearTimeout", 8000.0, 2000.0, 30000.0, 500.0, () -> this.page.al() == CombatAssistantPage.de && this.autoRegear.u()).X((String) "ms").Z((String) "补给超时"));
        this.relocateMs = this.bz(new mx.addon.setting.DoubleSetting((String) "RelocateMs", 1200.0, 200.0, 5000.0, 100.0, () -> this.page.al() == CombatAssistantPage.de && this.autoRegear.u()).X((String) "ms").Z((String) "换位走位时间"));
        this.apple = this.bA(new mx.addon.setting.BooleanSetting((String) "Apple", true, () -> this.page.al() == CombatAssistantPage.df).D((String) "附魔金苹果"));
        this.appleHealth = this.bz(new mx.addon.setting.DoubleSetting((String) "AppleHealth", 19.0, 0.0, 36.0, 0.5, () -> this.page.al() == CombatAssistantPage.df && this.apple.u()).X((String) "hp").Z((String) "吃苹果血量"));
        this.eatTimeout = this.bz(new mx.addon.setting.DoubleSetting((String) "EatTimeout", 4000.0, 500.0, 10000.0, 100.0, () -> this.page.al() == CombatAssistantPage.df && this.apple.u()).X((String) "ms").Z((String) "吃苹果超时"));
        this.voidHammer = this.bA(new mx.addon.setting.BooleanSetting((String) "VoidHammer", true, () -> this.page.al() == CombatAssistantPage.df && this.apple.u()).D((String) "吃完开虚空锤"));
        this.hammerTime = this.bz(new mx.addon.setting.DoubleSetting((String) "HammerTime", 1500.0, 100.0, 5000.0, 100.0, () -> this.page.al() == CombatAssistantPage.df && this.apple.u() && this.voidHammer.u()).X((String) "ms").Z((String) "锤一下时长"));
        this.Ql = new LinkedHashSet();
        this.Qm = new LinkedHashMap();
        this.Qr = new mx.addon.math.CooldownTimer();
        this.Qs = CombatAssistantState.eP;
        this.Qt = new mx.addon.math.CooldownTimer();
        this.Qw = -1;
        this.Qx = -1;
        this.Qz = new mx.addon.math.CooldownTimer();
        this.QA = new mx.addon.math.CooldownTimer();
        this.jV = new mx.addon.math.CooldownTimer();
        this.QD = new mx.addon.math.CooldownTimer();
        this.QE = new mx.addon.math.CooldownTimer();
        this.QG = new mx.addon.math.CooldownTimer();
        this.QI = new mx.addon.math.CooldownTimer();
        this.QK = CombatAssistantMode.il;
        this.QN = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动cpvp机器人");
        Pt = this;
    }

    @Override
    public void z() {
        this.Fp();
        this.Qs = CombatAssistantState.eP;
        this.Fj();
        this.Fn();
        this.Ft();
        this.jc = null;
        this.Qn = null;
        this.Qq = null;
        this.QK = CombatAssistantMode.il;
        this.QL = 0;
        this.QB = false;
        this.QF = null;
        this.QH = null;
        this.Qp = false;
        this.QJ = false;
    }

    private native BlockPos EO();

    private native BlockPos EV();

    private native void Fs(mx.addon.module.Module module);

    private native boolean Fc();

    private native boolean Fy();

    private native void Fl();

    private native void Fo();

    static {
        NativeLoader.___(381, CombatAssistant.class);
        NativeRegistration.___381_670(CombatAssistant.class);
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!bG()) {
            this.jc = mx.addon.support.CombatTargetUtils.Ec(this.targetRange.O());
            this.EM();
            this.Fk();
            if (this.Qs == CombatAssistantState.eP) {
                this.ER();
                this.Fb();
            }
        }
    }

    private native void Fg();

    private native void EY();

    private native boolean Fw(Player enemy);

    private native void ES();

    private native void Fa();

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (!bG() && this.rotate.u() && this.jc != null) {
            if (this.Qs == CombatAssistantState.eP) {
                event.g(this.jc.getEyePosition(), this.steps.P(), this.rotatePriority.P());
            }
        }
    }

    private native void EU();

    private native void Fp();

    private native void Fm();

    private native void Fk();

    @Override
    public void v() {
        this.Ql.clear();
        this.Qm.clear();
        this.jc = null;
        this.Qn = null;
        this.Qq = null;
        this.Qy = 0;
        this.Qs = CombatAssistantState.eP;
        this.Qu = false;
        this.Qz.a();
        this.jV.a();
        this.QA.a();
        this.QB = false;
        this.QC = 0;
        this.QK = CombatAssistantMode.il;
        this.QL = 0;
        this.QM = null;
        this.QF = null;
        this.QH = null;
        this.Qp = false;
        this.QJ = false;
    }

    private native void Fr(mx.addon.module.Module module);

    private static native Object FB(char var0);
}
