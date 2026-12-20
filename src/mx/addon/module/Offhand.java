/*
 * [去混淆] 原类: a.a.a.b.a.a.h.R
 * [去混淆] 新类: mx.addon.module.Offhand
 * [去混淆] 真实模块名: Offhand
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Offhand）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.network.protocol.game.ServerboundPickItemPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Offhand extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting always;

    private final mx.addon.setting.BooleanSetting gapSwitch;

    private final mx.addon.setting.BooleanSetting gapPickaxe;

    private final mx.addon.setting.DoubleSetting health;

    private final mx.addon.setting.EnumSetting swapMode;

    private final mx.addon.setting.EnumSetting item = this.bB(new mx.addon.setting.EnumSetting((String) "Item", OffhandItem.hJ));

    private final mx.addon.setting.BooleanSetting forceUpdate;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.BooleanSetting withOffhand;

    private final mx.addon.setting.BooleanSetting gapTotem;

    private final mx.addon.setting.BooleanSetting gapSword;

    private final mx.addon.setting.EnumSetting timing;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.BooleanSetting mainHandTotem;

    private final mx.addon.setting.BooleanSetting safe = this.bA(new mx.addon.setting.BooleanSetting((String) "Safe", true).B());

    private final mx.addon.setting.BooleanSetting lethalCrystal;

    private final mx.addon.setting.DoubleSetting slot;

    public static boolean $skidonion$1663226524;

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG()) {
            if ((!this.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (this.O.h(this.delay.Q())) {
                    if (mx.addon.nativebridge.NativeBridge02.zk()) {
                        boolean var2 = Bh.player.getOffhandItem().getItem() != Items.TOTEM_OF_UNDYING || this.withOffhand.u();
                        boolean var3 = mx.addon.nativebridge.NativeBridge02.zq(Bh.player) < this.health.O() || this.xL();
                        int var5;
                        if (this.mainHandTotem.u() && (var5 = mx.addon.nativebridge.NativeBridge03.xO(Items.TOTEM_OF_UNDYING)) != -1 && Bh.player.getInventory().getItem(this.slot.Q() - 1).getItem() != Items.TOTEM_OF_UNDYING) {
                            switch((OffhandSwapMode) this.swapMode.al()) {
                                case iA:
                                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var5, 0, ClickType.PICKUP, Bh.player);
                                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, this.slot.Q() - 1 + 36, 0, ClickType.PICKUP, Bh.player);
                                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var5, 0, ClickType.PICKUP, Bh.player);
                                    mx.addon.nativebridge.NativeBridge02.zw();
                                    break;
                                case iz:
                                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var5, this.slot.Q() - 1, ClickType.SWAP, Bh.player);
                                    mx.addon.nativebridge.NativeBridge02.zw();
                                    break;
                                case iB:
                                    int var6 = Bh.player.getInventory().selected;
                                    mx.addon.nativebridge.NativeBridge03.zU(this.slot.Q() - 1);
                                    Bh.getConnection().send(new ServerboundPickItemPacket(var5));
                                    mx.addon.nativebridge.NativeBridge03.zU(var6);
                            }
                            if (var2 && (!this.safe.u() || var3) && (this.slot.Q() - 1 != Bh.player.getInventory().selected || this.forceUpdate.u())) {
                                mx.addon.nativebridge.NativeBridge03.zU(this.slot.Q() - 1);
                            }
                            this.O.a();
                        } else {
                            if (!this.safe.u()) {
                                int var7;
                                if (this.mainHandTotem.u() && var2 && (var7 = mx.addon.nativebridge.NativeBridge03.pv(Items.TOTEM_OF_UNDYING)) != -1 && (var7 != Bh.player.getInventory().selected || this.forceUpdate.u())) {
                                    mx.addon.nativebridge.NativeBridge03.zU(var7);
                                }
                            } else if (var3) {
                                if (!this.mainHandTotem.u() || !var2) {
                                    this.xM(Items.TOTEM_OF_UNDYING);
                                    this.O.a();
                                    return;
                                }
                                int var9 = mx.addon.nativebridge.NativeBridge03.pv(Items.TOTEM_OF_UNDYING);
                                if (var9 != -1 && (var9 != Bh.player.getInventory().selected || this.forceUpdate.u())) {
                                    mx.addon.nativebridge.NativeBridge03.zU(var9);
                                }
                            }
                            if ((this.gapSword.u() && (Bh.player.getMainHandItem().getItem() instanceof SwordItem || Bh.player.getMainHandItem().getItem() == Items.MACE) && !mx.addon.world.WorldUtils04.a(Bh.player.getMainHandItem()) || this.always.u() && Bh.player.getMainHandItem().getItem() != Items.GOLDEN_APPLE && Bh.player.getMainHandItem().getItem() != Items.ENCHANTED_GOLDEN_APPLE || this.gapPickaxe.u() && Bh.player.getMainHandItem().getItem() instanceof PickaxeItem || this.gapTotem.u() && Bh.player.getMainHandItem().getItem() == Items.TOTEM_OF_UNDYING) && Bh.options.keyUse.isDown() && this.gapSwitch.u()) {
                                this.xM(Items.GOLDEN_APPLE);
                                this.O.a();
                            } else {
                                mx.addon.setting.EnumSetting var10 = this.item;
                                OffhandItem var8 = (OffhandItem) var10.al();
                                if (var8 == OffhandItem.hM) {
                                    this.xM(Items.SHIELD);
                                    this.O.a();
                                } else if (var8 == OffhandItem.hN) {
                                    this.xM(Items.CHORUS_FRUIT);
                                    this.O.a();
                                } else if (var8 == OffhandItem.hK) {
                                    this.xM(Items.END_CRYSTAL);
                                    this.O.a();
                                } else if (var8 == OffhandItem.hJ) {
                                    this.xM(Items.TOTEM_OF_UNDYING);
                                    this.O.a();
                                } else {
                                    if (var8 == OffhandItem.hL) {
                                        this.xM(Items.GOLDEN_APPLE);
                                        this.O.a();
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private native boolean xL();

    @Override
    public String ak() {
        return ((OffhandItem) this.item.al()).name();
    }

    private native int xN();

    private native void xM(Item item);

    public native int xO(Item item);

    static {
        NativeLoader.___(248, Offhand.class);
        NativeRegistration.___248_60(Offhand.class);
    }

    @EventSubscribe
    public native void xK(mx.addon.event.PlayerKillEvent event);

    public Offhand() {
        super((String) "Offhand", mx.addon.module.Category.Combat);
        this.health = this.bz(new mx.addon.setting.DoubleSetting((String) "Health", 16.0, 0.0, 36.0, 0.1, this.safe::y));
        this.lethalCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "LethalCrystal", true, this.safe::y));
        this.gapSwitch = this.bA(new mx.addon.setting.BooleanSetting((String) "GapSwitch", true).B());
        this.always = this.bA(new mx.addon.setting.BooleanSetting((String) "Always", false, this.gapSwitch::y));
        this.gapTotem = this.bA(new mx.addon.setting.BooleanSetting((String) "Gap-Totem", false, this.gapSwitch::y));
        this.gapSword = this.bA(new mx.addon.setting.BooleanSetting((String) "Gap-Sword", true, this.gapSwitch::y));
        this.gapPickaxe = this.bA(new mx.addon.setting.BooleanSetting((String) "Gap-Pickaxe", false, this.gapSwitch::y));
        this.mainHandTotem = this.bA(new mx.addon.setting.BooleanSetting((String) "MainHandTotem", false).B());
        this.slot = this.bz(new mx.addon.setting.DoubleSetting((String) "Slot", 1.0, 1.0, 9.0, 1.0, this.mainHandTotem::y));
        this.forceUpdate = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceUpdate", false, this.mainHandTotem::y));
        this.withOffhand = this.bA(new mx.addon.setting.BooleanSetting((String) "WithOffhand", false, this.mainHandTotem::y));
        this.swapMode = this.bB(new mx.addon.setting.EnumSetting((String) "SwapMode", OffhandSwapMode.iA));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 50.0, 0.0, 500.0, 1.0));
        this.timing = this.bB(new mx.addon.setting.EnumSetting((String) "Timing", mx.addon.module.enums.EventTiming.od));
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "副手物品");
    }

    private static native Object xP(char var0);
}
