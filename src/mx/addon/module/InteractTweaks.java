/*
 * [去混淆] 原类: a.a.a.b.a.a.c.g
 * [去混淆] 新类: mx.addon.module.InteractTweaks
 * [去混淆] 真实模块名: InteractTweaks
 * [去混淆] 角色: Player 分类模块类（真实模块名: InteractTweaks）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.client.gui.screens.DeathScreen;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class InteractTweaks extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting kp;

    private final mx.addon.setting.BooleanSetting emptyHand;

    private final mx.addon.setting.BooleanSetting web;

    private final mx.addon.setting.BooleanSetting totem;

    public final mx.addon.setting.BooleanSetting ignoreBedrock;

    private final mx.addon.setting.BooleanSetting redstone;

    private final mx.addon.setting.BooleanSetting stickyPiston;

    public final mx.addon.setting.BooleanSetting ko = this.bA(new mx.addon.setting.BooleanSetting((String) "NoEntityTrace", true).B());

    public final mx.addon.setting.BooleanSetting respawn;

    private final mx.addon.setting.BooleanSetting crystal;

    int kN;

    public boolean kL;

    private final mx.addon.setting.BooleanSetting mace;

    private final mx.addon.setting.DoubleSetting useDelay;

    private final mx.addon.setting.BooleanSetting noInteract;

    boolean kM;

    public final mx.addon.setting.DoubleSetting kJ;

    public static InteractTweaks kn;

    private final mx.addon.setting.BooleanSetting sword;

    private final mx.addon.setting.BooleanSetting reach;

    private final mx.addon.setting.BooleanSetting noMineAbort;

    private final mx.addon.setting.BooleanSetting piston;

    private final mx.addon.setting.BooleanSetting noMineDelay;

    private final mx.addon.setting.BooleanSetting noMineReset;

    private final mx.addon.setting.BooleanSetting switchEat;

    public final mx.addon.setting.BooleanSetting kq;

    public final mx.addon.setting.DoubleSetting kK;

    private final mx.addon.setting.BooleanSetting pickaxe;

    public static boolean $skidonion$390626166;

    public native boolean ld();

    private native boolean kY();

    public InteractTweaks() {
        super((String) "InteractTweaks", mx.addon.module.Category.Player);
        this.kp = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyPickaxe", true, this.ko::y));
        this.kq = this.bA(new mx.addon.setting.BooleanSetting((String) "MultiTask", true));
        this.respawn = this.bA(new mx.addon.setting.BooleanSetting((String) "Respawn", true));
        this.ignoreBedrock = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreBedrock", false));
        this.noMineAbort = this.bA(new mx.addon.setting.BooleanSetting((String) "NoMineAbort", false));
        this.noMineReset = this.bA(new mx.addon.setting.BooleanSetting((String) "NoMineReset", false));
        this.noMineDelay = this.bA(new mx.addon.setting.BooleanSetting((String) "NoMineDelay", false));
        this.noInteract = this.bA(new mx.addon.setting.BooleanSetting((String) "NoInteract", false));
        this.switchEat = this.bA(new mx.addon.setting.BooleanSetting((String) "SwitchEat", false).B());
        this.sword = this.bA(new mx.addon.setting.BooleanSetting((String) "Sword", true, this.switchEat::y));
        this.pickaxe = this.bA(new mx.addon.setting.BooleanSetting((String) "Pickaxe", true, this.switchEat::y));
        this.mace = this.bA(new mx.addon.setting.BooleanSetting((String) "Mace", true, this.switchEat::y)).D((String) "重锤");
        this.crystal = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystal", true, this.switchEat::y));
        this.totem = this.bA(new mx.addon.setting.BooleanSetting((String) "Totem", true, this.switchEat::y)).D((String) "图腾");
        this.web = this.bA(new mx.addon.setting.BooleanSetting((String) "Web", true, this.switchEat::y)).D((String) "蜘蛛网");
        this.emptyHand = this.bA(new mx.addon.setting.BooleanSetting((String) "EmptyHand", true, this.switchEat::y)).D((String) "空手");
        this.piston = this.bA(new mx.addon.setting.BooleanSetting((String) "Piston", true, this.switchEat::y)).D((String) "活塞");
        this.stickyPiston = this.bA(new mx.addon.setting.BooleanSetting((String) "StickyPiston", true, this.switchEat::y)).D((String) "粘性活塞");
        this.redstone = this.bA(new mx.addon.setting.BooleanSetting((String) "Redstone", true, this.switchEat::y)).D((String) "红石");
        this.reach = this.bA(new mx.addon.setting.BooleanSetting((String) "Reach", false));
        this.kJ = this.bz(new mx.addon.setting.DoubleSetting((String) "BlockRange", 5.0, 0.0, 15.0, 0.1, this.reach::u));
        this.kK = this.bz(new mx.addon.setting.DoubleSetting((String) "EntityRange", 5.0, 0.0, 15.0, 0.1, this.reach::u));
        this.useDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "UseDelay", 4.0, 0.0, 4.0, 1.0));
        this.kM = false;
        this.kN = 0;
        this.aU((String) "交互调整");
        kn = this;
    }

    @Override
    public void z() {
        this.kL = false;
    }

    static {
        NativeLoader.___(94, InteractTweaks.class);
        NativeRegistration.___94_40(InteractTweaks.class);
    }

    @EventSubscribe
    public void la(PacketSendEvent event) {
        Packet var2;
        if (!bG() && this.noInteract.u() && (var2 = event.o()) instanceof ServerboundUseItemOnPacket) {
            ServerboundUseItemOnPacket var3 = (ServerboundUseItemOnPacket) var2;
            Block var4 = Bh.level.getBlockState(var3.getHitResult().getBlockPos()).getBlock();
            if (!Bh.player.isShiftKeyDown() && (var4 instanceof ChestBlock || var4 instanceof EnderChestBlock || var4 instanceof AnvilBlock)) {
                event.p();
            }
        }
    }

    public native boolean lf();

    public native boolean lg();

    public native boolean kZ();

    public native boolean le();

    public native boolean lb();

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.respawn.u() && Bh.screen instanceof DeathScreen) {
            Bh.player.respawn();
            Bh.setScreen(null);
        }
        if (Bh.rightClickDelay <= 4 - this.useDelay.Q()) {
            Bh.rightClickDelay = 0;
        }
        if (this.switchEat.u()) {
            if (this.kM && !Bh.options.keyUse.isDown()) {
                mx.addon.nativebridge.NativeBridge03.zU(this.kN);
                this.kM = false;
                return;
            }
            if (!Bh.options.keyUse.isDown()) {
                return;
            }
            if (!this.kY()) {
                return;
            }
            int var2 = mx.addon.nativebridge.NativeBridge03.pv(Items.ENCHANTED_GOLDEN_APPLE);
            if (var2 == -1) {
                var2 = mx.addon.nativebridge.NativeBridge03.pv(Items.GOLDEN_APPLE);
            }
            if (var2 == -1) {
                return;
            }
            this.kN = Bh.player.getInventory().selected;
            mx.addon.nativebridge.NativeBridge03.zU(var2);
            this.kM = true;
        }
    }

    public native boolean lc();

    public native boolean lh();

    private static native Object li(char var0);
}
