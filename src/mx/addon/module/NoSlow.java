/*
 * [去混淆] 原类: a.a.a.b.a.a.g.X
 * [去混淆] 新类: mx.addon.module.NoSlow
 * [去混淆] 真实模块名: NoSlow
 * [去混淆] 角色: Movement 分类模块类（真实模块名: NoSlow）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.KeyMapping;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoSlow extends mx.addon.module.Module {

    private final mx.addon.setting.EnumSetting mode;

    private final mx.addon.setting.BooleanSetting allowSneak;

    boolean Ol;

    private final mx.addon.setting.BooleanSetting soulSand;

    private final mx.addon.setting.BooleanSetting climb;

    int d;

    private final mx.addon.setting.EnumSetting guiMoveBypass;

    private final mx.addon.setting.BooleanSetting sneak;

    private final mx.addon.setting.BooleanSetting gui;

    final Queue Oe = new LinkedList();

    final AtomicBoolean Of = new AtomicBoolean();

    public static NoSlow Od;

    public static boolean $skidonion$1614178879;

    @Override
    public String ak() {
        return ((NoSlowMode) this.mode.al()).name();
    }

    public native boolean DF();

    @EventSubscribe
    public void DC(mx.addon.event.ItemUseEvent event) {
        if (event.t()) {
            if (event.b == InteractionHand.MAIN_HAND && mx.addon.module.AutoSpear.Bo()) {
                return;
            }
            if (this.d > 0) {
                Bh.rightClickDelay = 0;
                event.p();
            } else if (this.mode.aq(NoSlowMode.mY) && Bh.player != null && Bh.player.getItemInHand(event.b).getItem().components().has(DataComponents.FOOD)) {
                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 1, 0, ClickType.PICKUP, Bh.player);
            }
        }
    }

    private static native float DB(boolean positive, boolean negative);

    static {
        NativeLoader.___(346, NoSlow.class);
        NativeRegistration.___346_40(NoSlow.class);
    }

    public NoSlow() {
        super((String) "NoSlow", mx.addon.module.Category.Movement);
        this.mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", NoSlowMode.mV));
        this.soulSand = this.bA(new mx.addon.setting.BooleanSetting((String) "SoulSand", true));
        this.sneak = this.bA(new mx.addon.setting.BooleanSetting((String) "Sneak", false));
        this.climb = this.bA(new mx.addon.setting.BooleanSetting((String) "Climb", false));
        this.gui = this.bA(new mx.addon.setting.BooleanSetting((String) "Gui", true));
        this.allowSneak = this.bA(new mx.addon.setting.BooleanSetting((String) "AllowSneak", false, this.gui::u));
        this.guiMoveBypass = this.bB(new mx.addon.setting.EnumSetting((String) "GuiMoveBypass", mx.addon.module.GuiMoveBypass.S));
        this.Ol = false;
        this.d = 0;
        this.aU((String) "无减速");
        Od = this;
    }

    @EventSubscribe
    public void C(mx.addon.event.PacketSendEvent e) {
        if (!bG()) {
            Packet var2;
            if (this.mode.aq(NoSlowMode.mZ) && (var2 = e.o()) instanceof ServerboundUseItemPacket && ((ServerboundUseItemPacket) var2).getHand() == InteractionHand.MAIN_HAND && Bh.player.getMainHandItem().getItem().components().has(DataComponents.FOOD)) {
                Bh.getConnection().send(new ServerboundPlayerActionPacket(net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action.DROP_ITEM, BlockPos.ZERO, Direction.DOWN));
            } else if (mx.addon.nativebridge.NativeBridge01.V() && !this.Of.get()) {
                if (e.o() instanceof ServerboundContainerClickPacket var3) {
                    switch((GuiMoveBypass) this.guiMoveBypass.al()) {
                        case V:
                            if (Bh.player.onGround() && !Bh.level.getBlockCollisions(Bh.player, Bh.player.getBoundingBox().move(0.0, 0.0656, 0.0)).iterator().hasNext()) {
                                if (Bh.player.isSprinting()) {
                                    Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                }
                                Bh.getConnection().send(new Pos(Bh.player.getX(), Bh.player.getY() + 0.0656, Bh.player.getZ(), false));
                            }
                            break;
                        case T:
                            if (Bh.player.onGround() && !Bh.level.getBlockCollisions(Bh.player, Bh.player.getBoundingBox().move(0.0, 2.71875E-7, 0.0)).iterator().hasNext()) {
                                if (Bh.player.isSprinting()) {
                                    Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                                }
                                Bh.getConnection().send(new Pos(Bh.player.getX(), Bh.player.getY() + 2.71875E-7, Bh.player.getZ(), false));
                            }
                            break;
                        case W:
                            if (var3.getClickType() != ClickType.PICKUP && var3.getClickType() != ClickType.PICKUP_ALL) {
                                Bh.getConnection().send(new ServerboundContainerClosePacket(0));
                            }
                            break;
                        case S:
                            this.Oe.add(var3);
                            e.p();
                    }
                }
                if (e.o() instanceof ServerboundContainerClosePacket && this.guiMoveBypass.aq(mx.addon.module.GuiMoveBypass.W)) {
                    this.Of.set(true);
                    while (!this.Oe.isEmpty()) {
                        Bh.getConnection().send((Packet) this.Oe.poll());
                    }
                    this.Of.set(false);
                }
            }
        }
    }

    public native boolean DE();

    public native boolean DG();

    @EventSubscribe(c = 100)
    public native void ua(mx.addon.event.KeyboardInputEvent event);

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.Ol = mx.addon.nativebridge.NativeBridge02.bH();
        this.d--;
        if (this.Ol) {
            this.d = 2;
        }
        if (this.Ol && !Bh.player.isHandsBusy() && !Bh.player.isFallFlying()) {
            switch((NoSlowMode) this.mode.al()) {
                case mZ:
                    Bh.getConnection().send(new ServerboundSetCarriedItemPacket(Bh.player.getInventory().selected));
                    break;
                case mV:
                    if (Bh.player.getUsedItemHand() == InteractionHand.OFF_HAND) {
                        bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                    } else {
                        bI(id -> new ServerboundUseItemPacket(InteractionHand.OFF_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                    }
                    break;
                case mW:
                    Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 1, 0, ClickType.PICKUP, Bh.player);
                    if (Bh.player.getUsedItemHand() == InteractionHand.OFF_HAND) {
                        bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                    } else {
                        bI(id -> new ServerboundUseItemPacket(InteractionHand.OFF_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                    }
            }
        }
        if (this.gui.u() && !(Bh.screen instanceof ChatScreen)) {
            for (KeyMapping var5 : new KeyMapping[] { Bh.options.keyDown, Bh.options.keyLeft, Bh.options.keyRight }) {
                var5.setDown(InputConstants.isKeyDown(Bh.getWindow().getWindow(), InputConstants.getKey(var5.saveString()).getValue()));
            }
            Bh.options.keyJump.setDown(ElytraFly.wt() || InputConstants.isKeyDown(Bh.getWindow().getWindow(), InputConstants.getKey(Bh.options.keyJump.saveString()).getValue()));
            Bh.options.keyUp.setDown(AutoWalk.AG.ue() || InputConstants.isKeyDown(Bh.getWindow().getWindow(), InputConstants.getKey(Bh.options.keyUp.saveString()).getValue()));
            Bh.options.keySprint.setDown(Sprint.Xf.bb() && !Sprint.Xf.Kv() || InputConstants.isKeyDown(Bh.getWindow().getWindow(), InputConstants.getKey(Bh.options.keySprint.saveString()).getValue()));
            if (this.allowSneak.u()) {
                Bh.options.keyShift.setDown(InputConstants.isKeyDown(Bh.getWindow().getWindow(), InputConstants.getKey(Bh.options.keyShift.saveString()).getValue()));
            }
        }
    }

    @EventSubscribe
    public void DD(mx.addon.event.PacketSendPostEvent e) {
        if (e.o() instanceof ServerboundContainerClickPacket && Bh.player.isSprinting() && this.guiMoveBypass.aq(mx.addon.module.GuiMoveBypass.T)) {
            Bh.getConnection().send(new ServerboundPlayerCommandPacket(Bh.player, net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action.START_SPRINTING));
        }
    }

    private static native Object DJ(char var0);
}
