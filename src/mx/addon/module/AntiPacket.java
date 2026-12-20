/*
 * [去混淆] 原类: a.a.a.b.a.a.d.o
 * [去混淆] 新类: mx.addon.module.AntiPacket
 * [去混淆] 真实模块名: AntiPacket
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: AntiPacket）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.EntityPositionEvent;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ContainerContentEvent;
import mx.addon.MxAddon;
import mx.addon.accessor.AbstractContainerMenuAccessor;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import java.util.List;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiPacket extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting lerp;

    public final mx.addon.setting.DoubleSetting zn;

    public final mx.addon.setting.BooleanSetting applyYaw;

    public final mx.addon.setting.BooleanSetting decode = this.bA(new mx.addon.setting.BooleanSetting((String) "Decode", true));

    ServerboundContainerClickPacket zs;

    public static AntiPacket ze;

    public final mx.addon.setting.BooleanSetting zk;

    public final mx.addon.setting.BooleanSetting zm;

    public final mx.addon.setting.BooleanSetting zo;

    public final mx.addon.setting.BooleanSetting setting2CRotate;

    public final mx.addon.setting.BooleanSetting setting2CSlot;

    private final mx.addon.math.CooldownTimer zq;

    private final mx.addon.math.CooldownTimer zp;

    public final mx.addon.setting.BooleanSetting setting2CInventory;

    private final mx.addon.math.CooldownTimer zr;

    public final mx.addon.setting.DoubleSetting bA;

    public static boolean $skidonion$591933551;

    @EventSubscribe
    public void C(PacketSendEvent event) {
        Packet var2 = event.o();
        if (var2 instanceof ServerboundContainerClickPacket && var2 != this.zs) {
            this.zq.a();
            this.zr.a();
        }
        if (var2 instanceof ServerboundSwingPacket && this.zm.u()) {
            event.p();
        }
    }

    static {
        NativeLoader.___(192, AntiPacket.class);
        NativeRegistration.___192_10(AntiPacket.class);
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (this.zp.h(1000L) && !bG()) {
            Packet var2;
            if (this.setting2CSlot.u() && (var2 = event.o()) instanceof ClientboundSetCarriedItemPacket) {
                ClientboundSetCarriedItemPacket var3 = (ClientboundSetCarriedItemPacket) var2;
                event.r(true);
                MxAddon.w.UN = -1;
                Bh.getConnection().send(new ServerboundSetCarriedItemPacket(var3.getSlot()));
                MxAddon.w.UN = -1;
                Bh.getConnection().send(new ServerboundSetCarriedItemPacket(Bh.player.getInventory().selected));
            } else if (this.setting2CInventory.u() && event.o() instanceof ClientboundContainerSetSlotPacket && mx.addon.module.Sorter.gw.bc() && !Bh.player.isCreative()) {
                event.p();
            }
        }
    }

    @EventSubscribe
    public void sZ(ContainerContentEvent event) {
        ClientboundContainerSetContentPacket var2 = event.ao;
        if (this.setting2CInventory.u() && mx.addon.module.Sorter.gw.bc() && !Bh.player.isCreative()) {
            List var3 = var2.getItems();
            boolean var4 = this.zq.h(this.zn.Q());
            for (int var5 = 0; var5 < var3.size(); var5++) {
                ItemStack var6 = (ItemStack) var3.get(var5);
                Slot var7 = Bh.player.inventoryMenu.getSlot(var5);
                ItemStack var8 = var7.getItem();
                if (var4 || var8.getItem() == var6.getItem() || var6.isEmpty() && var8.isStackable()) {
                    var7.set(var6);
                }
            }
            if (var4) {
                Bh.player.inventoryMenu.setCarried(var2.getCarriedItem());
                ((AbstractContainerMenuAccessor) Bh.player.inventoryMenu).setRevision(var2.getStateId());
                this.zq.a();
            }
            event.p();
        }
    }

    @EventSubscribe
    public void sY(mx.addon.event.PlayerTickEvent event) {
        if (event.t() && this.setting2CInventory.u() && !Bh.player.isCreative() && mx.addon.module.Sorter.gw.bc() && this.zo.u() && this.zq.h(this.zn.Q()) && this.zr.h(this.bA.Q())) {
            this.zs = new ServerboundContainerClickPacket(Bh.player.inventoryMenu.containerId, Bh.player.inventoryMenu.getStateId(), -1, 0, ClickType.PICKUP, Bh.player.inventoryMenu.getCarried().copy(), new Int2ObjectArrayMap());
            Bh.getConnection().send(this.zs);
            this.zr.a();
        }
    }

    @EventSubscribe
    public void sW(mx.addon.event.ClientTickEvent event) {
        if (this.zk.u() && mx.addon.nativebridge.NativeBridge02.zk()) {
            event.p();
        }
    }

    public AntiPacket() {
        super((String) "AntiPacket", mx.addon.module.Category.Exploit);
        this.lerp = this.bA(new mx.addon.setting.BooleanSetting((String) "Lerp", false));
        this.setting2CSlot = this.bA(new mx.addon.setting.BooleanSetting((String) "S2CSlot", true));
        this.setting2CRotate = this.bA(new mx.addon.setting.BooleanSetting((String) "S2CRotate", true).B());
        this.applyYaw = this.bA(new mx.addon.setting.BooleanSetting((String) "ApplyYaw", true, this.setting2CRotate::y));
        this.zk = this.bA(new mx.addon.setting.BooleanSetting((String) "S2CCloseScreen", true));
        this.setting2CInventory = this.bA(new mx.addon.setting.BooleanSetting((String) "S2CInventory", false).B());
        this.zm = this.bA(new mx.addon.setting.BooleanSetting((String) "C2SHandSwing", false));
        this.zn = this.bz(new mx.addon.setting.DoubleSetting((String) "Timeout", 500, 0, 1000, this.setting2CInventory::y));
        this.zo = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoSync", false, this.setting2CInventory::y).B());
        this.bA = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 2000, 0, 5000, () -> this.setting2CInventory.y() && this.zo.y()));
        this.zp = new mx.addon.math.CooldownTimer();
        this.zq = new mx.addon.math.CooldownTimer();
        this.zr = new mx.addon.math.CooldownTimer();
        this.aU((String) "反数据包");
        ze = this;
    }

    @EventSubscribe
    public void kU(mx.addon.event.ServerConnectEvent event) {
        this.zp.a();
    }

    @EventSubscribe
    public void sX(EntityPositionEvent event) {
        if (this.lerp.u()) {
            event.e().setPosRaw(event.b(), event.c(), event.d());
            event.e().setXRot(event.g());
            event.e().setYRot(event.f());
        }
    }

    @Override
    public void bs() {
        this.zp.a();
    }

    private static native Object ta(char var0);
}
