/*
 * [去混淆] 原类: a.a.a.b.a.a.d.l
 * [去混淆] 新类: mx.addon.module.ChorusControl
 * [去混淆] 真实模块名: ChorusControl
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: ChorusControl）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.event.PlayerMoveEvent;
import java.awt.Color;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Pos;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.PosRot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.StatusOnly;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ChorusControl extends mx.addon.module.Module {

    int vD;

    Vec3 vA;

    ClientboundPlayerPositionPacket vB;

    private final mx.addon.setting.ColorSetting color;

    boolean vC;

    final mx.addon.setting.KeybindSetting confirm = this.bC(new mx.addon.setting.KeybindSetting((String) "Confirm", -1));

    public static boolean $skidonion$1358670034;

    @EventSubscribe(c = -200)
    public void bX(PlayerMoveEvent event) {
        if (this.vB != null) {
            event.N(0.0);
            event.O(0.0);
            event.P(0.0);
        }
    }

    private native void aE();

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent e) {
        if (e.o() instanceof ClientboundPlayerPositionPacket var3 && (this.vC || this.vA != null)) {
            this.vB = var3;
            this.vA = new Vec3(this.vB.getX(), this.vB.getY(), this.vB.getZ());
            e.p();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (Bh.player.getUseItem() != null) {
            if (Bh.player.getUseItem().getItem() == Items.CHORUS_FRUIT) {
                this.vC = true;
            } else if (this.vC) {
                this.vD++;
                if (this.vD > 5) {
                    this.vC = false;
                    this.vD = 0;
                }
            }
            if (this.confirm.p() && this.vB != null) {
                this.vB.handle(Bh.getConnection());
                this.aE();
            }
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.vA != null) {
            mx.addon.render.WorldRenderHelper.Dn(matrixStack, new AABB(this.vA.x() - 0.3, this.vA.y(), this.vB.getZ() - 0.3, this.vA.x() + 0.3, this.vA.y() + 1.85, this.vA.z() + 0.3), this.color.a());
        }
    }

    @EventSubscribe
    public void C(PacketSendEvent e) {
        if (this.vB != null && (e.o() instanceof ServerboundMovePlayerPacket || e.o() instanceof PosRot || e.o() instanceof Rot || e.o() instanceof StatusOnly || e.o() instanceof Pos)) {
            e.p();
        }
    }

    static {
        NativeLoader.___(169, ChorusControl.class);
        NativeRegistration.___169_60(ChorusControl.class);
    }

    @Override
    public void z() {
        if (this.vB != null) {
            this.vB.handle(Bh.getConnection());
            this.aE();
        }
    }

    public ChorusControl() {
        super((String) "ChorusControl", mx.addon.module.Category.Exploit);
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 100)));
        this.vA = null;
        this.vB = null;
        this.vC = false;
        this.vD = 0;
        this.aU((String) "紫颂果控制");
    }

    private static native Object a(char var0);
}
