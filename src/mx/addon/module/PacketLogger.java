/*
 * [去混淆] 原类: a.a.a.b.a.a.b.d
 * [去混淆] 新类: mx.addon.module.PacketLogger
 * [去混淆] 真实模块名: PacketLogger
 * [去混淆] 角色: Misc 分类模块类（真实模块名: PacketLogger）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.module.Criticals;
import mx.addon.accessor.ServerboundContainerClosePacketAccessor;
import mx.addon.accessor.ServerboundSwingPacketAccessor;
import mx.addon.accessor.ServerboundPongPacketAccessor;
import mx.addon.accessor.ServerboundUseItemOnPacketAccessor;
import mx.addon.accessor.ServerboundUseItemPacketAccessor;
import mx.addon.accessor.ServerboundPlayerActionPacketAccessor;
import mx.addon.accessor.ServerboundSetCarriedItemPacketAccessor;
import java.io.File;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.game.ServerboundMoveVehiclePacket;
import net.minecraft.network.protocol.game.ServerboundPickItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.network.protocol.common.ServerboundPongPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PacketLogger extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting setting2CVelocity;

    private final mx.addon.setting.BooleanSetting pong;

    private final mx.addon.setting.BooleanSetting clientStatus;

    private final mx.addon.setting.BooleanSetting playerAction;

    private final mx.addon.setting.BooleanSetting clickSlot;

    private final mx.addon.setting.BooleanSetting updateSlot;

    private final mx.addon.setting.BooleanSetting pickInventory;

    private final mx.addon.setting.BooleanSetting teleportConfirm;

    private final mx.addon.setting.BooleanSetting interactEntity;

    private final mx.addon.setting.BooleanSetting movePosition;

    private final mx.addon.setting.BooleanSetting handSwing;

    private final mx.addon.setting.BooleanSetting moveGround;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", PacketLoggerMode.mm)).ap((String) "模式");

    private final mx.addon.setting.BooleanSetting interactItem;

    private final mx.addon.setting.BooleanSetting clientCommand;

    private File E;

    private final mx.addon.setting.BooleanSetting interactBlock;

    private final mx.addon.setting.BooleanSetting moveFull;

    private final mx.addon.setting.BooleanSetting moveLook;

    private final mx.addon.setting.BooleanSetting closeScreen;

    private final mx.addon.setting.BooleanSetting vehicleMove;

    private final mx.addon.setting.BooleanSetting timestamp = this.bA(new mx.addon.setting.BooleanSetting((String) "Timestamp", false)).D((String) "时间戳");

    public static PacketLogger i;

    public static boolean $skidonion$1657854534;

    static {
        NativeLoader.___(11, PacketLogger.class);
        NativeRegistration.___11_00(PacketLogger.class);
    }

    private native void A(String msg, Object... args);

    @EventSubscribe(c = 999999)
    public native void B(mx.addon.event.EntityVelocityEvent event);

    public PacketLogger() {
        super((String) "PacketLogger", mx.addon.module.Category.Misc);
        this.moveFull = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveFull", true));
        this.movePosition = this.bA(new mx.addon.setting.BooleanSetting((String) "MovePosition", true));
        this.moveLook = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveLook", true));
        this.moveGround = this.bA(new mx.addon.setting.BooleanSetting((String) "MoveGround", true));
        this.vehicleMove = this.bA(new mx.addon.setting.BooleanSetting((String) "VehicleMove", true));
        this.playerAction = this.bA(new mx.addon.setting.BooleanSetting((String) "PlayerAction", true));
        this.updateSlot = this.bA(new mx.addon.setting.BooleanSetting((String) "UpdateSlot", true));
        this.handSwing = this.bA(new mx.addon.setting.BooleanSetting((String) "HandSwing", true));
        this.pong = this.bA(new mx.addon.setting.BooleanSetting((String) "Pong", true));
        this.interactEntity = this.bA(new mx.addon.setting.BooleanSetting((String) "InteractEntity", true));
        this.interactBlock = this.bA(new mx.addon.setting.BooleanSetting((String) "InteractBlock", true));
        this.interactItem = this.bA(new mx.addon.setting.BooleanSetting((String) "InteractItem", true));
        this.closeScreen = this.bA(new mx.addon.setting.BooleanSetting((String) "CloseScreen", true));
        this.clientCommand = this.bA(new mx.addon.setting.BooleanSetting((String) "ClientCommand", true));
        this.clientStatus = this.bA(new mx.addon.setting.BooleanSetting((String) "ClientStatus", true));
        this.clickSlot = this.bA(new mx.addon.setting.BooleanSetting((String) "ClickSlot", true));
        this.pickInventory = this.bA(new mx.addon.setting.BooleanSetting((String) "PickInventory", true));
        this.teleportConfirm = this.bA(new mx.addon.setting.BooleanSetting((String) "TeleportConfirm", true));
        this.setting2CVelocity = this.bA(new mx.addon.setting.BooleanSetting((String) "S2cVelocity", true));
        this.aU((String) "数据包记录");
        i = this;
    }

    @Override
    public void v() {
        if (this.mode.aq(PacketLoggerMode.ml)) {
            Instant var1 = Instant.now();
            DateTimeFormatter var2 = DateTimeFormatter.ofPattern((String) "yyyy-MM-dd-HH-mm-ss");
            String var3 = var2.format(var1.atZone(ZoneId.systemDefault()));
            this.E = new File(mx.addon.config.MxPaths.c((String) "packet-logs"), var3 + ".log");
        }
    }

    @Override
    public void z() {
        if (this.E != null) {
            this.E = null;
        }
    }

    @EventSubscribe(c = -999999)
    public void C(mx.addon.event.PacketSendEvent event) {
        Packet var2 = event.o();
        if (var2 instanceof PosRot var3 && this.moveFull.u()) {
            StringBuilder var4 = new StringBuilder();
            var4.append((String) "PlayerMove Full - ");
            if (var3.hasPosition()) {
                var4.append((String) "x: ").append(var3.getX(0.0)).append((String) ", y: ").append(var3.getY(0.0)).append((String) ", z: ").append(var3.getZ(0.0)).append((String) " ");
            }
            if (var3.hasRotation()) {
                var4.append((String) "yaw: ").append(var3.getYRot(0.0F)).append((String) ", pitch: ").append(var3.getXRot(0.0F)).append((String) " ");
            }
            var4.append((String) " onground: ").append(var3.isOnGround());
            this.A(var4.toString());
        }
        if (var2 instanceof Pos var6 && this.movePosition.u()) {
            StringBuilder var23 = new StringBuilder();
            var23.append((String) "PlayerMove PosGround - ");
            if (var6.hasPosition()) {
                var23.append((String) "x: ").append(var6.getX(0.0)).append((String) ", y: ").append(var6.getY(0.0)).append((String) ", z: ").append(var6.getZ(0.0)).append((String) " ");
            }
            var23.append((String) " onground: ").append(var6.isOnGround());
            this.A(var23.toString());
        }
        if (var2 instanceof Rot var7 && this.moveLook.u()) {
            StringBuilder var24 = new StringBuilder();
            var24.append((String) "PlayerMove LookGround - ");
            if (var7.hasRotation()) {
                var24.append((String) "yaw: ").append(var7.getYRot(0.0F)).append((String) ", pitch: ").append(var7.getXRot(0.0F)).append((String) " ");
            }
            var24.append((String) " onground: ").append(var7.isOnGround());
            this.A(var24.toString());
        }
        if (var2 instanceof StatusOnly var8 && this.moveGround.u()) {
            this.A("PlayerMove Ground - onground: " + var8.isOnGround());
        }
        if (var2 instanceof ServerboundMoveVehiclePacket var9 && this.vehicleMove.u()) {
            this.A((String) "VehicleMove - x: %s, y: %s, z: %s, yaw: %s, pitch: %s", var9.getX(), var9.getY(), var9.getZ(), var9.getYRot(), var9.getXRot());
        }
        if (var2 instanceof ServerboundPlayerActionPacket var10) {
            ServerboundPlayerActionPacketAccessor var25 = (ServerboundPlayerActionPacketAccessor) var10;
            if (this.playerAction.u() && var25.getDirection() != null) {
                this.A((String) "PlayerAction - action: %s, direction: %s, pos: %s", var25.getAction().name(), var25.getDirection().name(), var25.getPos().toShortString());
            }
        }
        if (var2 instanceof ServerboundSetCarriedItemPacket var11 && this.updateSlot.u()) {
            this.A((String) "UpdateSlot - slot: %d", ((ServerboundSetCarriedItemPacketAccessor) var11).getSelectedSlot());
        }
        if (var2 instanceof ServerboundSwingPacket var12 && this.handSwing.u()) {
            this.A((String) "HandSwing - hand: %s", ((ServerboundSwingPacketAccessor) var12).getHand().name());
        }
        if (var2 instanceof ServerboundPongPacket var13 && this.pong.u()) {
            this.A((String) "Pong - %d", ((ServerboundPongPacketAccessor) var13).getParameter());
        }
        if (var2 instanceof ServerboundInteractPacket var14 && Criticals.ox(var14) != null && this.interactEntity.u()) {
            this.A((String) "InteractEntity - Entity: %s, id: %s", Criticals.ox(var14).getName().getString(), Criticals.ox(var14).getId());
        }
        if (var2 instanceof ServerboundUseItemOnPacket var15) {
            ServerboundUseItemOnPacketAccessor var26 = (ServerboundUseItemOnPacketAccessor) var15;
            if (this.interactBlock.u()) {
                BlockHitResult var5 = var26.getBlockHitResult();
                this.A((String) "InteractBlock - pos: %s, dir: %s, hand: %s", var5.getBlockPos().toShortString(), var5.getDirection().name(), var26.getHand().name());
            }
        }
        if (var2 instanceof ServerboundUseItemPacket var16 && this.interactItem.u()) {
            this.A((String) "InteractItem - hand: %s", ((ServerboundUseItemPacketAccessor) var16).getHand().name());
        }
        if (var2 instanceof ServerboundContainerClosePacket var17 && this.closeScreen.u()) {
            this.A((String) "CloseScreen - id: %s", ((ServerboundContainerClosePacketAccessor) var17).getSyncId());
        }
        if (var2 instanceof ServerboundPlayerCommandPacket var18 && this.clientCommand.u()) {
            this.A((String) "ClientCommand - mode: %s", var18.getAction().name());
        }
        if (var2 instanceof ServerboundClientCommandPacket var19 && this.clientStatus.u()) {
            this.A((String) "ClientStatus - mode: %s", var19.getAction().name());
        }
        if (var2 instanceof ServerboundContainerClickPacket var20 && this.clickSlot.u()) {
            this.A((String) "ClickSlot - type: %s, slot: %s, button: %s, id: %s", var20.getClickType().name(), var20.getSlotNum(), var20.getButtonNum(), var20.getContainerId());
        }
        if (var2 instanceof ServerboundPickItemPacket var21 && this.pickInventory.u()) {
            this.A((String) "PickInventory - slot: %s", var21.getSlot());
        }
        if (var2 instanceof ServerboundAcceptTeleportationPacket var22 && this.teleportConfirm.u()) {
            this.A((String) "TeleportConfirm - id: %s", var22.getId());
        }
    }

    private static native Object D(char var0);
}
