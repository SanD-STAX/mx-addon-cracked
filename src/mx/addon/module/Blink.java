/*
 * [去混淆] 原类: a.a.a.b.a.a.d.r
 * [去混淆] 新类: mx.addon.module.Blink
 * [去混淆] 真实模块名: Blink
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: Blink）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import com.mojang.authlib.GameProfile;
import mx.addon.accessor.ClientboundExplodePacketAccessor;
import java.awt.Color;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundAcceptTeleportationPacket;
import net.minecraft.network.protocol.game.ServerboundChatPacket;
import net.minecraft.network.protocol.game.ServerboundClientCommandPacket;
import net.minecraft.network.protocol.game.ServerboundCommandSuggestionPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSeenAdvancementsPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.network.protocol.game.ServerboundChatCommandPacket;
import net.minecraft.world.entity.Entity.RemovalReason;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Blink extends mx.addon.module.Module {

    private boolean Gc;

    private final mx.addon.setting.ColorSetting color;

    private Vec3 Gd;

    private final mx.addon.setting.BooleanSetting limitPackets;

    public final mx.addon.setting.BooleanSetting lagbackCheck;

    private float Ge;

    private final mx.addon.setting.DoubleSetting yOffset;

    public final mx.addon.setting.BooleanSetting io;

    private final mx.addon.setting.BooleanSetting onlyMove;

    private float Gf;

    public static Blink FS;

    private final mx.addon.setting.BooleanSetting pulse;

    private final mx.addon.setting.BooleanSetting velocity;

    final CopyOnWriteArrayList FU = new CopyOnWriteArrayList();

    public final mx.addon.setting.BooleanSetting indicator;

    private final mx.addon.setting.DoubleSetting factor;

    final mx.addon.setting.KeybindSetting cancel;

    public static RemotePlayer FT;

    private final mx.addon.setting.DoubleSetting maxPackets;

    public final mx.addon.setting.BooleanSetting FV;

    public static boolean $skidonion$111545943;

    @Override
    public void v() {
        this.FU.clear();
        if (bG()) {
            this.bl();
        } else {
            this.Gd = Bh.player.position();
            this.Ge = Bh.player.getYRot();
            this.Gf = Bh.player.getXRot();
            if (this.io.u()) {
                FT = new RemotePlayer(Bh.level, new GameProfile(UUID.fromString((String) "11451466-6666-6666-6666-666666666601"), Bh.player.getName().getString()));
                FT.copyPosition(Bh.player);
                FT.yBodyRot = Bh.player.yBodyRot;
                FT.yHeadRot = Bh.player.yHeadRot;
                FT.getInventory().replaceWith(Bh.player.getInventory());
                Bh.level.addEntity(FT);
            }
        }
    }

    private native void xQ();

    @Override
    public String ak() {
        return String.valueOf(this.FU.size());
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (Bh.player.isDeadOrDying()) {
            this.FU.clear();
            this.bl();
        } else if (this.cancel.p()) {
            this.xQ();
        } else if (this.limitPackets.u() && this.FU.size() > this.maxPackets.O()) {
            this.xQ();
        } else {
            if (this.pulse.u() && this.FU.size() > this.factor.O() * 10.0) {
                this.Gc = true;
                for (Packet var3 : (java.lang.Iterable<Packet>) (this.FU)) {
                    Bh.getConnection().send(var3);
                }
                this.FU.clear();
                if (FT != null) {
                    FT.copyPosition(Bh.player);
                    FT.setYHeadRot(Bh.player.yHeadRot);
                    FT.setYBodyRot(Bh.player.yBodyRot);
                }
                this.Gc = false;
            }
        }
    }

    @EventSubscribe
    public void gW(PacketSendEvent event) {
        if (!this.Gc) {
            Packet var2 = event.o();
            if (!(var2 instanceof ServerboundChatPacket)) {
                if (!(var2 instanceof ServerboundCommandSuggestionPacket)) {
                    if (!(var2 instanceof ServerboundChatCommandPacket)) {
                        if (!(var2 instanceof ServerboundAcceptTeleportationPacket)) {
                            if (!(var2 instanceof ServerboundKeepAlivePacket)) {
                                if (!(var2 instanceof ServerboundSeenAdvancementsPacket)) {
                                    if (!(var2 instanceof ServerboundClientCommandPacket)) {
                                        if (!(var2 instanceof ServerboundContainerClickPacket)) {
                                            if (!this.onlyMove.u() && (event.o() instanceof ServerboundPlayerActionPacket || event.o() instanceof ServerboundPlayerCommandPacket || event.o() instanceof ServerboundSwingPacket || event.o() instanceof ServerboundInteractPacket || event.o() instanceof ServerboundUseItemOnPacket || event.o() instanceof ServerboundUseItemPacket) || event.o() instanceof ServerboundMovePlayerPacket) {
                                                event.p();
                                                this.FU.add(event.o());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(250, Blink.class);
        NativeRegistration.___250_50(Blink.class);
    }

    @Override
    public void z() {
        if (bG()) {
            this.FU.clear();
            this.bl();
        } else {
            if (FT != null) {
                FT.kill();
                FT.setRemoved(RemovalReason.KILLED);
                FT.onClientRemoval();
                FT = null;
            }
            for (Packet var2 : (java.lang.Iterable<Packet>) (this.FU)) {
                Bh.getConnection().send(var2);
            }
        }
    }

    @Override
    public void bs() {
        if (this.bb()) {
            this.FU.clear();
            this.bl();
        }
    }

    @EventSubscribe
    public void fF(mx.addon.event.PacketReceiveEvent event) {
        if (this.lagbackCheck.u() && event.o() instanceof ClientboundPlayerPositionPacket) {
            this.xQ();
        }
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (this.indicator.u()) {
            String var3 = "Blinking.. (" + this.FU.size() + ")";
            Font var4 = Bh.font;
            int var5 = Bh.getWindow().getGuiScaledWidth() / 2 - Bh.font.width(var3) / 2;
            int var6 = Bh.getWindow().getGuiScaledHeight() / 2;
            Objects.requireNonNull(Bh.font);
            drawContext.drawString(var4, var3, var5, var6 + 9 - this.yOffset.Q(), this.color.a().getRGB(), true);
        }
    }

    @EventSubscribe
    public void kM(mx.addon.event.PacketReceiveEvent event) {
        if (!bG() && this.velocity.u()) {
            if (event.o() instanceof ClientboundExplodePacket var3) {
                ClientboundExplodePacketAccessor var4 = (ClientboundExplodePacketAccessor) var3;
                var4.setVelocityX(0.0F);
                var4.setVelocityY(0.0F);
                var4.setVelocityZ(0.0F);
            } else {
                Packet var5 = event.o();
                if (var5 instanceof ClientboundSetEntityMotionPacket && ((ClientboundSetEntityMotionPacket) var5).getId() == Bh.player.getId()) {
                    event.p();
                }
            }
        }
    }

    public Blink() {
        super((String) "Blink", mx.addon.module.Category.Exploit);
        this.io = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true));
        this.FV = this.bA(new mx.addon.setting.BooleanSetting((String) "PauseModule", true));
        this.lagbackCheck = this.bA(new mx.addon.setting.BooleanSetting((String) "LagbackCheck", true));
        this.onlyMove = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyMove", true));
        this.velocity = this.bA(new mx.addon.setting.BooleanSetting((String) "Velocity", false));
        this.limitPackets = this.bA(new mx.addon.setting.BooleanSetting((String) "LimitPackets", false));
        this.maxPackets = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxPackets", 60.0, 0.0, 200.0, this.limitPackets::u));
        this.pulse = this.bA(new mx.addon.setting.BooleanSetting((String) "Pulse", false));
        this.factor = this.bz(new mx.addon.setting.DoubleSetting((String) "Factor", 1.0, 0.0, 10.0, this.pulse::u));
        this.indicator = this.bA(new mx.addon.setting.BooleanSetting((String) "Indicator", true).B());
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 255), this.indicator::y));
        this.yOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0, -200, 200, this.indicator::y));
        this.cancel = this.bC(new mx.addon.setting.KeybindSetting((String) "Cancel", -1));
        this.aU((String) "瞬移");
        FS = this;
    }

    private static native Object xR(char var0);
}
