/*
 * [去混淆] 原类: a.a.a.b.a.a.g.v
 * [去混淆] 新类: mx.addon.module.HoleSnap
 * [去混淆] 真实模块名: HoleSnap
 * [去混淆] 角色: Movement 分类模块类（真实模块名: HoleSnap）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class HoleSnap extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting timeOut;

    public final mx.addon.setting.BooleanSetting iu;

    public final mx.addon.setting.ColorSetting H;

    private int rx;

    public final mx.addon.setting.DoubleSetting circleSize;

    public final mx.addon.setting.DoubleSetting segments;

    private BlockPos rw;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.DoubleSetting steps;

    boolean rt;

    public final mx.addon.setting.DoubleSetting kU;

    public static HoleSnap rm;

    private final mx.addon.setting.DoubleSetting priority;

    Vec3 rv;

    public final mx.addon.setting.BooleanSetting rp;

    public final mx.addon.setting.BooleanSetting anyHole = this.bA(new mx.addon.setting.BooleanSetting((String) "AnyHole", true));

    private int ry;

    boolean ru;

    public final mx.addon.setting.BooleanSetting up;

    public static boolean $skidonion$1901211831;

    @EventSubscribe
    public void bX(mx.addon.event.PlayerMoveEvent event) {
        if (!this.rp.u()) {
            if (!Bh.player.isAlive() || Bh.player.isFallFlying()) {
                this.bl();
            } else if (this.rx > 8) {
                this.bl();
            } else if (this.rw == null) {
                this.bl();
            } else {
                Vec3 var2 = Bh.player.position();
                this.rv = new Vec3(this.rw.getX() + 0.5, Bh.player.getY(), this.rw.getZ() + 0.5);
                Direction var3;
                if (MxAddon.f.hc(this.rw) && (var3 = MxAddon.f.hd(this.rw)) != null) {
                    this.rv = this.rv.add(new Vec3(var3.getNormal().getX() * 0.5, var3.getNormal().getY() * 0.5, var3.getNormal().getZ() * 0.5));
                }
                this.ru = true;
                this.rt = true;
                float var4 = gJ(var2, this.rv).x;
                float var5 = var4 / 180.0F * (float) Math.PI;
                double var6 = var2.distanceTo(this.rv);
                double var8 = Math.min(0.2873, var6);
                double var10 = -((float) Math.sin(var5)) * var8;
                double var12 = (float) Math.cos(var5) * var8;
                event.N(var10);
                event.P(var12);
                if (Math.abs(var10) < 0.1 && Math.abs(var12) < 0.1 && var2.y <= this.rw.getY() + 0.5) {
                    this.bl();
                }
                this.rx = Bh.player.horizontalCollision ? ++this.rx : 0;
            }
        }
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.rw = MxAddon.f.hb((float) this.range.O(), true, this.anyHole.u(), this.up.u());
        if (this.rw == null) {
            this.bl();
        } else {
            this.ry++;
            if (this.ry > this.timeOut.O() - 1.0) {
                this.bl();
            } else {
                this.ru = true;
                if (this.rp.u()) {
                    if (!Bh.player.isAlive() || Bh.player.isFallFlying()) {
                        this.bl();
                    } else if (this.rx > 8) {
                        this.bl();
                    } else if (this.rw == null) {
                        this.bl();
                    } else {
                        Vec3 var2 = Bh.player.position();
                        this.rv = new Vec3(this.rw.getX() + 0.5, Bh.player.getY(), this.rw.getZ() + 0.5);
                        Direction var3;
                        if (MxAddon.f.hc(this.rw) && (var3 = MxAddon.f.hd(this.rw)) != null) {
                            this.rv = this.rv.add(new Vec3(var3.getNormal().getX() * 0.5, var3.getNormal().getY() * 0.5, var3.getNormal().getZ() * 0.5));
                        }
                        this.ru = true;
                        this.rt = true;
                        float var4 = gJ(var2, this.rv).x;
                        float var5 = var4 / 180.0F * (float) Math.PI;
                        double var6 = var2.distanceTo(this.rv);
                        double var8 = Math.min(0.2873, var6);
                        double var10 = -((float) Math.sin(var5)) * var8;
                        double var12 = (float) Math.cos(var5) * var8;
                        if (Math.abs(var10) < 0.25 && Math.abs(var12) < 0.25 && var2.y <= this.rw.getY() + 0.8) {
                            this.bl();
                        } else {
                            this.rx = Bh.player.horizontalCollision ? ++this.rx : 0;
                        }
                    }
                }
            }
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.rv != null && this.rw != null) {
            GL11.glEnable(3042);
            Color var2 = this.H.a();
            Vec3 var3 = new Vec3(this.rv.x, this.rw.getY(), this.rv.z());
            if (this.iu.u()) {
                double var4 = 0.01;
                for (double var6 = 0.0; var6 < this.circleSize.O(); var6 += var4) {
                    oI(matrixStack, mx.addon.render.ColorGradientUtils.d(var2, (int) Math.min(var2.getAlpha() * 2 / (this.circleSize.O() / var4), 255.0)), var6, var3, this.segments.Q());
                }
            } else {
                oI(matrixStack, var2, this.circleSize.O(), var3, this.segments.Q());
            }
            GL11.glDisable(3042);
        }
    }

    static {
        NativeLoader.___(146, HoleSnap.class);
        NativeRegistration.___146_30(HoleSnap.class);
    }

    private static double gL(double angleIn) {
        double var2 = angleIn % 360.0;
        if (var2 >= 180.0) {
            var2 -= 360.0;
        }
        if (var2 < -180.0) {
            var2 += 360.0;
        }
        return var2;
    }

    @Override
    public void v() {
        this.ru = false;
        if (bG()) {
            this.bl();
        } else {
            this.rt = false;
            this.rw = MxAddon.f.hb((float) this.range.O(), true, this.anyHole.u(), this.up.u());
        }
    }

    @EventSubscribe(c = -99)
    public void lq(mx.addon.event.TimerEvent event) {
        if (this.ru) {
            event.ai(this.kU.P());
        }
    }

    @EventSubscribe
    public void kM(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.bl();
        }
    }

    public HoleSnap() {
        super((String) "HoleSnap", (String) "HoleSnap", mx.addon.module.Category.Movement);
        this.kU = this.bz(new mx.addon.setting.DoubleSetting((String) "Timer", 1.0, 0.1, 8.0, 0.1));
        this.up = this.bA(new mx.addon.setting.BooleanSetting((String) "Up", true));
        this.rp = this.bA(new mx.addon.setting.BooleanSetting((String) "Grim", false));
        this.H = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 100)));
        this.circleSize = this.bz(new mx.addon.setting.DoubleSetting((String) "CircleSize", 1.0, 0.1F, 2.5));
        this.iu = this.bA(new mx.addon.setting.BooleanSetting((String) "Fade", true));
        this.segments = this.bz(new mx.addon.setting.DoubleSetting((String) "Segments", 180, 0, 360));
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5, 1, 50));
        this.timeOut = this.bz(new mx.addon.setting.DoubleSetting((String) "TimeOut", 40, 0, 100));
        this.steps = this.bz(new mx.addon.setting.DoubleSetting((String) "Steps", 0.8, 0.0, 1.0, 0.01, this.rp::u));
        this.priority = this.bz(new mx.addon.setting.DoubleSetting((String) "Priority", 10, 0, 100, this.rp::u));
        this.rt = false;
        this.ru = false;
        this.aU((String) "拉坑");
        rm = this;
    }

    @EventSubscribe
    public void al(mx.addon.event.RotationRequestEvent event) {
        if (this.rp.u() && this.rw != null) {
            this.rv = new Vec3(this.rw.getX() + 0.5, Bh.player.getY(), this.rw.getZ() + 0.5);
            Direction var2;
            if (MxAddon.f.hc(this.rw) && (var2 = MxAddon.f.hd(this.rw)) != null) {
                this.rv = this.rv.add(new Vec3(var2.getNormal().getX() * 0.5, var2.getNormal().getY() * 0.5, var2.getNormal().getZ() * 0.5));
            }
            event.g(this.rv, this.steps.P(), this.priority.P());
        }
    }

    public static Vec2 gJ(Vec3 posFrom, Vec3 posTo) {
        Vec3 var2 = posTo.subtract(posFrom);
        return gK(var2);
    }

    @Override
    public void z() {
        this.rw = null;
        this.rx = 0;
        this.ry = 0;
        if (!bG()) {
            if (this.rt && !this.rp.u()) {
                mx.addon.nativebridge.NativeBridge01.ad(0.0);
                mx.addon.nativebridge.NativeBridge01.ah(0.0);
            }
        }
    }

    private static Vec2 gK(Vec3 vec) {
        double var1 = vec.x;
        double var3 = vec.z;
        double var5 = Math.hypot(var1, var3);
        var3 = vec.z;
        double var7 = vec.x;
        double var9 = gL(Math.toDegrees(Math.atan2(var3, var7)) - 90.0);
        double var11 = gL(Math.toDegrees(-Math.atan2(vec.y, var5)));
        return new Vec2((float) var9, (float) var11);
    }

    public static void oI(PoseStack matrixStack, Color color, double circleSize, Vec3 pos, int segments) {
        Vec3 var6 = Bh.getBlockEntityRenderDispatcher().camera.getPosition();
        RenderSystem.disableDepthTest();
        Matrix4f var7 = matrixStack.last().pose();
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        float var8 = color.getAlpha() / 255.0F;
        float var9 = color.getRed() / 255.0F;
        float var10 = color.getGreen() / 255.0F;
        float var11 = color.getBlue() / 255.0F;
        BufferBuilder var12 = Tesselator.getInstance().begin(Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
        double var13 = 0.0;
        while (var13 < 360.0) {
            double var15 = Math.sin(Math.toRadians(var13)) * circleSize;
            double var17 = Math.cos(Math.toRadians(var13)) * circleSize;
            Vec3 var19 = new Vec3(pos.x + var15, pos.y, pos.z + var17).add(-var6.x, -var6.y, -var6.z);
            var12.addVertex(var7, (float) var19.x, (float) var19.y, (float) var19.z).setColor(var9, var10, var11, var8);
            var13 += 360.0 / segments;
        }
        BufferUploader.drawWithShader(var12.buildOrThrow());
        RenderSystem.enableDepthTest();
    }

    @EventSubscribe(c = -999)
    public void oJ(mx.addon.event.KeyboardInputEvent e) {
        if (this.rp.u()) {
            if (!mx.addon.module.AntiCheat.Vv.IN()) {
                this.bm((String) "§4HoleSnap require MovementSync.");
                this.bl();
            } else if (!Bh.player.isHandsBusy() && !mx.addon.module.Freecam.ac.bb()) {
                Bh.player.input.leftImpulse = 0.0F;
                Bh.player.input.forwardImpulse = 1.0F;
            }
        }
    }

    private static native Object oK(char var0);
}
