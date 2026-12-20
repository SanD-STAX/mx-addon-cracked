/*
 * [去混淆] 原类: a.a.a.c.a.w
 * [去混淆] 新类: mx.addon.manager.ModuleManager
 * [去混淆] 角色: ModuleManager - 模块注册、按名查找、列表管理、渲染调度
 */
package mx.addon.manager;

import mx.addon.event.RenderHudEvent;
import mx.addon.module.ExtraTab;
import mx.addon.module.BreakESP;
import mx.addon.module.PlaceRender;
import mx.addon.module.FastWeb;
import mx.addon.module.AntiVoid;
import mx.addon.module.FastSwim;
import mx.addon.module.Panic;
import mx.addon.module.AutoPush;
import mx.addon.module.TpChase;
import mx.addon.module.AntiRegear;
import mx.addon.module.Quiver;
import mx.addon.module.Burrow;
import mx.addon.module.AntiWeak;
import mx.addon.module.AutoMend;
import mx.addon.module.HoleFiller;
import mx.addon.module.Aura;
import mx.addon.module.AutoTrap;
import mx.addon.module.AntiPhase;
import mx.addon.module.AntiRegearPlus;
import mx.addon.module.AutoSpear;
import mx.addon.module.Criticals;
import mx.addon.module.Breaker;
import mx.addon.module.WebCleaner;
import mx.addon.module.CevBreaker;
import mx.addon.module.AimBot;
import mx.addon.module.CombatAssistant;
import mx.addon.module.IRC;
import mx.addon.module.Fonts;
import mx.addon.module.AntiCheat;
import mx.addon.module.ClientSetting;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import org.lwjgl.opengl.GL11;

public class ModuleManager implements mx.addon.render.MinecraftHolder {

    private final ArrayList KZ;

    private final ArrayList KY = new ArrayList();

    private final boolean Lb;

    private final boolean La;

    static Object Lc;

    static {
        // [deobfuscated] recovered string pool (1 entries)
      Lc = new Object[] { "%d:%02d" };

    }

