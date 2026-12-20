/*
 * [去混淆] 原类: a.a.a.b.a.a.c.w
 * [去混淆] 新类: mx.addon.module.AutoArmor
 * [去混淆] 真实模块名: AutoArmor
 * [去混淆] 角色: Player 分类模块类（真实模块名: AutoArmor）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.module.ElytraFly;
import mx.addon.MxAddon;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.game.ServerboundPickItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoArmor extends mx.addon.module.Module {

    private final mx.addon.setting.EnumSetting tights;

    private final mx.addon.setting.BooleanSetting autoElytra;

    private final mx.addon.setting.EnumSetting inventorySwap;

    private final mx.addon.setting.EnumSetting feet;

    private final mx.addon.setting.BooleanSetting noMove;

    private int SB;

    private final mx.addon.setting.EnumSetting hotbarSwap;

    private final mx.addon.setting.BooleanSetting ignoreCurse;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.EnumSetting head = this.bB(new mx.addon.setting.EnumSetting((String) "Head", AutoArmorArmorPart.iu));

    private final mx.addon.setting.EnumSetting body = this.bB(new mx.addon.setting.EnumSetting((String) "Body", AutoArmorArmorPart.iu));

    public static AutoArmor Sr;

    public static boolean $skidonion$155810301;

    static {
        NativeLoader.___(409, AutoArmor.class);
        NativeRegistration.___409_00(AutoArmor.class);
    }

    private native int Hj(ItemStack is);

    public AutoArmor() {
        super((String) "AutoArmor", mx.addon.module.Category.Player);
        this.tights = this.bB(new mx.addon.setting.EnumSetting((String) "Tights", AutoArmorArmorPart.iu));
        this.feet = this.bB(new mx.addon.setting.EnumSetting((String) "Feet", AutoArmorArmorPart.iu));
        this.ignoreCurse = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreCurse", true));
        this.noMove = this.bA(new mx.addon.setting.BooleanSetting((String) "NoMove", false));
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 3.0, 0.0, 10.0, 1.0));
        this.autoElytra = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoElytra", true));
        this.hotbarSwap = this.bB(new mx.addon.setting.EnumSetting((String) "HotbarSwap", HotbarSwap.eT));
        this.inventorySwap = this.bB(new mx.addon.setting.EnumSetting((String) "InventorySwap", InventorySwap.mK));
        this.SB = 0;
        this.aU((String) "自动穿甲");
        Sr = this;
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (mx.addon.nativebridge.NativeBridge02.zk()) {
            if (Bh.player.inventoryMenu == Bh.player.containerMenu) {
                if (!mx.addon.nativebridge.NativeBridge01.V() || !this.noMove.u()) {
                    if (this.SB > 0) {
                        this.SB--;
                    } else {
                        this.SB = this.delay.Q();
                        HashMap var2 = new HashMap(4);
                        var2.put(EquipmentSlot.FEET, new int[] { 36, this.Hj(Bh.player.getInventory().getItem(36)), -1, -1 });
                        var2.put(EquipmentSlot.LEGS, new int[] { 37, this.Hj(Bh.player.getInventory().getItem(37)), -1, -1 });
                        var2.put(EquipmentSlot.CHEST, new int[] { 38, this.Hj(Bh.player.getInventory().getItem(38)), -1, -1 });
                        var2.put(EquipmentSlot.HEAD, new int[] { 39, this.Hj(Bh.player.getInventory().getItem(39)), -1, -1 });
                        for (int var3 = 0; var3 < 36; var3++) {
                            if ((Bh.player.getInventory().getItem(var3).getItem() instanceof ArmorItem || Bh.player.getInventory().getItem(var3).getItem() == Items.ELYTRA) && (Bh.player.getInventory().getItem(var3).getItem() != Items.ELYTRA || (this.cT() || !this.autoElytra.u()) && !ElytraFly.ws())) {
                                int var4 = this.Hj(Bh.player.getInventory().getItem(var3));
                                EquipmentSlot var5 = Bh.player.getInventory().getItem(var3).getItem() instanceof ElytraItem ? EquipmentSlot.CHEST : ((ArmorItem) Bh.player.getInventory().getItem(var3).getItem()).getEquipmentSlot();
                                for (Entry var7 : (java.lang.Iterable<Entry>) (var2.entrySet())) {
                                    if (this.autoElytra.u() && this.cT() && var7.getKey() == EquipmentSlot.CHEST) {
                                        if ((Bh.player.getInventory().getItem(38).isEmpty() || !(Bh.player.getInventory().getItem(38).getItem() instanceof ElytraItem) || !ElytraItem.isFlyEnabled(Bh.player.getInventory().getItem(38))) && (((int[]) var7.getValue())[2] == -1 || Bh.player.getInventory().getItem(((int[]) var7.getValue())[2]).isEmpty() || !(Bh.player.getInventory().getItem(((int[]) var7.getValue())[2]).getItem() instanceof ElytraItem) || !ElytraItem.isFlyEnabled(Bh.player.getInventory().getItem(((int[]) var7.getValue())[2]))) && !Bh.player.getInventory().getItem(var3).isEmpty() && Bh.player.getInventory().getItem(var3).getItem() instanceof ElytraItem && ElytraItem.isFlyEnabled(Bh.player.getInventory().getItem(var3))) {
                                            ((int[]) var7.getValue())[2] = var3;
                                        }
                                    } else if (var4 > 0 && var7.getKey() == var5 && var4 > ((int[]) var7.getValue())[1] && var4 > ((int[]) var7.getValue())[3]) {
                                        ((int[]) var7.getValue())[2] = var3;
                                        ((int[]) var7.getValue())[3] = var4;
                                    }
                                }
                            }
                        }
                        for (Entry var9 : (java.lang.Iterable<Entry>) (var2.entrySet())) {
                            if (((int[]) var9.getValue())[2] != -1) {
                                if (((int[]) var9.getValue())[2] < 9) {
                                    switch((HotbarSwap) this.hotbarSwap.al()) {
                                        case eU:
                                            int var11 = 44 - ((int[]) var9.getValue())[0];
                                            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var11, ((int[]) var9.getValue())[2], ClickType.SWAP, Bh.player);
                                            mx.addon.nativebridge.NativeBridge02.zw();
                                            break;
                                        case eT:
                                            int var10 = Bh.player.getInventory().selected;
                                            mx.addon.nativebridge.NativeBridge03.zU(((int[]) var9.getValue())[2]);
                                            bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                            mx.addon.nativebridge.NativeBridge03.zU(var10);
                                    }
                                } else if (Bh.player.inventoryMenu == Bh.player.containerMenu) {
                                    int var12 = 44 - ((int[]) var9.getValue())[0];
                                    int var13 = ((int[]) var9.getValue())[2];
                                    switch((InventorySwap) this.inventorySwap.al()) {
                                        case mL:
                                            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var13, 0, ClickType.PICKUP, Bh.player);
                                            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var12, 0, ClickType.PICKUP, Bh.player);
                                            if (((int[]) var9.getValue())[1] != -1) {
                                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, var13, 0, ClickType.PICKUP, Bh.player);
                                            }
                                            break;
                                        case mK:
                                            Bh.getConnection().send(new ServerboundPickItemPacket(var13));
                                            bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                                            Bh.getConnection().send(new ServerboundPickItemPacket(var13));
                                    }
                                    mx.addon.nativebridge.NativeBridge02.zw();
                                }
                                return;
                            }
                        }
                    }
                }
            }
        }
    }

    private native boolean cT();

    private static native Object Hk(char var0);
}
