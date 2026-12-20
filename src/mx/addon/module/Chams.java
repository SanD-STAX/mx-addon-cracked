/*
 * [去混淆] 原类: a.a.a.b.a.a.f.m
 * [去混淆] 新类: mx.addon.module.Chams
 * [去混淆] 真实模块名: Chams
 * [去混淆] 角色: Render 分类模块类（真实模块名: Chams）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.npc.WanderingTrader;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Chams extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting slimes;

    private final mx.addon.setting.BooleanSetting players;

    public final mx.addon.setting.BooleanSetting tQ;

    public int ue;

    private final mx.addon.setting.BooleanSetting villagers;

    public final mx.addon.setting.ColorSetting iq;

    public final mx.addon.setting.DoubleSetting tM;

    public final mx.addon.setting.ColorSetting hand;

    public final mx.addon.setting.ColorSetting tO;

    public final mx.addon.setting.DoubleSetting aY;

    public final mx.addon.setting.ColorSetting tJ;

    public final mx.addon.setting.BooleanSetting tH;

    private final mx.addon.setting.BooleanSetting animals;

    public final mx.addon.setting.ColorSetting tK;

    public final mx.addon.setting.DoubleSetting tV;

    public final mx.addon.setting.ColorSetting tL;

    public final mx.addon.setting.DoubleSetting tT;

    public final mx.addon.setting.BooleanSetting tR;

    public final mx.addon.setting.ColorSetting tN;

    public final mx.addon.setting.BooleanSetting tI;

    public final mx.addon.setting.DoubleSetting sz;

    public final mx.addon.setting.BooleanSetting tG;

    public static Chams tE;

    public final mx.addon.setting.DoubleSetting tU;

    public final mx.addon.setting.BooleanSetting tP;

    public final mx.addon.setting.BooleanSetting tF = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystal", true).B());

    public final mx.addon.setting.DoubleSetting tS;

    public final mx.addon.setting.BooleanSetting throughWall;

    private final mx.addon.setting.BooleanSetting crystals;

    private final mx.addon.setting.BooleanSetting mobs;

    public static boolean $skidonion$205967126;

    static {
        NativeLoader.___(162, Chams.class);
        NativeRegistration.___162_10(Chams.class);
    }

    @EventSubscribe(c = Integer.MIN_VALUE)
    public void or(mx.addon.event.WorldRenderEvent event) {
        if (this.hand.f) {
            Color var2 = this.hand.a();
            RenderSystem.setShaderColor(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, var2.getAlpha() / 255.0F);
        }
    }

    public Chams() {
        super((String) "Chams", mx.addon.module.Category.Render);
        this.tG = this.bA(new mx.addon.setting.BooleanSetting((String) "Custom", false, this.tF::y).B());
        this.tH = this.bA(new mx.addon.setting.BooleanSetting((String) "Depth", false, () -> this.tF.y() && this.tG.y()));
        this.tI = this.bA(new mx.addon.setting.BooleanSetting((String) "ChamsTexture", true, () -> this.tF.y() && this.tG.y()));
        this.iq = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 255, 255, 100), () -> this.tF.y() && this.tG.y()).f(false));
        this.tJ = this.by(new mx.addon.setting.ColorSetting((String) "Line", new Color(255, 255, 255, 100), () -> this.tF.y() && this.tG.y()).f(false));
        this.tK = this.by(new mx.addon.setting.ColorSetting((String) "Core", new Color(255, 255, 255, 255), this.tF::y).f(true));
        this.tL = this.by(new mx.addon.setting.ColorSetting((String) "CoreLine", new Color(255, 255, 255, 100), this.tF::y).f(false));
        this.tM = this.bz(new mx.addon.setting.DoubleSetting((String) "CoreScale", 1.0, 0.0, 2.0, 0.1, this.tF::y));
        this.tN = this.by(new mx.addon.setting.ColorSetting((String) "OuterFrame", new Color(255, 255, 255, 255), this.tF::y).f(true));
        this.tO = this.by(new mx.addon.setting.ColorSetting((String) "InnerFrame", new Color(255, 255, 255, 255), this.tF::y).f(true));
        this.tP = this.bA(new mx.addon.setting.BooleanSetting((String) "Glint", true, this.tF::y));
        this.tQ = this.bA(new mx.addon.setting.BooleanSetting((String) "Texture", true, this.tF::y));
        this.tR = this.bA(new mx.addon.setting.BooleanSetting((String) "SpinSync", false, this.tF::y));
        this.aY = this.bz(new mx.addon.setting.DoubleSetting((String) "Scale", 1.0, 0.0, 3.0, 0.01, this.tF::y));
        this.tS = this.bz(new mx.addon.setting.DoubleSetting((String) "SpinSpeed", 1.0, 0.0, 3.0, 0.01, this.tF::y));
        this.tT = this.bz(new mx.addon.setting.DoubleSetting((String) "BounceHeight", 1.0, 0.0, 3.0, 0.01, this.tF::y));
        this.tU = this.bz(new mx.addon.setting.DoubleSetting((String) "BounceSpeed", 1.0, 0.0, 3.0, 0.01, this.tF::y));
        this.tV = this.bz(new mx.addon.setting.DoubleSetting((String) "YOffset", 0.0, -1.0, 1.0, 0.01, this.tF::y));
        this.sz = this.bz(new mx.addon.setting.DoubleSetting((String) "Width", 1.0, 0.0, 3.0, 0.1, () -> this.tF.y() && this.tG.y()));
        this.throughWall = this.bA(new mx.addon.setting.BooleanSetting((String) "ThroughWall", false).B());
        this.crystals = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystals", true, this.throughWall::y));
        this.players = this.bA(new mx.addon.setting.BooleanSetting((String) "Players", true, this.throughWall::y));
        this.mobs = this.bA(new mx.addon.setting.BooleanSetting((String) "Mobs", true, this.throughWall::y));
        this.animals = this.bA(new mx.addon.setting.BooleanSetting((String) "Animals", true, this.throughWall::y));
        this.villagers = this.bA(new mx.addon.setting.BooleanSetting((String) "Villagers", true, this.throughWall::y));
        this.slimes = this.bA(new mx.addon.setting.BooleanSetting((String) "Slimes", true, this.throughWall::y));
        this.hand = this.by(new mx.addon.setting.ColorSetting((String) "Hand", -1).f(true));
        this.aU((String) "模型上色");
        tE = this;
    }

    public boolean pA() {
        return this.bb() && this.tF.u();
    }

    public boolean pB(Entity entity) {
        if (entity instanceof EndCrystal) {
            return this.crystals.u();
        } else if (entity instanceof Slime) {
            return this.slimes.u();
        } else if (entity instanceof Player) {
            return this.players.u();
        } else if (entity instanceof Villager || entity instanceof WanderingTrader) {
            return this.villagers.u();
        } else if (entity instanceof Animal) {
            return this.animals.u();
        } else {
            return entity instanceof Mob ? this.mobs.u() : false;
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.ue++;
    }

    private static native Object pC(char var0);
}
