/*
 * [去混淆] 原类: a.a.a.b.a.a.b.R
 * [去混淆] 新类: mx.addon.module.AutoReconnect
 * [去混淆] 真实模块名: AutoReconnect
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoReconnect）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.MxAddon;
import it.unimi.dsi.fastutil.Pair;
import java.util.HashMap;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.protocol.game.ClientboundSystemChatPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoReconnect extends mx.addon.module.Module {

    public static HashMap Vt;

    public Pair Vq;

    public final mx.addon.setting.BooleanSetting rejoin = this.bA(new mx.addon.setting.BooleanSetting((String) "Rejoin", true));

    private final mx.addon.math.CooldownTimer Vp;

    private final mx.addon.math.CooldownTimer Vo;

    final mx.addon.setting.StringSetting password;

    public final mx.addon.setting.DoubleSetting afterLoginTime;

    public final mx.addon.setting.DoubleSetting bA = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 5.0, 0.0, 20.0, 0.1).X((String) "s"));

    public static boolean Vm;

    final String[] Vs;

    private final mx.addon.math.CooldownTimer O;

    private boolean Vr;

    public final mx.addon.setting.BooleanSetting autoQueue;

    public final mx.addon.setting.BooleanSetting autoAuth = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoAuth", true));

    private boolean Vn;

    public final mx.addon.setting.DoubleSetting joinQueueDelay;

    public final mx.addon.setting.BooleanSetting autoAnswer;

    public static AutoReconnect Ve;

    public static boolean $skidonion$118359334;

    public native boolean IJ();

    @Override
    public void bs() {
        if (this.autoAuth.u()) {
            this.Vr = true;
            this.O.a();
        }
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent e) {
        if (!bG()) {
            Packet var2 = e.o();
            String var3 = null;
            if (var2 instanceof ClientboundSystemChatPacket var4) {
                var3 = var4.content().getString();
                if (var3.toLowerCase().contains((String) "position in queue")) {
                    this.Vn = true;
                }
            }
            if (this.autoAnswer.u()) {
                if (Vm) {
                    if (var3 != null) {
                        for (String var5 : (java.lang.Iterable<String>) (Vt.keySet())) {
                            if (var3.contains(var5)) {
                                for (String var9 : this.Vs) {
                                    if (var3.contains(var9 + "." + (String) Vt.get(var5))) {
                                        Bh.getConnection().sendChat(var9.toLowerCase());
                                        return;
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
    public void z() {
        Vm = false;
        this.Vn = false;
    }

    @Override
    public void bt() {
        Vm = false;
        this.Vn = false;
    }

    static {
        NativeLoader.___(451, AutoReconnect.class);
        NativeRegistration.___451_60(AutoReconnect.class);
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.Vr && this.O.d(this.afterLoginTime.O())) {
            Bh.getConnection().sendCommand("login " + this.password.ab());
            this.Vr = false;
        }
        if (this.autoQueue.u() && !this.Vn && mx.addon.nativebridge.NativeBridge03.pv(Items.COMPASS) != -1 && this.Vo.d(this.joinQueueDelay.O())) {
            mx.addon.nativebridge.NativeBridge03.zU(mx.addon.nativebridge.NativeBridge03.pv(Items.COMPASS));
            bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
            this.Vo.a();
        }
        if (bG()) {
            Vm = false;
            this.Vn = false;
        } else {
            if (this.autoQueue.u() && !this.Vn && Bh.screen instanceof ContainerScreen && this.Vp.d(this.joinQueueDelay.O())) {
                ChestMenu var2 = (ChestMenu) ((ContainerScreen) Bh.screen).getMenu();
                if (var2 != null && Bh.player.containerMenu.getCarried().isEmpty()) {
                    int var3 = var2.getContainer().getContainerSize();
                    int var4 = var3 == 9 ? 4 : (var3 == 5 ? 2 : -1);
                    if (var4 != -1) {
                        ItemStack var5 = var2.getContainer().getItem(var4);
                        if (var5 != null && var5.getItem() == Items.COMPASS) {
                            Bh.gameMode.handleInventoryMouseClick(var2.containerId, var4, 0, ClickType.PICKUP, Bh.player);
                            this.Vp.a();
                        }
                    }
                }
            }
            Vm = mx.addon.nativebridge.NativeBridge03.pv(Items.COMPASS) != -1;
        }
    }

    public AutoReconnect() {
        super((String) "AutoReconnect", mx.addon.module.Category.Misc);
        this.afterLoginTime = this.bz(new mx.addon.setting.DoubleSetting((String) "AfterLoginTime", 3.0, 0.0, 10.0, 0.1).X((String) "s"));
        this.autoQueue = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoQueue", true));
        this.joinQueueDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "JoinQueueDelay", 3.0, 0.0, 10.0, 0.1).X((String) "s"));
        this.password = this.bx(new mx.addon.setting.StringSetting((String) "password", (String) "123456"));
        this.autoAnswer = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoAnswer", true));
        this.Vo = new mx.addon.math.CooldownTimer();
        this.Vp = new mx.addon.math.CooldownTimer();
        this.O = new mx.addon.math.CooldownTimer();
        this.Vr = false;
        this.Vs = new String[] { (String) "A", (String) "B", (String) "C" };
        this.aU((String) "自动重连");
        Ve = this;
        MxAddon.e.d(new ServerConnectListener(this));
    }

    private static native Object IK(char var0);
}
