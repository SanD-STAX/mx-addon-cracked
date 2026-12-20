/*
 * [去混淆] 原类: a.a.a.b.a.a.b.O
 * [去混淆] 新类: mx.addon.module.NoSound
 * [去混淆] 真实模块名: NoSound
 * [去混淆] 角色: Misc 分类模块类（真实模块名: NoSound）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.util.ArrayList;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NoSound extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting explode;

    private final mx.addon.setting.BooleanSetting armorEquip = this.bA(new mx.addon.setting.BooleanSetting((String) "ArmorEquip", true));

    private final mx.addon.setting.BooleanSetting throwSetting;

    private final mx.addon.setting.BooleanSetting teleport;

    private final mx.addon.setting.BooleanSetting attack;

    private final mx.addon.setting.BooleanSetting potion;

    private final mx.addon.setting.BooleanSetting elytra;

    public static NoSound UI;

    static ArrayList UH;

    public static boolean $skidonion$1715066124;

    @EventSubscribe
    public void zi(mx.addon.event.SoundPlayEvent event) {
        if (this.armorEquip.u()) {
            for (SoundEvent var3 : (java.lang.Iterable<SoundEvent>) (UH)) {
                if (event.ad.getLocation() == var3.getLocation()) {
                    event.p();
                    return;
                }
            }
        }
        if (!this.explode.u() || event.ad.getLocation() != SoundEvents.GENERIC_EXPLODE.value().getLocation() && event.ad.getLocation() != SoundEvents.DRAGON_FIREBALL_EXPLODE.getLocation()) {
            if (this.attack.u() && (event.ad.getLocation() == SoundEvents.PLAYER_ATTACK_WEAK.getLocation() || event.ad.getLocation() == SoundEvents.PLAYER_ATTACK_KNOCKBACK.getLocation() || event.ad.getLocation() == SoundEvents.PLAYER_ATTACK_STRONG.getLocation())) {
                event.p();
            }
            if (this.teleport.u() && event.ad.getLocation() == SoundEvents.PLAYER_TELEPORT.getLocation()) {
                event.p();
            }
            if (this.potion.u() && event.ad.getLocation() == SoundEvents.SPLASH_POTION_BREAK.getLocation()) {
                event.p();
            }
            if (this.elytra.u() && event.ad.getLocation() == SoundEvents.ELYTRA_FLYING.getLocation()) {
                event.p();
            }
            if (this.throwSetting.u() && (event.ad.getLocation() == SoundEvents.ENDER_PEARL_THROW.getLocation() || event.ad.getLocation() == SoundEvents.EGG_THROW.getLocation() || event.ad.getLocation() == SoundEvents.EXPERIENCE_BOTTLE_THROW.getLocation() || event.ad.getLocation() == SoundEvents.SNOWBALL_THROW.getLocation() || event.ad.getLocation() == SoundEvents.SPLASH_POTION_THROW.getLocation())) {
                event.p();
            }
        } else {
            event.p();
        }
    }

    static {
        NativeLoader.___(434, NoSound.class);
        NativeRegistration.___434_10(NoSound.class);
    }

    public NoSound() {
        super((String) "NoSound", mx.addon.module.Category.Misc);
        this.explode = this.bA(new mx.addon.setting.BooleanSetting((String) "Explode", true));
        this.attack = this.bA(new mx.addon.setting.BooleanSetting((String) "Attack", true));
        this.teleport = this.bA(new mx.addon.setting.BooleanSetting((String) "Teleport", true));
        this.throwSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Throw", true));
        this.potion = this.bA(new mx.addon.setting.BooleanSetting((String) "Potion", true));
        this.elytra = this.bA(new mx.addon.setting.BooleanSetting((String) "Elytra", true));
        this.aU((String) "去除声音");
        UI = this;
    }

    private static native Object a(char var0);
}
