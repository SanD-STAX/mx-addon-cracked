/*
 * [去混淆] 原类: a.a.a.b.a.a.f.O
 * [去混淆] 新类: mx.addon.module.LogoutSpots
 * [去混淆] 真实模块名: LogoutSpots
 * [去混淆] 角色: Render 分类模块类（真实模块名: LogoutSpots）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import com.google.common.collect.Maps;
import mx.addon.MxAddon;
import mx.addon.accessor.EntityAccessor;
import java.awt.Color;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Entry;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class LogoutSpots extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting chamsFill;

    private final mx.addon.setting.ColorSetting text;

    private final mx.addon.setting.BooleanSetting health;

    final Map Tc;

    private final mx.addon.setting.ColorSetting chamsLine;

    private final mx.addon.setting.BooleanSetting totem;

    private final mx.addon.setting.BooleanSetting message;

    private final mx.addon.setting.ColorSetting fill;

    private final mx.addon.setting.ColorSetting box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 255, 255, 100)).f(true));

    public static boolean $skidonion$1920304111;

    static {
        NativeLoader.___(412, LogoutSpots.class);
        NativeRegistration.___412_00(LogoutSpots.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        for (LogoutSpotEntry var3 : (java.lang.Iterable<LogoutSpotEntry>) (this.Tc.values())) {
            mx.addon.render.PlayerChamsRenderer var4 = var3.d;
            if (var4 != null) {
                Player var5 = var4.a;
                if (Bh.level != null && Bh.level.hasChunk(var5.chunkPosition().x, var5.chunkPosition().z)) {
                    AABB var6 = ((EntityAccessor) var5).getDimensions().makeBoundingBox(var5.position());
                    if (this.box.f) {
                        mx.addon.render.WorldRenderHelper.Do(matrixStack, var6, this.box.a());
                    }
                    if (this.fill.f) {
                        mx.addon.render.WorldRenderHelper.Dn(matrixStack, var6, this.fill.a());
                    }
                    if (this.chamsFill.f || this.chamsLine.f) {
                        var4.b(matrixStack, this.chamsFill, this.chamsLine, 1.0F);
                    }
                    if (this.text.f) {
                        mx.addon.render.WorldRenderHelper.Di(var5.getName().getString() + (this.health.u() ? mx.addon.module.TextRadar.kR(var5) + " " + Hx(var5.getHealth() + var5.getAbsorptionAmount()) : (String) "") + (this.totem.u() && MxAddon.o.pe(var5) > 0 ? mx.addon.module.TextRadar.kS(MxAddon.o.pe(var5)) + " -" + MxAddon.o.pe(var5) : (String) ""), new Vec3(var5.getX(), ((EntityAccessor) var5).getDimensions().makeBoundingBox(var5.position()).maxY + 0.5, var5.getZ()), this.text.a());
                    }
                } else if (var3.b.d(300.0)) {
                    var3.d = null;
                }
            }
        }
    }

    public static float Hx(double value) {
        BigDecimal var2 = new BigDecimal(value);
        var2 = var2.setScale(1, RoundingMode.HALF_UP);
        return var2.floatValue();
    }

    public LogoutSpots() {
        super((String) "LogoutSpots", mx.addon.module.Category.Render);
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100)).f(true));
        this.text = this.by(new mx.addon.setting.ColorSetting((String) "Text", new Color(255, 255, 255, 255)).f(true));
        this.chamsFill = this.by(new mx.addon.setting.ColorSetting((String) "ChamsFill", new Color(255, 255, 255, 100)).f(true));
        this.chamsLine = this.by(new mx.addon.setting.ColorSetting((String) "ChamsLine", new Color(255, 255, 255, 100)).f(true));
        this.Tc = Maps.newConcurrentMap();
        this.health = this.bA(new mx.addon.setting.BooleanSetting((String) "Health", true));
        this.totem = this.bA(new mx.addon.setting.BooleanSetting((String) "Totem", true));
        this.message = this.bA(new mx.addon.setting.BooleanSetting((String) "Message", true));
        this.aU((String) "退出记录");
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (!bG()) {
            if (event.o() instanceof ClientboundPlayerInfoUpdatePacket var3) {
                if (var3.actions().contains(Action.ADD_PLAYER)) {
                    for (Entry var4 : var3.newEntries()) {
                        if (var4.gameMode() != GameType.SPECTATOR) {
                            for (UUID var6 : (java.lang.Iterable<UUID>) (this.Tc.keySet())) {
                                if (var6.equals(var4.profile().getId())) {
                                    LogoutSpotEntry var7 = (LogoutSpotEntry) this.Tc.get(var6);
                                    if (this.message.u()) {
                                        Bh.execute(() -> this.bm("§f" + var7.a + " §rLogged back at §f" + var7.c.getX() + ", " + var7.c.getY() + ", " + var7.c.getZ()));
                                    }
                                    this.Tc.remove(var6);
                                }
                            }
                        }
                    }
                }
            } else if (event.o() instanceof ClientboundPlayerInfoRemovePacket var8) {
                for (UUID var15 : var8.profileIds()) {
                    for (Player var17 : (java.lang.Iterable<Player>) (MxAddon.x.tm())) {
                        if (var17 != Bh.player && var17.getUUID().equals(var15) && !this.Tc.containsKey(var15)) {
                            mx.addon.render.PlayerChamsRenderer var18 = new mx.addon.render.PlayerChamsRenderer(var17);
                            if (this.message.u()) {
                                Bh.execute(() -> this.bm("§f" + var17.getName().getString() + " §rLogged out at §f" + var17.getBlockX() + ", " + var17.getBlockY() + ", " + var17.getBlockZ()));
                            }
                            this.Tc.put(var15, new LogoutSpotEntry(var17.getName().getString(), var18));
                        }
                    }
                }
            }
        }
    }

    @Override
    public void z() {
        this.Tc.clear();
    }

    private static native Object HA(char var0);
}
