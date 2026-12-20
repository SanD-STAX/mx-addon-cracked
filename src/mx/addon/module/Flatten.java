/*
 * [去混淆] 原类: a.a.a.b.a.a.g.f
 * [去混淆] 新类: mx.addon.module.Flatten
 * [去混淆] 真实模块名: Flatten
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Flatten）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Flatten extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer O;

    int cg;

    private final mx.addon.setting.DoubleSetting delay;

    public static Flatten cc;

    private final mx.addon.setting.DoubleSetting blocksPer;

    private final mx.addon.setting.BooleanSetting rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));

    private final mx.addon.setting.BooleanSetting detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", true));

    private final mx.addon.setting.BooleanSetting inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));

    private final mx.addon.setting.BooleanSetting cover;

    private final mx.addon.setting.BooleanSetting usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true));

    public static boolean $skidonion$1377715323;

    static {
        NativeLoader.___(41, Flatten.class);
        NativeRegistration.___41_00(Flatten.class);
    }

    private native void ci(int slot);

    private native boolean cj(BlockPos pos);

    private native int cl();

    public Flatten() {
        super((String) "Flatten", mx.addon.module.Category.Movement);
        this.cover = this.bA(new mx.addon.setting.BooleanSetting((String) "Cover", false));
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 2, 1, 8));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100, 0, 1000));
        this.O = new mx.addon.math.CooldownTimer();
        this.cg = 0;
        this.aU((String) "填平脚下");
        cc = this;
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.cg = 0;
        if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
            if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                    if (Bh.player.onGround()) {
                        if (this.O.h(this.delay.Q())) {
                            int var2 = Bh.player.getInventory().selected;
                            int var3 = this.cl();
                            if (var3 != -1) {
                                if (mx.addon.nativebridge.NativeBridge02.zn()) {
                                    BlockPos var4 = new mx.addon.world.WorldUtils02(Bh.player.getX() + 0.5, Bh.player.getY() + 0.5, Bh.player.getZ() + 0.5).below();
                                    BlockPos var5 = new mx.addon.world.WorldUtils02(Bh.player.getX() - 0.5, Bh.player.getY() + 0.5, Bh.player.getZ() + 0.5).below();
                                    BlockPos var6 = new mx.addon.world.WorldUtils02(Bh.player.getX() + 0.5, Bh.player.getY() + 0.5, Bh.player.getZ() - 0.5).below();
                                    BlockPos var7 = new mx.addon.world.WorldUtils02(Bh.player.getX() - 0.5, Bh.player.getY() + 0.5, Bh.player.getZ() - 0.5).below();
                                    if (this.cj(var4) || this.cj(var5) || this.cj(var6) || this.cj(var7)) {
                                        mx.addon.support.CombatTargetUtils.DV(var4, this.rotate.u(), this.usingPause.u());
                                        mx.addon.support.CombatTargetUtils.DV(var5, this.rotate.u(), this.usingPause.u());
                                        mx.addon.support.CombatTargetUtils.DV(var6, this.rotate.u(), this.usingPause.u());
                                        mx.addon.support.CombatTargetUtils.DV(var7, this.rotate.u(), this.usingPause.u());
                                        this.ci(var3);
                                        this.ch(var4, this.rotate.u());
                                        this.ch(var5, this.rotate.u());
                                        this.ch(var6, this.rotate.u());
                                        this.ch(var7, this.rotate.u());
                                        if (this.inventorySwap.u()) {
                                            this.ci(var3);
                                            mx.addon.nativebridge.NativeBridge02.zw();
                                        } else {
                                            this.ci(var2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private native void ch(BlockPos pos, boolean rotate);

    private native boolean ck(BlockPos pos);

    private static native Object cm(char var0);
}