    public mx.addon.module.Sorter Bf() {
        for (mx.addon.module.Module var2 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var2 instanceof mx.addon.module.Sorter var3) {
                return var3;
            }
        }
        return null;
    }

    public ArrayList AT() {
        return this.KY;
    }

    public void AY(PoseStack matrices) {
        GL11.glEnable(2848);
        for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var3.bb()) {
                try {
                    var3.M(matrices);
                } catch (Exception var6) {
                    var6.printStackTrace();
                    if (ClientSetting.Xp.debugException.u()) {
                        CommandManager.bm("§4An error has occurred (" + var3.gR() + " [onRender3D]) Message: [" + var6.getMessage() + "]");
                    }
                }
            }
        }
        try {
            MxAddon.e.b(mx.addon.event.WorldRenderEvent.a(matrices, Bh.getTimer().getGameTimeDeltaPartialTick(true)));
        } catch (Exception var5) {
            var5.printStackTrace();
            if (ClientSetting.Xp.debugException.u()) {
                CommandManager.bm("§4An error has occurred (Render3DEvent) Message: [" + var5.getMessage() + "]");
            }
        }
        GL11.glDisable(2848);
    }

    private void Bb(GuiGraphics ctx) {
        if (Bh.player != null) {
            byte var2 = 14;
            int var3 = var2 + 2;
            int var4 = var2 + 92;
            byte var5 = 14;
            byte var6 = 6;
            int var7 = 0;
            for (MobEffectInstance var9 : Bh.player.getActiveEffects()) {
                String var10 = ((MobEffect) var9.getEffect().value()).getDisplayName().getString();
                int var11 = var9.getDuration();
                int var12 = Math.max(0, var11 / 20);
                int var13 = var12 / 60;
                int var14 = var12 % 60;
                String var15 = String.format("%d:%02d", var13, var14);
                String var16 = var10 + " " + var15;
                boolean var17 = FontManager.a();
                int var18 = var17 ? (int) FontManager.a.Y(var16) : (int) mx.addon.render.TextRenderer.zG(var16);
                int var19 = var18 + var6 * 2;
                int var20 = var4 + var7 * (var5 + 4);
                short var21 = 180;
                mx.addon.render.RenderUtils.dZ(ctx.pose(), var3, var20, var19, var5, 4.0F, new Color(255, 255, 255, var21));
                mx.addon.render.RenderUtils.dU(ctx.pose(), var3, var20, var19, var5, 4.0F, new Color(220, 224, 230, 160), 48);
                int var22 = var3 + var6;
                double var23 = var20 + (var5 - (var17 ? FontManager.a.aa() : mx.addon.render.TextRenderer.zH())) / 2.0;
                mx.addon.render.TextRenderer.zL(ctx, var16, var22, var23, new Color(30, 30, 30).getRGB(), var17);
                if (++var7 >= 5) {
                    break;
                }
            }
        }
    }

    public void AV(int eventKey) {
        if (eventKey != -1 && eventKey != 0) {
            this.AW(eventKey, false);
        }
    }

    public void pc() {
        if (mx.addon.compat.BaritoneBridge.HI) {
            this.Bg(new mx.addon.module.Baritone());
        }
        this.Bg(new Panic());
        this.Bg(new mx.addon.module.AutoKit());
        this.Bg(new Fonts());
        this.Bg(new mx.addon.module.NoTerrainScreen());
        this.Bg(new mx.addon.module.AutoCrystal());
        this.Bg(new mx.addon.module.AutoCrystalPlus());
        this.Bg(new AutoSpear());
        this.Bg(new mx.addon.module.Ambience());
        this.Bg(new mx.addon.module.Skybox());
        this.Bg(new mx.addon.module.AntiHunger());
        this.Bg(new AntiVoid());
        this.Bg(new mx.addon.module.AutoWalk());
        this.Bg(new mx.addon.module.VClip());
        this.Bg(new ExtraTab());
        this.Bg(new AntiWeak());
        this.Bg(new mx.addon.module.BedCrafter());
        this.Bg(new mx.addon.module.AutoWither());
        this.Bg(new mx.addon.module.EnemyAlert());
        this.Bg(new mx.addon.module.FriendMisc());
        this.Bg(new mx.addon.module.EnemyMisc());
        this.Bg(new mx.addon.module.AspectRatio());
        this.Bg(new mx.addon.module.ChunkESP());
        this.Bg(new Aura());
        this.Bg(new mx.addon.module.PistonCrystal());
        this.Bg(new mx.addon.module.AutoAnchor());
        this.Bg(new WebCleaner());
        this.Bg(new mx.addon.module.PhaseESP());
        this.Bg(new mx.addon.module.AutoArmor());
        this.Bg(new Breaker());
        this.Bg(new mx.addon.module.AutoLog());
        this.Bg(new mx.addon.module.AutoEZ());
        this.Bg(new mx.addon.module.SelfTrap());
        this.Bg(new AutoMend());
        this.Bg(new mx.addon.module.AutoPot());
        this.Bg(new AutoPush());
        this.Bg(new mx.addon.module.Offhand());
        this.Bg(new mx.addon.module.Nuker());
        this.Bg(new AutoTrap());
        this.Bg(new mx.addon.module.AutoWeb());
        this.Bg(new mx.addon.module.Blink());
        this.Bg(new mx.addon.module.ChorusControl());
        this.Bg(new mx.addon.module.BlockStrafe());
        this.Bg(new FastSwim());
        this.Bg(new mx.addon.module.Blocker());
        this.Bg(new Quiver());
        this.Bg(new mx.addon.module.BowBomb());
        this.Bg(new BreakESP());
        this.Bg(new Burrow());
        this.Bg(new mx.addon.module.Punctuation());
        this.Bg(new mx.addon.module.AlienPunctuation());
        this.Bg(new mx.addon.module.MaceSpoof());
        this.Bg(new mx.addon.module.VClipMace());
        this.Bg(new mx.addon.module.CameraClip());
        this.Bg(new mx.addon.module.ChatAppend());
        this.Bg(new mx.addon.module.ChatPrefix());
        this.Bg(new mx.addon.module.ClickGui());
        this.Bg(new mx.addon.module.InfiniteTrident());
        this.Bg(new mx.addon.module.LavaFiller());
        this.Bg(new AntiPhase());
        this.Bg(new mx.addon.module.Clip());
        this.Bg(new AntiCheat());
        this.Bg(new IRC());
        this.Bg(new mx.addon.module.Items());
        this.Bg(new mx.addon.module.Fov());
        this.Bg(new Criticals());
        this.Bg(new CevBreaker());
        this.Bg(new mx.addon.module.Crosshair());
        this.Bg(new mx.addon.module.Chams());
        this.Bg(new mx.addon.module.AntiPacket());
        this.Bg(new mx.addon.module.AutoReconnect());
        this.Bg(new mx.addon.module.ESP());
        this.Bg(new mx.addon.module.TargetESP());
        this.Bg(new mx.addon.module.JumpCircle());
        this.Bg(new mx.addon.module.BedrockClip());
        this.Bg(new mx.addon.module.HoleESP());
        this.Bg(new mx.addon.module.Tracers());
        this.Bg(new mx.addon.module.MovementSync());
        this.Bg(new mx.addon.module.ElytraFly());
        this.Bg(new mx.addon.module.JiaFei());
        this.Bg(new mx.addon.module.ElytraReplace());
        this.Bg(new mx.addon.module.PacketLogger());
        this.Bg(new mx.addon.module.TeleportLogger());
        this.Bg(new mx.addon.module.SkinFlicker());
        this.Bg(new mx.addon.module.EntityControl());
        this.Bg(new mx.addon.module.NameTags());
        this.Bg(new mx.addon.module.ShulkerViewer());
        this.Bg(new mx.addon.module.PingSpoof());
        this.Bg(new mx.addon.module.FakePlayer());
        this.Bg(new mx.addon.module.Spammer());
        this.Bg(new mx.addon.module.MotionCamera());
        this.Bg(new mx.addon.module.HighLight());
        this.Bg(new mx.addon.module.FastFall());
        this.Bg(new FastWeb());
        this.Bg(new mx.addon.module.Flatten());
        this.Bg(new mx.addon.module.Fly());
        this.Bg(new mx.addon.module.EntityFly());
        this.Bg(new mx.addon.module.MountFly());
        this.Bg(new mx.addon.module.Yaw());
        this.Bg(new mx.addon.module.Freecam());
        this.Bg(new mx.addon.module.FreeLook());
        this.Bg(new mx.addon.module.Timer());
        this.Bg(new mx.addon.module.Tips());
        this.Bg(new ClientSetting());
        this.Bg(new mx.addon.module.FakeCoords());
        this.Bg(new mx.addon.module.Colors());
        this.Bg(new mx.addon.module.TextRadar());
        this.Bg(new mx.addon.module.HUD());
        this.Bg(new mx.addon.module.NoResourcePack());
        this.Bg(new mx.addon.module.RocketExtend());
        this.Bg(new HoleFiller());
        this.Bg(new mx.addon.module.HoleSnap());
        this.Bg(new mx.addon.module.LogoutSpots());
        this.Bg(new mx.addon.module.AutoTool());
        this.Bg(new mx.addon.module.Trajectories());
        this.Bg(new mx.addon.module.KillEffect());
        this.Bg(new mx.addon.module.DeathVideo());
        this.Bg(new mx.addon.module.AutoPearl());
        this.Bg(new mx.addon.module.AutoPearlBot());
        this.Bg(new mx.addon.module.AntiEffects());
        this.Bg(new mx.addon.module.NoFall());
        this.Bg(new mx.addon.module.ModelSwap());
        this.Bg(new mx.addon.module.NoRender());
        this.Bg(new mx.addon.module.NoSlow());
        this.Bg(new mx.addon.module.NoSound());
        this.Bg(new mx.addon.module.AirPlace());
        this.Bg(new mx.addon.module.PacketEat());
        this.Bg(new mx.addon.module.PacketFly());
        this.Bg(new mx.addon.module.PacketMine());
        this.Bg(new mx.addon.module.PacketControl());
        this.Bg(new mx.addon.module.Phase());
        this.Bg(new PlaceRender());
        this.Bg(new mx.addon.module.CrystalESP());
        this.Bg(new mx.addon.module.InteractTweaks());
        this.Bg(new mx.addon.module.PopChams());
        this.Bg(new mx.addon.module.LowHealthTP());
        this.Bg(new mx.addon.module.Replenish());
        this.Bg(new mx.addon.module.ServerLagger());
        this.Bg(new mx.addon.module.Scaffold());
        this.Bg(new mx.addon.module.Shader());
        this.Bg(new mx.addon.module.AntiCrawl());
        this.Bg(new AntiRegear());
        this.Bg(new AntiRegearPlus());
        this.Bg(new mx.addon.module.AutoRegearLala());
        this.Bg(new mx.addon.module.SafeWalk());
        this.Bg(new mx.addon.module.NoJumpDelay());
        this.Bg(new mx.addon.module.Speed());
        this.Bg(new mx.addon.module.Sprint());
        this.Bg(new mx.addon.module.Strafe());
        this.Bg(new mx.addon.module.Step());
        this.Bg(new mx.addon.module.Surround());
        this.Bg(new mx.addon.module.TotemParticle());
        this.Bg(new mx.addon.module.Velocity());
        this.Bg(new mx.addon.module.ViewModel());
        this.Bg(new mx.addon.module.XCarry());
        this.Bg(new mx.addon.module.Zoom());
        this.Bg(new CombatAssistant());
        this.Bg(new mx.addon.module.Kit());
        this.Bg(new mx.addon.module.AutoDupe());
        this.Bg(new mx.addon.module.AntiSlowFalling());
        this.Bg(new mx.addon.module.BedrockPhase());
        this.Bg(new mx.addon.module.LongJump());
        this.Bg(new mx.addon.module.PearlTracker());
        this.Bg(new AimBot());
        this.Bg(new TpChase());
        this.Bg(new mx.addon.module.AutoMace());
        this.Bg(new mx.addon.module.FlightHammer());
        this.Bg(new mx.addon.module.HighJump());
        this.Bg(new mx.addon.module.BowAssist());
        this.Bg(new mx.addon.module.BreedTips());
        this.Bg(new mx.addon.module.MaceDodge());
        this.Bg(new mx.addon.module.VoidMace());
        this.Bg(new mx.addon.module.VoidHammer());
        this.Bg(new mx.addon.module.MaceGodPlus());
        this.Bg(new mx.addon.module.MaceGodLala());
        this.Bg(new mx.addon.module.CrystalHammer());
        this.Bg(new mx.addon.module.MegaTP());
        this.Bg(new mx.addon.module.WindChargeSelf());
        this.Bg(new mx.addon.module.FriendClient());
        this.Bg(new mx.addon.module.EnemyClient());
        this.Bg(new mx.addon.module.Follower());
        this.Bg(new mx.addon.module.ClientsideSpear());
        this.Bg(new mx.addon.module.CrossbowSpam());
        this.Bg(new mx.addon.module.Sorter());
        this.Bg(new mx.addon.module.HudEditor());
        this.Bg(new mx.addon.module.Armor());
        this.Bg(new mx.addon.module.Totem());
        this.Bg(new mx.addon.module.Turtle());
        this.Bg(new mx.addon.module.PlayerInfo());
        this.Bg(new mx.addon.module.Radar());
        this.Bg(new mx.addon.module.Potions());
        this.Bg(new mx.addon.module.InGameHud());
        this.Bg(new mx.addon.module.TargetHud());
        this.Bg(new mx.addon.module.Hotbar());
        this.Bg(new mx.addon.module.WaterMark());
        this.Bg(new mx.addon.module.DynamicIsland());
        this.Bg(new mx.addon.module.PlayerDoll());
        this.Bg(new mx.addon.module.InventoryViewer());
        this.Bg(new mx.addon.module.AutoSign());
        this.KY.sort(Comparator.comparing(mx.addon.module.NamedObject::gR));
    }

    public mx.addon.module.Module Bh(String string) {
        for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var3.gR().equalsIgnoreCase(string)) {
                return var3;
            }
        }
        return null;
    }

    public void AZ(mx.addon.module.Module module, boolean enabled) {
    }

    private mx.addon.module.Module Be(String name) {
        for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var3.aX().equalsIgnoreCase(name) || var3.gR().equalsIgnoreCase(name)) {
                return var3;
            }
        }
        return null;
    }

    public ModuleManager() {
        this.KZ = new ArrayList();
        this.La = false;
        this.Lb = false;
        this.pc();
    }

    public void ok(int eventKey) {
        if (eventKey != -1 && eventKey != 0) {
            this.AW(eventKey, true);
        }
    }

    public void Bg(mx.addon.module.Module module) {
        this.KY.add(module);
    }

    private String Bd(int ticks) {
        int var2 = Math.max(0, ticks / 20);
        int var3 = var2 / 60;
        int var4 = var2 % 60;
        return String.format("%d:%02d", var3, var4);
    }

    public void AX(GuiGraphics drawContext) {
        boolean var2 = mx.addon.render.RenderUtils.eP() && !(Bh.screen instanceof mx.addon.gui.ClickGuiScreen);
        if (var2) {
            mx.addon.render.RenderUtils.eo(drawContext, 1.0F, mx.addon.module.HudEditor.rD.rM.P() * 0.3F);
        } else if (!(Bh.screen instanceof mx.addon.gui.ClickGuiScreen) && (mx.addon.module.ClickGui.lH() == null || mx.addon.module.ClickGui.lH().mD <= 0.001)) {
            mx.addon.render.RenderUtils.eq();
        }
        try {
            for (mx.addon.module.Module var4 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
                if (var4.bb()) {
                    try {
                        var4.D(drawContext, Bh.getTimer().getGameTimeDeltaPartialTick(true));
                    } catch (Exception var11) {
                        var11.printStackTrace();
                        if (ClientSetting.Xp.debugException.u()) {
                            CommandManager.bm("§4An error has occurred (" + var4.gR() + " [onRender2D]) Message: [" + var11.getMessage() + "]");
                        }
                    }
                }
            }
            try {
                MxAddon.e.b(RenderHudEvent.a(drawContext, Bh.getTimer().getGameTimeDeltaPartialTick(true)));
            } catch (Exception var10) {
                var10.printStackTrace();
                if (ClientSetting.Xp.debugException.u()) {
                    CommandManager.bm("§4An error has occurred (Render3DEvent) Message: [" + var10.getMessage() + "]");
                }
            }
            this.Ba(drawContext);
        } finally {
            if (var2) {
                mx.addon.render.RenderUtils.ep();
            }
        }
    }

    private void AW(int key, boolean isPressed) {
        for (mx.addon.module.Module var4 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            mx.addon.setting.KeybindSetting var5 = var4.ba();
            if (var5.m() == key) {
                if (isPressed && Bh.screen == null) {
                    var4.bd();
                    var5.l = true;
                } else if (!isPressed && var5.r() && var5.l) {
                    var4.bd();
                    var5.l = false;
                }
            }
            for (mx.addon.setting.Setting var7 : (java.lang.Iterable<mx.addon.setting.Setting>) (var4.bF())) {
                if (var7 instanceof mx.addon.setting.HoldKeybindSetting var8) {
                    if (var8.m() == key) {
                        if (isPressed) {
                            if (Bh.screen == null) {
                                var8.q(true);
                                if (var4.bb()) {
                                    var8.M(true);
                                    var4.bl();
                                } else {
                                    var8.M(false);
                                }
                            }
                        } else {
                            var8.q(false);
                            if (var8.L()) {
                                var4.bk();
                                var8.M(false);
                            }
                        }
                    }
                } else {
                    mx.addon.setting.KeybindSetting var9;
                    if (var7 instanceof mx.addon.setting.KeybindSetting && (var9 = (mx.addon.setting.KeybindSetting) var7).m() == key) {
                        var9.q(isPressed);
                    }
                }
            }
        }
    }

    public void bt() {
        for (mx.addon.module.Module var2 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var2.bb()) {
                var2.bt();
            }
        }
    }

    public void bs() {
        for (mx.addon.module.Module var2 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var2.bb()) {
                var2.bs();
            }
        }
    }

    public ArrayList AU() {
        ArrayList var1 = new ArrayList();
        for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (this.KY)) {
            if (var3 != null && !var3.aT()) {
                var1.add(var3);
            }
        }
        return var1;
    }

    private void Bc(GuiGraphics ctx) {
    }

    private void Ba(GuiGraphics ctx) {
        this.KZ.clear();
    }

    private static Object Bi(char var0) {
        return ((Object[]) Lc)[var0];
    }
}
