/*
 * [去混淆] 原类: a.a.a.b.a.a.b.q
 * [去混淆] 新类: mx.addon.module.EnemyAlert
 * [去混淆] 真实模块名: EnemyAlert
 * [去混淆] 角色: Misc 分类模块类（真实模块名: EnemyAlert）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.client.player.AbstractClientPlayer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EnemyAlert extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting doubleDing;

    private final mx.addon.setting.BooleanSetting ignoreNaked;

    private final Set zY;

    private final Set zZ;

    private final mx.addon.setting.DoubleSetting pitch;

    private final mx.addon.setting.BooleanSetting distance;

    private final mx.addon.setting.BooleanSetting chat;

    private final mx.addon.setting.ColorSetting prefixColor1;

    public static EnemyAlert zN;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.EnumSetting sound = this.bB(new mx.addon.setting.EnumSetting((String) "Sound", EnemyAlertSound.Bell)).ap((String) "提示音");

    private final mx.addon.setting.StringSetting prefix;

    private final mx.addon.setting.DoubleSetting stack;

    private final mx.addon.setting.DoubleSetting volume = this.bz(new mx.addon.setting.DoubleSetting((String) "Volume", 2.0, 0.0, 10.0, 0.1)).Z((String) "音量");

    private final mx.addon.setting.BooleanSetting ignoreFriends;

    public static boolean $skidonion$510839626;

    private native boolean iS(Player player);

    static {
        NativeLoader.___(199, EnemyAlert.class);
        NativeRegistration.___199_10(EnemyAlert.class);
    }

    private native void tw(SoundEvent event, float volume, float pitch);

    private native void tv();

    private native void tu(Player player);

    @Override
    public void am() {
        if (!bG() && Bh.level != null) {
            this.zZ.clear();
            double var1 = this.range.O();
            double var3 = var1 * var1;
            for (Entity var6 : Bh.level.entitiesForRendering()) {
                if (var6 instanceof AbstractClientPlayer var7 && var7 != Bh.player && var7.isAlive() && !var7.isSpectator() && (!this.ignoreFriends.u() || !MxAddon.p.au(var7)) && (!this.ignoreNaked.u() || !this.iS(var7)) && !(Bh.player.distanceToSqr(var7) > var3)) {
                    UUID var8 = var7.getUUID();
                    this.zZ.add(var8);
                    if (!this.zY.contains(var8)) {
                        this.zY.add(var8);
                        this.tu(var7);
                    }
                }
            }
            this.zY.retainAll(this.zZ);
        }
    }

    public EnemyAlert() {
        super((String) "EnemyAlert", mx.addon.module.Category.Misc);
        this.stack = this.bz(new mx.addon.setting.DoubleSetting((String) "Stack", 3.0, 1.0, 10.0, 1.0)).Z((String) "叠音次数");
        this.pitch = this.bz(new mx.addon.setting.DoubleSetting((String) "Pitch", 1.0, 0.5, 2.0, 0.05)).Z((String) "音调");
        this.chat = this.bA(new mx.addon.setting.BooleanSetting((String) "Chat", true)).D((String) "聊天栏播报");
        this.distance = this.bA(new mx.addon.setting.BooleanSetting((String) "Distance", true)).D((String) "显示距离");
        this.prefix = this.bx(new mx.addon.setting.StringSetting((String) "Prefix", (String) "[敌人] ")).ah((String) "前缀文字");
        this.prefixColor1 = this.by(new mx.addon.setting.ColorSetting((String) "PrefixColor1", new Color(255, 165, 0))).h((String) "前缀颜色");
        this.ignoreFriends = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreFriends", true)).D((String) "忽略好友");
        this.ignoreNaked = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreNaked", false)).D((String) "排除裸体");
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 64.0, 1.0, 256.0, 1.0)).X((String) "m").Z((String) "检测距离");
        this.doubleDing = this.bA(new mx.addon.setting.BooleanSetting((String) "DoubleDing", true, () -> this.sound.aq(EnemyAlertSound.Bell) || this.sound.aq(EnemyAlertSound.Chime) || this.sound.aq(EnemyAlertSound.Pling))).D((String) "双音叮");
        this.zY = new HashSet();
        this.zZ = new HashSet();
        this.aU((String) "敌人播报");
        zN = this;
    }

    @Override
    public void v() {
        this.zY.clear();
        this.zZ.clear();
    }

    private native String tt();

    @Override
    public void z() {
        this.zY.clear();
        this.zZ.clear();
    }

    private static native Object tx(char var0);
}
