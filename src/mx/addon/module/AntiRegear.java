/*
 * [去混淆] 原类: a.a.a.b.a.a.h.U
 * [去混淆] 新类: mx.addon.module.AntiRegear
 * [去混淆] 真实模块名: AntiRegear
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AntiRegear）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiRegear extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting mineRange;

    private boolean eU;

    private final mx.addon.math.CooldownTimer Gw;

    private final mx.addon.setting.BooleanSetting noScreen;

    private final mx.addon.math.CooldownTimer eZ;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.DoubleSetting safeRange;

    public static AntiRegear Gs;

    public final Set Gt = Collections.synchronizedSet(new HashSet());

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", AntiRegearMode.nc)).ap((String) "模式");

    public static boolean $skidonion$2112257918;

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (mx.addon.module.PacketMine.xg() == null || !(Bh.level.getBlockState(mx.addon.module.PacketMine.xg()).getBlock() instanceof ShulkerBoxBlock)) {
            this.Gt.removeIf(pos -> !(Bh.level.getBlockState((net.minecraft.core.BlockPos) pos).getBlock() instanceof ShulkerBoxBlock));
            if (!AutoRegearLala.ez.bb()) {
                ShulkerBoxBlockEntity var2 = this.ye();
                if (var2 != null) {
                    if (!this.mode.aq(AntiRegearMode.nc) && (!this.mode.aq(AntiRegearMode.ne) || !(Bh.player.distanceToSqr(var2.getBlockPos().getCenter()) < this.mineRange.O() * this.mineRange.O()))) {
                        if (!(Bh.player.containerMenu instanceof ShulkerBoxMenu) && !this.eU) {
                            if (!this.eZ.e(this.delay.O())) {
                                return;
                            }
                            this.eZ.a();
                            BlockState var8 = Bh.level.getBlockState(var2.getBlockPos());
                            if (!(var8.getBlock() instanceof ShulkerBoxBlock)) {
                                return;
                            }
                            Direction var9 = (Direction) var8.getValue(BlockStateProperties.FACING);
                            if (mx.addon.world.WorldUtils06.py(var2.getBlockPos().relative(var9)) == Blocks.AIR && mx.addon.world.WorldUtils06.Jn(var2.getBlockPos()) != null) {
                                mx.addon.world.WorldUtils06.Jc(var2.getBlockPos(), mx.addon.world.WorldUtils06.Jn(var2.getBlockPos()), true);
                                this.eU = true;
                                this.Gw.a();
                            }
                        } else if (this.eU && Bh.player.containerMenu instanceof ShulkerBoxMenu var5) {
                            int var7 = mx.addon.nativebridge.NativeBridge05.If(9);
                            for (int var4 = 0; var4 < var7; var4++) {
                                Slot var6 = var5.getSlot(var4);
                                if (!var6.getItem().isEmpty()) {
                                    mx.addon.nativebridge.NativeBridge03.zY(var6.index);
                                }
                            }
                            Bh.player.closeContainer();
                            this.Gt.add(var2.getBlockPos());
                        } else if (this.Gw.e(this.delay.O() * 0.5)) {
                            this.eU = false;
                        }
                    } else {
                        mx.addon.module.PacketMine.Eu.xm(var2.getBlockPos());
                    }
                }
            }
        }
    }

    @EventSubscribe
    public void yd(mx.addon.event.BlockPlaceEvent event) {
        if (event.c instanceof ShulkerBoxBlock) {
            this.Gt.add(event.b);
        }
    }

    static {
        NativeLoader.___(257, AntiRegear.class);
        NativeRegistration.___257_50(AntiRegear.class);
    }

    private ShulkerBoxBlockEntity ye() {
        for (BlockEntity var2 : (java.lang.Iterable<BlockEntity>) (mx.addon.world.WorldUtils06.Ju())) {
            if (var2 instanceof ShulkerBoxBlockEntity) {
                double var3 = Mth.sqrt((float) Bh.player.distanceToSqr(var2.getBlockPos().getCenter()));
                if (!(var3 <= this.safeRange.O()) && !(var3 > this.range.O()) && (!AutoRegearLala.ez.bb() || !Objects.equals(var2.getBlockPos(), AutoRegearLala.ez.eS)) && !this.Gt.contains(var2.getBlockPos())) {
                    return (ShulkerBoxBlockEntity) var2;
                }
            }
        }
        return null;
    }

    @Override
    public void v() {
        this.eU = false;
    }

    @EventSubscribe
    private void yc(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.noScreen.u() && this.eU && event.o() instanceof ClientboundOpenScreenPacket var3 && var3.getType() == MenuType.SHULKER_BOX) {
            Bh.executeIfPossible(() -> Bh.setScreen(null));
        }
    }

    public AntiRegear() {
        super((String) "AntiRegear", mx.addon.module.Category.Combat);
        this.safeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "SafeRange", 2.0, 0.0, 8.0, 0.1));
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 0.0, 8.0, 0.1));
        this.mineRange = this.bz(new mx.addon.setting.DoubleSetting((String) "MineRange", 5.0, 0.0, 8.0, 0.1, () -> this.mode.aq(AntiRegearMode.ne))).Z((String) "挖掘距离");
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 200, 0, 1000, () -> !this.mode.aq(AntiRegearMode.nc))).Z((String) "延迟");
        this.noScreen = this.bA(new mx.addon.setting.BooleanSetting((String) "NoScreen", false, () -> !this.mode.aq(AntiRegearMode.nc))).D((String) "无界面");
        this.Gw = new mx.addon.math.CooldownTimer();
        this.eZ = new mx.addon.math.CooldownTimer();
        this.eU = false;
        this.aU((String) "反补给");
        Gs = this;
    }

    private static native Object yh(char var0);
}
