/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.od
 * [去混淆] 新类: mx.addon.mixin.ClientPacketListenerMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/multiplayer/ClientPacketListener
 */
package mx.addon.mixin;

import mx.addon.event.EntityVelocityEvent;
import mx.addon.event.PlayerPositionEvent;
import mx.addon.event.ChatReceiveEvent;
import mx.addon.event.ContainerContentEvent;
import mx.addon.event.WorldChangeEvent;
import mx.addon.event.ClientTickEvent;
import mx.addon.module.AntiPacket;
import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.game.ClientboundContainerClosePacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.RelativeMovement;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ClientboundStartConfigurationPacket;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.CommonListenerCookie;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ClientPacketListener.class })
public abstract class ClientPacketListenerMixin extends ClientCommonPacketListenerImpl {

    @Shadow
    private ClientLevel level;

    @Unique
    private boolean mx$worldNotNull;

    @Unique
    private boolean ignore;

    protected ClientPacketListenerMixin(Minecraft client, Connection connection, CommonListenerCookie connectionState) {
        super(client, connection, connectionState);
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleConfigurationStart(Lnet/minecraft/network/protocol/game/ClientboundStartConfigurationPacket;)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/util/thread/BlockableEventLoop;)V", shift = Shift.AFTER) })
    private void onEnterReconfiguration(ClientboundStartConfigurationPacket packet, CallbackInfo info) {
        MxAddon.e.b(WorldChangeEvent.a);
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleLogin(Lnet/minecraft/network/protocol/game/ClientboundLoginPacket;)V" }, at = { @At("HEAD") })
    private void onGameJoinHead(ClientboundLoginPacket packet, CallbackInfo info) {
        this.mx$worldNotNull = this.level != null;
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleLogin(Lnet/minecraft/network/protocol/game/ClientboundLoginPacket;)V" }, at = { @At("TAIL") })
    private void onGameJoinTail(ClientboundLoginPacket packet, CallbackInfo info) {
        if (this.mx$worldNotNull) {
            MxAddon.e.b(WorldChangeEvent.a);
        }
    }

    @Shadow
    public abstract void sendChat(String var1);

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleContainerContent(Lnet/minecraft/network/protocol/game/ClientboundContainerSetContentPacket;)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/util/thread/BlockableEventLoop;)V", shift = Shift.AFTER) }, cancellable = true)
    public void onInventoryS2CPacket(ClientboundContainerSetContentPacket packet, CallbackInfo ci) {
        ContainerContentEvent var3 = ContainerContentEvent.ao(packet);
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;sendChat(Ljava/lang/String;)V" }, at = { @At("HEAD") }, cancellable = true)
    private void onSendChatMessage(String message, CallbackInfo ci) {
        if (!this.ignore) {
            if (message.startsWith(MxAddon.a())) {
                MxAddon.k.HV(message.split(" "));
                ci.cancel();
            } else {
                ChatReceiveEvent var3 = ChatReceiveEvent.am(message);
                MxAddon.e.b(var3);
                if (var3.q()) {
                    ci.cancel();
                } else if (!var3.w.equals(var3.ah)) {
                    this.ignore = true;
                    this.sendChat(var3.w);
                    this.ignore = false;
                    ci.cancel();
                }
            }
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleContainerClose(Lnet/minecraft/network/protocol/game/ClientboundContainerClosePacket;)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/util/thread/BlockableEventLoop;)V", shift = Shift.AFTER) }, cancellable = true)
    public void onCloseScreen(ClientboundContainerClosePacket packet, CallbackInfo ci) {
        ClientTickEvent var3 = ClientTickEvent.H();
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleSetEntityMotion(Lnet/minecraft/network/protocol/game/ClientboundSetEntityMotionPacket;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;lerpMotion(DDD)V"), require = 0)
    private void velocityHook(Entity instance, double x, double y, double z) {
        EntityVelocityEvent var8 = EntityVelocityEvent.J(instance, x, y, z, false);
        MxAddon.e.b(var8);
        if (!var8.q()) {
            instance.lerpMotion(var8.K(), var8.L(), var8.M());
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleExplosion(Lnet/minecraft/network/protocol/game/ClientboundExplodePacket;)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/phys/Vec3;add(DDD)Lnet/minecraft/world/phys/Vec3;"), require = 0)
    private Vec3 velocityHook2(Vec3 instance, double x, double y, double z) {
        EntityVelocityEvent var8 = EntityVelocityEvent.J(this.minecraft.player, x, y, z, true);
        MxAddon.e.b(var8);
        return !var8.q() ? instance.add(var8.K(), var8.L(), var8.M()) : instance;
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientPacketListener;handleMovePlayer(Lnet/minecraft/network/protocol/game/ClientboundPlayerPositionPacket;)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/network/protocol/PacketUtils;ensureRunningOnSameThread(Lnet/minecraft/network/protocol/Packet;Lnet/minecraft/network/PacketListener;Lnet/minecraft/util/thread/BlockableEventLoop;)V", shift = Shift.AFTER) }, cancellable = true)
    public void onPlayerPositionLook(ClientboundPlayerPositionPacket packet, CallbackInfo ci) {
        boolean var3 = AntiPacket.ze.bb() && AntiPacket.ze.setting2CRotate.u() && MxAddon.w.UM.d(0.25);
        if (var3) {
            ci.cancel();
            PacketUtils.ensureRunningOnSameThread(packet, (ClientGamePacketListener) this, this.minecraft);
            LocalPlayer var5 = this.minecraft.player;
            Vec3 var6 = var5.getDeltaMovement();
            boolean var7 = packet.getRelativeArguments().contains(RelativeMovement.X);
            boolean var8 = packet.getRelativeArguments().contains(RelativeMovement.Y);
            boolean var9 = packet.getRelativeArguments().contains(RelativeMovement.Z);
            double var10;
            double var12;
            if (var7) {
                var10 = var6.x();
                var12 = var5.getX() + packet.getX();
                var5.xOld = var5.xOld + packet.getX();
                var5.xo = var5.xo + packet.getX();
            } else {
                var10 = 0.0;
                var5.xOld = var12 = packet.getX();
                var5.xo = var12;
            }
            double var14;
            double var16;
            if (var8) {
                var14 = var6.y();
                var16 = var5.getY() + packet.getY();
                var5.yOld = var5.yOld + packet.getY();
                var5.yo = var5.yo + packet.getY();
            } else {
                var14 = 0.0;
                var5.yOld = var16 = packet.getY();
                var5.yo = var16;
            }
            double var18;
            double var20;
            if (var9) {
                var18 = var6.z();
                var20 = var5.getZ() + packet.getZ();
                var5.zOld = var5.zOld + packet.getZ();
                var5.zo = var5.zo + packet.getZ();
            } else {
                var18 = 0.0;
                var5.zOld = var20 = packet.getZ();
                var5.zo = var20;
            }
            var5.setPos(var12, var16, var20);
            var5.setDeltaMovement(var10, var14, var18);
            if (AntiPacket.ze.applyYaw.u()) {
                float var22 = packet.getYRot();
                float var23 = packet.getXRot();
                if (packet.getRelativeArguments().contains(RelativeMovement.X_ROT)) {
                    var23 += MxAddon.m.CO();
                }
                if (packet.getRelativeArguments().contains(RelativeMovement.Y_ROT)) {
                    var22 += MxAddon.m.CM();
                }
                this.connection.send(new ServerboundAcceptTeleportationPacket(packet.getId()));
                this.connection.send(new PosRot(var5.getX(), var5.getY(), var5.getZ(), var22, var23, false));
            } else {
                this.connection.send(new ServerboundAcceptTeleportationPacket(packet.getId()));
                this.connection.send(new PosRot(var5.getX(), var5.getY(), var5.getZ(), MxAddon.m.CM(), MxAddon.m.CO(), false));
            }
            MxAddon.e.b(new PlayerPositionEvent(packet.getX(), packet.getY(), packet.getZ()));
        }
    }
}
