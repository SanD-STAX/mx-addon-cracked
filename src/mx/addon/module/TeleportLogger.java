/*
 * [去混淆] 原类: a.a.a.b.a.a.d.u
 * [去混淆] 新类: mx.addon.module.TeleportLogger
 * [去混淆] 真实模块名: TeleportLogger
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: TeleportLogger）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PlayerDeathEvent;
import mx.addon.event.SoundPlayEvent;
import mx.addon.event.ClientUpdateEvent;
import com.google.common.collect.Maps;
import mx.addon.MxAddon;
import mx.addon.accessor.EntityAccessor;
import java.awt.Color;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvents;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.player.AbstractClientPlayer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class TeleportLogger extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting box;

    private final mx.addon.setting.BooleanSetting teleport;

    private final mx.addon.setting.ColorSetting chamsFill;

    private final mx.addon.setting.BooleanSetting message = this.bA(new mx.addon.setting.BooleanSetting((String) "Message", true));

    private final mx.addon.math.CooldownTimer O;

    public static TeleportLogger Js;

    private final mx.addon.setting.ColorSetting chamsLine;

    private final mx.addon.setting.DoubleSetting maxTime;

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.setting.ColorSetting text;

    private final mx.addon.setting.ColorSetting fill;

    private final Map Jz;

    private final Map Jy;

    private final mx.addon.setting.BooleanSetting chorus;

    private static CopyOnWriteArrayList<TeleportLogEntry> JA;

    private final mx.addon.setting.DoubleSetting distance;

    public static boolean $skidonion$637392896;

    static {
        NativeLoader.___(296, TeleportLogger.class);
        NativeRegistration.___296_00(TeleportLogger.class);
    }

    @EventSubscribe
    public void mG(PlayerDeathEvent event) {
        if (this.teleport.u()) {
            this.Jy.remove(event.b().getGameProfile().getId());
            this.Jz.remove(event.b().getGameProfile().getId());
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.chorus.u()) {
            JA.removeIf(TeleportLogEntry::g);
        }
        if (this.teleport.u() && this.O.d(this.delay.O())) {
            this.O.a();
            for (AbstractClientPlayer var3 : (java.lang.Iterable<AbstractClientPlayer>) (MxAddon.x.tm())) {
                if (var3 != null && !var3.equals(Bh.player)) {
                    mx.addon.world.PlayerUtils01 var4 = (mx.addon.world.PlayerUtils01) this.Jy.get(var3.getGameProfile().getId());
                    if (var4 != null && mx.addon.world.WorldUtils06.Ji(var4.getX(), var4.getZ(), var3.getX(), var3.getZ()) >= this.distance.O()) {
                        if (this.message.u()) {
                            this.bm("§f" + var3.getName().getString() + " §rTeleported to §f" + var3.getBlockX() + ", " + var3.getBlockY() + ", " + var3.getBlockZ() + ".");
                        }
                        this.Jz.put(var3.getGameProfile().getId(), new mx.addon.render.PlayerChamsRenderer(var4));
                    }
                    this.Jy.put(var3.getGameProfile().getId(), new mx.addon.world.PlayerUtils01(var3));
                }
            }
        }
    }

    @EventSubscribe
    public void zi(SoundPlayEvent event) {
        if (!bG() && this.chorus.u()) {
            if (event.ad.getLocation() == SoundEvents.CHORUS_FRUIT_TELEPORT.getLocation()) {
                JA.add(new TeleportLogEntry(new Vec3(event.ad.getX(), event.ad.getY(), event.ad.getZ()), new mx.addon.math.CooldownTimer()));
            }
        }
    }

    public TeleportLogger() {
        super((String) "TeleportLogger", mx.addon.module.Category.Exploit);
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 255, 255, 100)).f(true));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100)).f(true));
        this.text = this.by(new mx.addon.setting.ColorSetting((String) "Text", new Color(255, 255, 255, 255)).f(true));
        this.chamsFill = this.by(new mx.addon.setting.ColorSetting((String) "ChamsFill", new Color(255, 255, 255, 100)).f(true));
        this.chamsLine = this.by(new mx.addon.setting.ColorSetting((String) "ChamsLine", new Color(255, 255, 255, 100)).f(true));
        this.chorus = this.bA(new mx.addon.setting.BooleanSetting((String) "Chorus", false).B());
        this.maxTime = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxTime", 10.0, 0.0, 50.0, 1.0, this.chorus::y).X((String) "s"));
        this.teleport = this.bA(new mx.addon.setting.BooleanSetting((String) "Teleport", false).B());
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 1.0, 0.0, 10.0, 0.01, this.teleport::y).X((String) "s"));
        this.distance = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 20.0, 0.0, 100.0, 0.01, this.teleport::y).X((String) "m"));
        this.Jy = Maps.newConcurrentMap();
        this.Jz = Maps.newConcurrentMap();
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "传送检测");
        Js = this;
    }

    @Override
    public void v() {
        this.Jy.clear();
        this.Jz.clear();
    }

    @Override
    public void bs() {
        this.Jy.clear();
        this.Jz.clear();
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.teleport.u()) {
            for (mx.addon.render.PlayerChamsRenderer var3 : (java.lang.Iterable<mx.addon.render.PlayerChamsRenderer>) (this.Jz.values())) {
                Player var4 = var3.a;
                AABB var5 = ((EntityAccessor) var4).getDimensions().makeBoundingBox(var4.position());
                if (this.box.f) {
                    mx.addon.render.WorldRenderHelper.Do(matrixStack, var5, this.box.a());
                }
                if (this.fill.f) {
                    mx.addon.render.WorldRenderHelper.Dn(matrixStack, var5, this.fill.a());
                }
                if (this.chamsFill.f || this.chamsLine.f) {
                    var3.b(matrixStack, this.chamsFill, this.chamsLine, 1.0F);
                }
                if (this.text.f) {
                    mx.addon.render.WorldRenderHelper.Di(var4.getName().getString() + " Teleported", new Vec3(var4.getX(), ((EntityAccessor) var4).getDimensions().makeBoundingBox(var4.position()).maxY + 0.5, var4.getZ()), this.text.a());
                }
            }
        }
        if (this.chorus.u()) {
            for (TeleportLogEntry var7 : (java.lang.Iterable<TeleportLogEntry>) (JA)) {
                Vec3 var8 = var7.g;
                AABB var9 = new AABB(var8.x() - 0.3, var8.y(), var8.z() - 0.3, var8.x() + 0.3, var8.y() + 1.85, var8.z() + 0.3);
                if (this.box.f) {
                    mx.addon.render.WorldRenderHelper.Do(matrixStack, var9, this.box.a());
                }
                if (this.fill.f) {
                    mx.addon.render.WorldRenderHelper.Dn(matrixStack, var9, this.fill.a());
                }
                if (this.text.f) {
                    mx.addon.render.WorldRenderHelper.Di((String) "Chorus", new Vec3(var9.getCenter().x(), var9.maxY + 0.5, var9.getCenter().z()), this.text.a());
                }
            }
        }
    }

    private static native Object zj(char var0);
}
