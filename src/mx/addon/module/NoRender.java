/*
 * [去混淆] 原类: a.a.a.b.a.a.f.A
 * [去混淆] 新类: mx.addon.module.NoRender
 * [去混淆] 真实模块名: NoRender
 * [去混淆] 角色: Render 分类模块类（真实模块名: NoRender）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ThrownEgg;
import net.minecraft.world.entity.projectile.ThrownExperienceBottle;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.particle.MobAppearanceParticle;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.particle.FireworkParticles.OverlayParticle;
import net.minecraft.client.particle.FireworkParticles.Starter;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoRender extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting waterOverlay;

    public final mx.addon.setting.BooleanSetting arrows;

    public final mx.addon.setting.BooleanSetting fireworks;

    public final mx.addon.setting.BooleanSetting campFire;

    public final mx.addon.setting.BooleanSetting setting2DItem;

    public final mx.addon.setting.BooleanSetting armorGlint;

    public final mx.addon.setting.BooleanSetting blindness;

    public final mx.addon.setting.BooleanSetting hurtCam;

    public final mx.addon.setting.BooleanSetting renderSidesOfItems;

    public final mx.addon.setting.BooleanSetting xp;

    public final mx.addon.setting.BooleanSetting explosions;

    public final mx.addon.setting.BooleanSetting invisible;

    public final mx.addon.setting.BooleanSetting guardian;

    public final mx.addon.setting.BooleanSetting castShadow;

    public final mx.addon.setting.BooleanSetting portal;

    public final mx.addon.setting.BooleanSetting potionsIcon;

    public final mx.addon.setting.BooleanSetting fog;

    public final mx.addon.setting.BooleanSetting darkness;

    public final mx.addon.setting.BooleanSetting lightsUpdate;

    public final mx.addon.setting.BooleanSetting dQ;

    public final mx.addon.setting.BooleanSetting entityFire;

    public final mx.addon.setting.BooleanSetting effect;

    public final mx.addon.setting.BooleanSetting blockOverlay;

    public final mx.addon.setting.BooleanSetting nausea;

    public final mx.addon.setting.BooleanSetting playerCollision;

    public final mx.addon.setting.BooleanSetting title;

    public final mx.addon.setting.BooleanSetting su;

    public final mx.addon.setting.BooleanSetting vt;

    public static NoRender Nb;

    public final mx.addon.setting.BooleanSetting weather;

    public final mx.addon.setting.BooleanSetting fireOverlay;

    public final mx.addon.setting.BooleanSetting eggs;

    public final mx.addon.setting.BooleanSetting noTick = this.bA(new mx.addon.setting.BooleanSetting((String) "NoTick", false)).D((String) "无更新");

    public final mx.addon.setting.BooleanSetting armorTrim;

    public final mx.addon.setting.BooleanSetting pumpkin;

    public final mx.addon.setting.BooleanSetting guiToast;

    public final mx.addon.setting.BooleanSetting armorParts;

    public static boolean $skidonion$718375951;

    static {
        NativeLoader.___(336, NoRender.class);
        NativeRegistration.___336_00(NoRender.class);
    }

    @EventSubscribe
    public void CR(mx.addon.event.EntityRenderEvent event) {
        this.CS(event.h(), event);
    }

    private void CS(Entity entity, mx.addon.event.Event event) {
        if (entity instanceof ThrownPotion && this.su.u()) {
            event.p();
        } else if (entity instanceof ThrownExperienceBottle && this.xp.u()) {
            event.p();
        } else if (entity instanceof Arrow && this.arrows.u()) {
            event.p();
        } else if (entity instanceof ThrownEgg && this.eggs.u()) {
            event.p();
        } else if (entity instanceof ItemEntity && this.vt.u()) {
            event.p();
        }
    }

    public NoRender() {
        super((String) "NoRender", (String) "Disables all overlays and potion effects.", mx.addon.module.Category.Render);
        this.setting2DItem = this.bA(new mx.addon.setting.BooleanSetting((String) "2DItem", false).B());
        this.castShadow = this.bA(new mx.addon.setting.BooleanSetting((String) "CastShadow", true, this.setting2DItem::y));
        this.renderSidesOfItems = this.bA(new mx.addon.setting.BooleanSetting((String) "RenderSidesOfItems", false, this.setting2DItem::y));
        this.potionsIcon = this.bA(new mx.addon.setting.BooleanSetting((String) "PotionsIcon", false));
        this.weather = this.bA(new mx.addon.setting.BooleanSetting((String) "Weather", true));
        this.invisible = this.bA(new mx.addon.setting.BooleanSetting((String) "Invisible", false));
        this.lightsUpdate = this.bA(new mx.addon.setting.BooleanSetting((String) "LightsUpdate", false));
        this.su = this.bA(new mx.addon.setting.BooleanSetting((String) "Potions", true));
        this.xp = this.bA(new mx.addon.setting.BooleanSetting((String) "XP", true));
        this.arrows = this.bA(new mx.addon.setting.BooleanSetting((String) "Arrows", false));
        this.eggs = this.bA(new mx.addon.setting.BooleanSetting((String) "Eggs", false));
        this.vt = this.bA(new mx.addon.setting.BooleanSetting((String) "Items", false));
        this.armorParts = this.bA(new mx.addon.setting.BooleanSetting((String) "ArmorParts", false));
        this.armorTrim = this.bA(new mx.addon.setting.BooleanSetting((String) "ArmorTrim", false));
        this.armorGlint = this.bA(new mx.addon.setting.BooleanSetting((String) "ArmorGlint", false));
        this.hurtCam = this.bA(new mx.addon.setting.BooleanSetting((String) "HurtCam", true));
        this.fireOverlay = this.bA(new mx.addon.setting.BooleanSetting((String) "FireOverlay", true));
        this.waterOverlay = this.bA(new mx.addon.setting.BooleanSetting((String) "WaterOverlay", true));
        this.blockOverlay = this.bA(new mx.addon.setting.BooleanSetting((String) "BlockOverlay", true));
        this.pumpkin = this.bA(new mx.addon.setting.BooleanSetting((String) "Pumpkin", false)).D((String) "南瓜头");
        this.portal = this.bA(new mx.addon.setting.BooleanSetting((String) "Portal", true));
        this.dQ = this.bA(new mx.addon.setting.BooleanSetting((String) "Totem", true));
        this.nausea = this.bA(new mx.addon.setting.BooleanSetting((String) "Nausea", true));
        this.blindness = this.bA(new mx.addon.setting.BooleanSetting((String) "Blindness", true));
        this.fog = this.bA(new mx.addon.setting.BooleanSetting((String) "Fog", false));
        this.darkness = this.bA(new mx.addon.setting.BooleanSetting((String) "Darkness", true));
        this.entityFire = this.bA(new mx.addon.setting.BooleanSetting((String) "EntityFire", true));
        this.title = this.bA(new mx.addon.setting.BooleanSetting((String) "Title", false));
        this.playerCollision = this.bA(new mx.addon.setting.BooleanSetting((String) "PlayerCollision", true));
        this.effect = this.bA(new mx.addon.setting.BooleanSetting((String) "Effect", true));
        this.guardian = this.bA(new mx.addon.setting.BooleanSetting((String) "Guardian", false));
        this.explosions = this.bA(new mx.addon.setting.BooleanSetting((String) "Explosions", true));
        this.campFire = this.bA(new mx.addon.setting.BooleanSetting((String) "CampFire", false));
        this.fireworks = this.bA(new mx.addon.setting.BooleanSetting((String) "Fireworks", false));
        this.guiToast = this.bA(new mx.addon.setting.BooleanSetting((String) "GuiToast", false));
        this.aU((String) "禁用渲染");
        Nb = this;
    }

    @EventSubscribe
    public void t(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundSetTitleTextPacket && this.title.u()) {
            event.r(true);
        }
    }

    @EventSubscribe
    public void CQ(mx.addon.event.EntityTickEvent event) {
        if (this.noTick.u()) {
            this.CS(event.h(), event);
        }
    }

    @EventSubscribe
    public void CT(mx.addon.event.ParticleAddEvent event) {
        if (this.guardian.u() && event.F instanceof MobAppearanceParticle) {
            event.p();
        } else if (this.explosions.u() && event.F instanceof HugeExplosionParticle) {
            event.p();
        } else if (this.campFire.u() && event.F instanceof CampfireSmokeParticle) {
            event.p();
        } else if (!this.fireworks.u() || !(event.F instanceof Starter) && !(event.F instanceof OverlayParticle)) {
            if (this.effect.u() && event.F instanceof SpellParticle) {
                event.p();
            }
        } else {
            event.p();
        }
    }

    private static native Object CU(char var0);
}
