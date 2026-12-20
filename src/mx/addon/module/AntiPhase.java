/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aS
 * [去混淆] 新类: mx.addon.module.AntiPhase
 * [去混淆] 真实模块名: AntiPhase
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AntiPhase）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.world.level.block.ScaffoldingBlock;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiPhase extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.BooleanSetting inAirSkip;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting fill;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting scaffolding;

    private final mx.addon.setting.BooleanSetting collideSkip;

    private final mx.addon.setting.DoubleSetting placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 4, 0, 8));

    private final mx.addon.setting.DoubleSetting targetRange;

    private final mx.addon.setting.BooleanSetting ladder = this.bA(new mx.addon.setting.BooleanSetting((String) "Ladder", true).B());

    private final mx.addon.setting.BooleanSetting eatingPause;

    private final mx.addon.setting.BooleanSetting itemFrame;

    private final mx.addon.setting.BooleanSetting onlyHard = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyHard", true, this.ladder::y));

    private final mx.addon.setting.BooleanSetting crawlingSkip;

    public static boolean $skidonion$487814977;

    private native Direction Kq(Vec3 vec3d);

    private native int Ko();

    public static native boolean Kr(AABB box);

    static {
        NativeLoader.___(467, AntiPhase.class);
        NativeRegistration.___467_30(AntiPhase.class);
    }

    private native ItemFrame Kk(AABB box);

    private native void ci(int slot);

    private static native AABB Kl(Direction facing, BlockPos bp);

    private native int rO();

    public AntiPhase() {
        super((String) "AntiPhase", mx.addon.module.Category.Combat);
        this.itemFrame = this.bA(new mx.addon.setting.BooleanSetting((String) "ItemFrame", true).B());
        this.fill = this.bA(new mx.addon.setting.BooleanSetting((String) "Fill", false, this.itemFrame::y));
        this.scaffolding = this.bA(new mx.addon.setting.BooleanSetting((String) "Scaffolding", true));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true));
        this.collideSkip = this.bA(new mx.addon.setting.BooleanSetting((String) "CollideSkip", true));
        this.crawlingSkip = this.bA(new mx.addon.setting.BooleanSetting((String) "CrawlingSkip", true));
        this.inAirSkip = this.bA(new mx.addon.setting.BooleanSetting((String) "InAirSkip", false));
        this.targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 5.0, 0.0, 7.0, 0.1));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100.0, 0.0, 2000.0, 1.0));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "反穿墙");
    }

    private native int Kp();

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!this.eatingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
            if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                    for (Entity var3 : (java.lang.Iterable<Entity>) (mx.addon.support.CombatTargetUtils.DT(this.targetRange.O()))) {
                        if ((!this.crawlingSkip.u() || !var3.isVisuallyCrawling()) && (!this.inAirSkip.u() || var3.onGround()) && (!this.collideSkip.u() || !mx.addon.world.WorldUtils06.JF(var3, var3.getBoundingBox())) && this.O.h(this.delay.Q())) {
                            int var4;
                            if (this.scaffolding.u() && mx.addon.world.WorldUtils06.JA(var3.blockPosition()) && (var4 = this.Kp()) != -1) {
                                BlockPos var5 = var3.blockPosition();
                                Direction var6 = null;
                                Direction var7 = mx.addon.world.WorldUtils06.Jm(var5, 6.0);
                                if (var7 != null || (var6 = this.Kj(var5.below())) != null && mx.addon.world.WorldUtils06.py(var5.below()) instanceof ScaffoldingBlock && !Bh.player.isShiftKeyDown() || Bh.player.isShiftKeyDown() && (var6 = this.Ki(var5.below())) != null && mx.addon.world.WorldUtils06.py(var5.below()) instanceof ScaffoldingBlock) {
                                    Vec3 var8 = var7 != null ? var5.relative(var7).getCenter().add(var7.getOpposite().getNormal().getX() * 0.5, var7.getOpposite().getNormal().getY() * 0.5, var7.getOpposite().getNormal().getZ() * 0.5) : var5.below().getCenter().add(var6.getNormal().getX() * 0.5, var6.getNormal().getY() * 0.5, var6.getNormal().getZ() * 0.5);
                                    double var9 = Bh.player.getEyePosition().distanceTo(var8);
                                    if (var9 <= this.placeRange.O()) {
                                        int var11 = Bh.player.getInventory().selected;
                                        this.ci(var4);
                                        if (mx.addon.world.WorldUtils06.py(var5.below()) instanceof ScaffoldingBlock && var6 != null) {
                                            mx.addon.world.WorldUtils06.Jc(var5.below(), var6, this.rotate.u());
                                        } else {
                                            mx.addon.world.WorldUtils06.FI(var5, this.rotate.u());
                                        }
                                        this.O.a();
                                        if (this.inventorySwap.u()) {
                                            this.ci(var4);
                                            mx.addon.nativebridge.NativeBridge02.zw();
                                        } else {
                                            this.ci(var11);
                                        }
                                    }
                                }
                            }
                            if (this.itemFrame.u() && Bh.level.isEmptyBlock(var3.blockPosition())) {
                                ItemFrame var22 = this.Kk(new AABB(var3.blockPosition()));
                                int var20;
                                if (var22 == null && (var20 = this.Kn()) != -1) {
                                    BlockPos var23 = var3.blockPosition().below();
                                    double var12 = Bh.player.getEyePosition().distanceTo(var23.getBottomCenter().add(0.0, 1.0, 0.0));
                                    if (var12 <= this.placeRange.O() && mx.addon.world.WorldUtils06.Jp(var23, Direction.UP) && !mx.addon.world.WorldUtils06.JA(var23) && mx.addon.world.WorldUtils06.JC(var23)) {
                                        int var14 = Bh.player.getInventory().selected;
                                        this.ci(var20);
                                        mx.addon.world.WorldUtils06.Jc(var23, Direction.UP, this.rotate.u());
                                        this.O.a();
                                        if (this.inventorySwap.u()) {
                                            this.ci(var20);
                                            mx.addon.nativebridge.NativeBridge02.zw();
                                        } else {
                                            this.ci(var14);
                                        }
                                    }
                                }
                                if (this.fill.u() && var22 != null && var22.getItem().isEmpty()) {
                                    Vec3 var25 = mx.addon.math.GeometryUtils.q(Bh.player.getEyePosition(), var22.getBoundingBox());
                                    int var24;
                                    if (Bh.player.getEyePosition().distanceTo(var25) <= mx.addon.module.AntiCheat.Vv.VC.O() && (var24 = this.rO()) != -1) {
                                        int var15 = Bh.player.getInventory().selected;
                                        this.ci(var24);
                                        if (this.rotate.u()) {
                                            MxAddon.m.Co(var25);
                                        }
                                        Bh.player.connection.send(ServerboundInteractPacket.createInteractionPacket(var22, Bh.player.isShiftKeyDown(), InteractionHand.MAIN_HAND));
                                        this.O.a();
                                        if (this.inventorySwap.u()) {
                                            this.ci(var24);
                                            mx.addon.nativebridge.NativeBridge02.zw();
                                        } else {
                                            this.ci(var15);
                                        }
                                        if (this.rotate.u()) {
                                            MxAddon.m.Ck();
                                        }
                                    }
                                }
                            }
                            Direction var16;
                            if (this.ladder.u() && (var4 = this.Ko()) != -1 && mx.addon.world.WorldUtils06.JA(var3.blockPosition()) && (var16 = this.Kq(var3.position())) != null) {
                                BlockPos var21 = var3.blockPosition().relative(var16);
                                double var17 = Bh.player.getEyePosition().distanceTo(var21.getCenter().add(var16.getOpposite().getNormal().getX() * 0.5, var16.getOpposite().getNormal().getY() * 0.5, var16.getOpposite().getNormal().getZ() * 0.5));
                                if (var17 <= this.placeRange.O()) {
                                    mx.addon.world.WorldUtils06.VY.add(var3.blockPosition());
                                    int var26 = Bh.player.getInventory().selected;
                                    this.ci(var4);
                                    mx.addon.world.WorldUtils06.Jc(var21, var16.getOpposite(), this.rotate.u());
                                    this.O.a();
                                    if (this.inventorySwap.u()) {
                                        this.ci(var4);
                                        mx.addon.nativebridge.NativeBridge02.zw();
                                    } else {
                                        this.ci(var26);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private native int Km();

    private native Direction Kj(BlockPos pos);

    private native Direction Ki(BlockPos pos);

    private native int Kn();

    private static native Object Ks(char var0);
}
