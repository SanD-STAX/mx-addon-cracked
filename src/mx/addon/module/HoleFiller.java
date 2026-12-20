/*
 * [去混淆] 原类: a.a.a.b.a.a.h.aN
 * [去混淆] 新类: mx.addon.module.HoleFiller
 * [去混淆] 真实模块名: HoleFiller
 * [去混淆] 角色: Combat 分类模块类（真实模块名: HoleFiller）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HoleFiller extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting detectMining;

    private final mx.addon.setting.DoubleSetting holeRange;

    private final mx.addon.setting.DoubleSetting placeRange;

    private final mx.addon.setting.BooleanSetting web;

    private final mx.addon.setting.DoubleSetting enemyRange;

    private final mx.addon.setting.DoubleSetting selfRange;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.DoubleSetting predict;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting breakSetting;

    public final mx.addon.setting.BooleanSetting inAirPause;

    public static HoleFiller Wc;

    private final mx.addon.setting.BooleanSetting packetPlace;

    private final mx.addon.setting.BooleanSetting usingPause;

    private final mx.addon.setting.DoubleSetting blocksPer;

    public final mx.addon.setting.DoubleSetting ed = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 50, 0, 500).X((String) "ms"));

    int cg;

    private final mx.addon.setting.BooleanSetting eatingPause;

    private final mx.addon.math.CooldownTimer O;

    public static boolean $skidonion$1723119222;

    static {
        NativeLoader.___(455, HoleFiller.class);
        NativeRegistration.___455_00(HoleFiller.class);
    }

    private native void ci(int slot);

    private native int cl();

    public HoleFiller() {
        super((String) "HoleFiller", mx.addon.module.Category.Combat);
        this.inAirPause = this.bA(new mx.addon.setting.BooleanSetting((String) "InAirPause", true));
        this.O = new mx.addon.math.CooldownTimer();
        this.blocksPer = this.bz(new mx.addon.setting.DoubleSetting((String) "BlocksPer", 1, 1, 8));
        this.placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 5.0, 0.0, 8.0).X((String) "m"));
        this.enemyRange = this.bz(new mx.addon.setting.DoubleSetting((String) "EnemyRange", 6.0, 0.0, 8.0).X((String) "m"));
        this.holeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "HoleRange", 2.0, 0.0, 8.0).X((String) "m"));
        this.selfRange = this.bz(new mx.addon.setting.DoubleSetting((String) "SelfRange", 2.0, 0.0, 8.0).X((String) "m"));
        this.predict = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict", 1, 1, 8).X((String) "tick"));
        this.detectMining = this.bA(new mx.addon.setting.BooleanSetting((String) "DetectMining", false));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true));
        this.packetPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "PacketPlace", true));
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true).B());
        this.eatingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatingPause", true, this.breakSetting::y));
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "UsingPause", true));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true));
        this.web = this.bA(new mx.addon.setting.BooleanSetting((String) "Web", true));
        this.cg = 0;
        this.aU((String) "自动填坑");
        Wc = this;
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (this.O.h((long) this.ed.O())) {
            if (!this.inventorySwap.u() || mx.addon.nativebridge.NativeBridge02.zk()) {
                this.cg = 0;
                if (this.cl() != -1) {
                    if (!mx.addon.module.Blink.FS.bb() || !mx.addon.module.Blink.FS.FV.u()) {
                        if (!this.usingPause.u() || !mx.addon.nativebridge.NativeBridge02.bH()) {
                            if (!mx.addon.module.InteractTweaks.kn.bb() || !mx.addon.module.InteractTweaks.kn.kZ()) {
                                if (!this.inAirPause.u() || Bh.player.onGround()) {
                                    ((java.util.List<net.minecraft.world.entity.player.Player>) (java.util.List) mx.addon.support.CombatTargetUtils.DT(this.enemyRange.O())).stream().flatMap(enemy -> ((java.util.List<BlockPos>) (java.util.List) mx.addon.world.WorldUtils06.Jz(this.holeRange.P(), mx.addon.math.MovementPredictor.lm(enemy, this.predict.Q()))).stream()).filter(pos -> pos.getCenter().distanceTo(Bh.player.position()) > this.selfRange.O() && (MxAddon.f.ha(pos, true, true, false) || MxAddon.f.hc(pos))).distinct().forEach(this::gN);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private native void gN(BlockPos pos);

    private static native Object JR(char var0);
}
