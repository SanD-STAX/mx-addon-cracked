/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aw
 * [去混淆] 新类: mx.addon.module.CevBreaker
 * [去混淆] 真实模块名: CevBreaker
 * [去混淆] 角色: Combat 分类模块类（真实模块名: CevBreaker）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CevBreaker extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting ground;

    private Player jc;

    private final mx.addon.setting.BooleanSetting bevel;

    private final mx.addon.setting.BooleanSetting top;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.DoubleSetting delay;

    public static CevBreaker OP;

    private final mx.addon.setting.DoubleSetting targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 5.0, 0.0, 8.0, 0.1));

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.DoubleSetting breakRange = this.bz(new mx.addon.setting.DoubleSetting((String) "BreakRange", 5.0, 0.0, 8.0, 0.1));

    public static boolean $skidonion$660160050;

    private native void ci(int slot);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
            if (!this.ground.u() || Bh.player.onGround()) {
                if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                    mx.addon.module.PacketMine.Eu.tF.v(true);
                    this.jc = mx.addon.support.CombatTargetUtils.Ec(this.targetRange.O());
                    if (this.jc != null) {
                        BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zr(this.jc);
                        if (mx.addon.module.PacketMine.xg() != null) {
                            for (Direction var6 : Direction.values()) {
                                if (var6 != Direction.DOWN && (var6 != Direction.UP ? this.bevel.u() : this.top.u())) {
                                    BlockPos var7 = var2.above(1).relative(var6);
                                    if (!(var7.above().getCenter().distanceTo(Bh.player.position()) > this.breakRange.O()) && mx.addon.module.PacketMine.xg().equals(var2.above(1).relative(var6))) {
                                        if (xq(var2.above(2).relative(var6))) {
                                            if (Bh.level.isEmptyBlock(var7)) {
                                                if (mx.addon.world.WorldUtils06.cj(var7)) {
                                                    if (!this.O.e(this.delay.O())) {
                                                        return;
                                                    }
                                                    this.Ey(var7);
                                                    this.O.a();
                                                    return;
                                                }
                                            } else if (this.py(var7) == Blocks.OBSIDIAN) {
                                                mx.addon.module.PacketMine.Eu.xm(var7);
                                                this.O.a();
                                                return;
                                            }
                                        } else if (mx.addon.world.WorldUtils06.IX(var2.above(2).relative(var6))) {
                                            if (Bh.level.isEmptyBlock(var7)) {
                                                return;
                                            }
                                            if (this.py(var7) == Blocks.OBSIDIAN) {
                                                mx.addon.module.PacketMine.Eu.xm(var7);
                                                this.O.a();
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        for (Direction var11 : Direction.values()) {
                            BlockPos var12;
                            if (var11 != Direction.DOWN && (var11 != Direction.UP ? this.bevel.u() : this.top.u()) && !((var12 = var2.above(1).relative(var11)).above().getCenter().distanceTo(Bh.player.position()) > this.breakRange.O())) {
                                if (xq(var2.above(2).relative(var11))) {
                                    if (Bh.level.isEmptyBlock(var12)) {
                                        if (mx.addon.world.WorldUtils06.cj(var12)) {
                                            if (!this.O.e(this.delay.O())) {
                                                return;
                                            }
                                            this.Ey(var12);
                                            this.O.a();
                                            break;
                                        }
                                    } else if (this.py(var12) == Blocks.OBSIDIAN) {
                                        mx.addon.module.PacketMine.Eu.xm(var12);
                                        this.O.a();
                                        break;
                                    }
                                } else if (mx.addon.world.WorldUtils06.IX(var2.above(2).relative(var11))) {
                                    if (Bh.level.isEmptyBlock(var12)) {
                                        break;
                                    }
                                    if (this.py(var12) == Blocks.OBSIDIAN) {
                                        mx.addon.module.PacketMine.Eu.xm(var12);
                                        this.O.a();
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override
    public String ak() {
        return this.jc != null ? this.jc.getName().getString() : null;
    }

    private native void Ey(BlockPos pos);

    private native int cl();

    private native Block py(BlockPos pos);

    static {
        NativeLoader.___(363, CevBreaker.class);
        NativeRegistration.___363_60(CevBreaker.class);
    }

    public static native boolean xq(BlockPos pos);

    public CevBreaker() {
        super((String) "CevBreaker", mx.addon.module.Category.Combat);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100, 0, 500).X((String) "ms"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));
        this.ground = this.bA(new mx.addon.setting.BooleanSetting((String) "Ground", true));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.top = this.bA(new mx.addon.setting.BooleanSetting((String) "Top", false));
        this.bevel = this.bA(new mx.addon.setting.BooleanSetting((String) "Bevel", true));
        this.O = new mx.addon.math.CooldownTimer();
        this.jc = null;
        this.aU((String) "自动炸头");
        OP = this;
    }

    private static native Object Ez(char var0);
}
