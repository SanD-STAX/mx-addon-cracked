/*
 * [去混淆] 原类: a.a.a.a.b.l.b
 * [去混淆] 新类: mx.addon.support.CombatTargetUtils
 * [去混淆] 运行语义名: CombatTargetUtils（helper；依据: trace DS()/DR() hotspot; target selection/rotation/placement helpers around Player/Entity/AABB）
 * [去混淆] 角色: ColorHelper helper
 */
package mx.addon.support;

import mx.addon.world.WorldUtils06;
import mx.addon.module.AntiCheat;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.client.player.AbstractClientPlayer;

public class CombatTargetUtils implements mx.addon.render.MinecraftHolder {

    public static final mx.addon.math.CooldownTimer fc = new mx.addon.math.CooldownTimer();

    public static boolean Ot = false;

    private static final ThreadLocal Os = new ThreadLocal();

    public static Vec3 Ed(Player entity, int ticks) {
        return ticks <= 0 ? entity.position() : entity.position().add(Ee(entity, ticks, true));
    }

    public static void DQ(BlockPos pos, BlockState state) {
        Os.set(new BlockStatePos(pos, state));
    }

    public static boolean Eb(Entity entity) {
        boolean var1 = entity == null || !entity.isAlive() || entity.equals(Bh.player) || entity instanceof Player && MxAddon.p.au((Player) entity);
        return !var1;
    }

    public static boolean Ea(Entity entity, double range) {
        return !DZ(entity, range);
    }

    public static void DW(AABB box, boolean rotate, boolean eatingPause) {
        for (EndCrystal var4 : (java.lang.Iterable<EndCrystal>) (WorldUtils06.IU(box))) {
            DX(var4, rotate, eatingPause);
        }
    }

    public static List DT(double range) {
        ArrayList var2 = new ArrayList();
        for (AbstractClientPlayer var4 : (java.lang.Iterable<AbstractClientPlayer>) (MxAddon.x.tm())) {
            if (!DZ(var4, range)) {
                var2.add(var4);
            }
        }
        var2.sort(Comparator.comparingInt((Entity player) -> DU(player) ? 0 : 1));
        return var2;
    }

    public static void DR() {
        Os.remove();
    }

    public static void DY(Entity entity, boolean rotate) {
        if (entity != null) {
            Vec3 var2 = mx.addon.math.GeometryUtils.q(Bh.player.getEyePosition(), entity.getBoundingBox());
            if (Bh.player.getEyePosition().distanceTo(var2) > AntiCheat.Vv.VC.O()) {
                return;
            }
            fc.a();
            if (rotate && AntiCheat.Vv.attackRotation.u()) {
                MxAddon.m.Cl(var2);
            }
            Bh.getConnection().send(ServerboundInteractPacket.createAttackPacket(entity, Bh.player.isShiftKeyDown()));
            Bh.player.resetAttackStrengthTicker();
            mx.addon.nativebridge.NativeBridge02.zv(InteractionHand.MAIN_HAND, (mx.addon.module.enums.EventSide) AntiCheat.Vv.attackSwing.al());
            if (rotate && AntiCheat.Vv.attackRotation.u()) {
                MxAddon.m.Ck();
            }
        }
    }

    public static Player Ec(double getDistance) {
        Player var2 = null;
        Player var3 = null;
        double var4 = Double.MAX_VALUE;
        double var6 = Double.MAX_VALUE;
        for (Player var9 : (java.lang.Iterable<Player>) (DT(getDistance))) {
            double var10 = Bh.player.distanceToSqr(var9.position());
            if (DU(var9)) {
                if (var2 == null || var10 < var4) {
                    var2 = var9;
                    var4 = var10;
                }
            } else if (var3 == null || var10 < var6) {
                var3 = var9;
                var6 = var10;
            }
        }
        return var2 != null ? var2 : var3;
    }

    public static Vec3 Ee(Entity entity, float ticks, boolean collision) {
        double var3 = entity.getX() - entity.xo;
        double var5 = entity.getZ() - entity.zo;
        double var7 = 0.0;
        double var9 = 0.0;
        if (collision) {
            for (double var11 = 1.0; var11 <= ticks && !Bh.level.collidesWithSuffocatingBlock(entity, entity.getBoundingBox().move(new Vec3(var3 * var11, 0.0, var5 * var11))); var11 += 0.5) {
                var7 = var3 * var11;
                var9 = var5 * var11;
            }
        } else {
            var7 = var3 * ticks;
            var9 = var5 * ticks;
        }
        return new Vec3(var7, 0.0, var9);
    }

    public static boolean DU(Entity entity) {
        return entity instanceof Player && MxAddon.q.M((Player) entity);
    }

    public static BlockStatePos DS() {
        return (BlockStatePos) Os.get();
    }

    public static boolean DZ(Entity entity, double range) {
        return entity == null || !entity.isAlive() || entity.equals(Bh.player) || entity instanceof Player && MxAddon.p.au((Player) entity) || Bh.player.position().distanceTo(entity.position()) > range;
    }

    public static void DV(BlockPos pos, boolean rotate, boolean eatingPause) {
        DW(new AABB(pos), rotate, eatingPause);
    }

    public static void DX(Entity entity, boolean rotate, boolean usingPause) {
        if (fc.e(AntiCheat.Vv.cA.O())) {
            if (!usingPause || !mx.addon.nativebridge.NativeBridge02.bH()) {
                DY(entity, rotate);
            }
        }
    }
}
