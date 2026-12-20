/*
 * [去混淆] 原类: a.a.a.b.a.a.d.z
 * [去混淆] 新类: mx.addon.module.Phase
 * [去混淆] 真实模块名: Phase
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: Phase）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.RotationRequestEvent;
import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.decoration.Painting;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.LadderBlock;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.ScaffoldingBlock;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Phase extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting priority;

    private final mx.addon.setting.BooleanSetting sync;

    public static Phase Sc;

    private final mx.addon.setting.DoubleSetting steps;

    private final mx.addon.setting.BooleanSetting itemFrame;

    private final mx.addon.setting.EnumSetting timing;

    public final mx.addon.setting.BooleanSetting correct;

    private final mx.addon.setting.BooleanSetting fallFlying;

    public final mx.addon.setting.BooleanSetting bI;

    private final mx.addon.setting.DoubleSetting factor;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", PhaseMode.dw));

    private final mx.addon.setting.BooleanSetting packetMine;

    public Vec3 cO;

    Vec3 rv;

    private final mx.addon.setting.BooleanSetting paint;

    public final mx.addon.setting.DoubleSetting pd;

    private final mx.addon.setting.DoubleSetting fov;

    public final mx.addon.setting.BooleanSetting dynamicPitch;

    private final mx.addon.setting.BooleanSetting scaffolding;

    private final mx.addon.setting.BooleanSetting crystal;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting yawStep;

    public final mx.addon.setting.BooleanSetting onEnable = this.bA(new mx.addon.setting.BooleanSetting((String) "OnEnable", true));

    private final mx.addon.setting.BooleanSetting onlyHard;

    private final mx.addon.setting.BooleanSetting breakSetting;

    public static boolean $skidonion$124348534;

    private native Vec3 GX();

    private native boolean fK();

    private native void GW();

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            if (mx.addon.module.AutoPearl.Pm.bK.u()) {
                if (mx.addon.nativebridge.NativeBridge03.An(Items.ENDER_PEARL) == -1) {
                    this.bl();
                    return;
                }
            } else if (mx.addon.nativebridge.NativeBridge03.pv(Items.ENDER_PEARL) == -1) {
                this.bl();
                return;
            }
            if (this.onEnable.u()) {
                if (!this.bI.u() || Bh.player.onGround() || mx.addon.world.WorldUtils06.py(Bh.player.blockPosition()) instanceof LadderBlock) {
                    if (this.breakSetting.u()) {
                        if (this.scaffolding.u()) {
                            BlockPos var1 = mx.addon.nativebridge.NativeBridge02.zs(true);
                            BlockPos var2 = var1.above();
                            if (mx.addon.world.WorldUtils06.py(var1) instanceof ScaffoldingBlock) {
                                this.gx(var1);
                                return;
                            }
                            if (mx.addon.world.WorldUtils06.py(var2) instanceof ScaffoldingBlock) {
                                this.gx(var2);
                                return;
                            }
                        }
                        for (Entity var5 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                            if (var5 instanceof EndCrystal && this.crystal.u()) {
                                if (!(var5.getY() >= Bh.player.getY()) && var5.getBoundingBox().intersects(Bh.player.getBoundingBox())) {
                                    mx.addon.support.CombatTargetUtils.DY(var5, this.rotate.u());
                                }
                            } else if (this.itemFrame.u() && var5 instanceof ItemFrame var3) {
                                if (var5.getBoundingBox().intersects(new AABB(Bh.player.blockPosition()))) {
                                    if (!var3.getItem().isEmpty()) {
                                        mx.addon.support.CombatTargetUtils.DY(var5, this.rotate.u());
                                    }
                                    mx.addon.support.CombatTargetUtils.DY(var5, this.rotate.u());
                                }
                            } else if (this.paint.u() && var5 instanceof Painting && var5.getBoundingBox().intersects(new AABB(Bh.player.blockPosition()))) {
                                mx.addon.support.CombatTargetUtils.DY(var5, this.rotate.u());
                            }
                        }
                    }
                    this.cO = null;
                    this.GW();
                    if (!this.fK()) {
                        if (!mx.addon.module.AutoPearl.Pm.bK.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                            if (!Blink.FS.bb() || !Blink.FS.FV.u()) {
                                mx.addon.module.Velocity.jE.jV.a();
                                mx.addon.module.AutoPearl.Pm.nv(this.N(), this.O());
                                this.bl();
                            }
                        }
                    }
                }
            }
        }
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (!mx.addon.module.AutoPearl.Pm.bK.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                    if (!Blink.FS.bb() || !Blink.FS.FV.u()) {
                        if (!this.bI.u() || Bh.player.onGround() || mx.addon.world.WorldUtils06.py(Bh.player.blockPosition()) instanceof LadderBlock) {
                            if (this.breakSetting.u()) {
                                if (this.scaffolding.u()) {
                                    BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zs(true);
                                    BlockPos var3 = var2.above();
                                    if (mx.addon.world.WorldUtils06.py(var2) instanceof ScaffoldingBlock) {
                                        this.gx(var2);
                                        return;
                                    }
                                    if (mx.addon.world.WorldUtils06.py(var3) instanceof ScaffoldingBlock) {
                                        this.gx(var3);
                                        return;
                                    }
                                }
                                for (Entity var6 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                                    if (var6 instanceof EndCrystal && this.crystal.u()) {
                                        if (!(var6.getY() >= Bh.player.getY()) && var6.getBoundingBox().intersects(Bh.player.getBoundingBox())) {
                                            mx.addon.support.CombatTargetUtils.DY(var6, this.rotate.u());
                                        }
                                    } else if (this.itemFrame.u() && var6 instanceof ItemFrame var4) {
                                        if (var6.getBoundingBox().intersects(new AABB(Bh.player.blockPosition()))) {
                                            if (!var4.getItem().isEmpty()) {
                                                mx.addon.support.CombatTargetUtils.DY(var6, this.rotate.u());
                                            }
                                            mx.addon.support.CombatTargetUtils.DY(var6, this.rotate.u());
                                        }
                                    } else if (this.paint.u() && var6 instanceof Painting && var6.getBoundingBox().intersects(new AABB(Bh.player.blockPosition()))) {
                                        mx.addon.support.CombatTargetUtils.DY(var6, this.rotate.u());
                                    }
                                }
                            }
                            if (!this.fK()) {
                                mx.addon.module.Velocity.jE.jV.a();
                                mx.addon.module.AutoPearl.Pm.nv(this.N(), this.O());
                            } else {
                                this.GW();
                                if (!this.fP(this.rv)) {
                                    return;
                                }
                                mx.addon.module.Velocity.jE.jV.a();
                                if (this.sync.u()) {
                                    mx.addon.module.AutoPearl.Pm.nv(this.N(), this.O());
                                } else {
                                    this.GY();
                                }
                            }
                            this.bl();
                        }
                    }
                }
            }
        }
    }

    public native void GY();

    public Phase() {
        super((String) "Phase", mx.addon.module.Category.Exploit);
        this.bI = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyGround", true));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true).B());
        this.scaffolding = this.bA(new mx.addon.setting.BooleanSetting((String) "Scaffolding", true, this.breakSetting::y));
        this.packetMine = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketMine", false, this.breakSetting::y));
        this.crystal = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystal", true, this.breakSetting::y));
        this.itemFrame = this.bA(new mx.addon.setting.BooleanSetting((String) "ItemFrame", true, this.breakSetting::y));
        this.paint = this.bA(new mx.addon.setting.BooleanSetting((String) "Paint", true, this.breakSetting::y));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true, this.breakSetting::y));
        this.correct = this.bA(new mx.addon.setting.BooleanSetting((String) "Correct", true));
        this.dynamicPitch = this.bA(new mx.addon.setting.BooleanSetting((String) "DynamicPitch", true, this.correct::u).B());
        this.factor = this.bz(new mx.addon.setting.DoubleSetting((String) "Factor", 0.5, 0.0, 1.0, 0.01, () -> this.dynamicPitch.y() && this.correct.u()));
        this.onlyHard = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyHard", false, () -> this.dynamicPitch.y() && this.correct.u()));
        this.pd = this.bz(new mx.addon.setting.DoubleSetting((String) "Pitch", 88, 0, 90, () -> !this.dynamicPitch.u() || !this.correct.u()));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od));
        this.yawStep = this.bA(new mx.addon.setting.BooleanSetting((String) "YawStep", false).B());
        this.fallFlying = this.bA(new mx.addon.setting.BooleanSetting((String) "FallFlying", true, this.yawStep::y));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.05, 0.0, 1.0, 0.01, this.yawStep::y));
        this.fov = this.bz(new mx.addon.setting.DoubleSetting((String) "Fov", 20.0, 0.0, 360.0, 0.1, this.yawStep::y));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 100, 0, 100, this.yawStep::y));
        this.sync = this.bA(new mx.addon.setting.BooleanSetting((String) "Sync", true, this.yawStep::y));
        this.cO = null;
        this.aU((String) "珍珠穿墙");
        Sc = this;
    }

    private native float N();

    private native double sl(double num, double low, double high);

    private native void gx(BlockPos pos);

    private native float O();

    @EventSubscribe
    public void al(RotationRequestEvent event) {
        if (this.cO != null) {
            event.g(this.cO, this.steps.P(), this.priority.P());
        }
    }

    static {
        NativeLoader.___(399, Phase.class);
        NativeRegistration.___399_200(Phase.class);
    }

    private native boolean fP(Vec3 directionVec);

    private static native Object He(char var0);
}
