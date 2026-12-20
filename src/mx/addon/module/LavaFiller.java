/*
 * [去混淆] 原类: a.a.a.b.a.a.b.z
 * [去混淆] 新类: mx.addon.module.LavaFiller
 * [去混淆] 真实模块名: LavaFiller
 * [去混淆] 角色: Misc 分类模块类（真实模块名: LavaFiller）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.material.LavaFluid.Source;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class LavaFiller extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer O;

    int cg;

    private final mx.addon.setting.BooleanSetting packetPlace;

    public final mx.addon.setting.DoubleSetting ed = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 50, 0, 500).X((String) "ms"));

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 0.0, 8.0, 0.1));

    private final mx.addon.setting.DoubleSetting blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 1, 1, 8));

    private final mx.addon.setting.BooleanSetting usingPause;

    private final mx.addon.setting.BooleanSetting detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false));

    public static boolean $skidonion$510360178;

    static {
        NativeLoader.___(323, LavaFiller.class);
        NativeRegistration.___323_00(LavaFiller.class);
    }

    private native void gN(BlockPos pos);

    private native void ci(int slot);

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.O.h((long) this.ed.O())) {
            if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                this.cg = 0;
                if (this.cl() != -1) {
                    if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                        for (BlockPos var3 : (java.lang.Iterable<BlockPos>) (mx.addon.world.WorldUtils06.Jw(this.range.P()))) {
                            if (Bh.level.getBlockState(var3).getBlock() == Blocks.LAVA && Bh.level.getBlockState(var3).getFluidState().getType() instanceof Source) {
                                this.gN(var3);
                            }
                        }
                    }
                }
            }
        }
    }

    private native int cl();

    public LavaFiller() {
        super((String) "LavaFiller", mx.addon.module.Category.Misc);
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", true));
        this.O = new mx.addon.math.CooldownTimer();
        this.cg = 0;
        this.aU((String) "自动填岩浆");
    }

    private static native Object a(char var0);
}
