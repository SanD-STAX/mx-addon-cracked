/*
 * [去混淆] 原类: a.a.a.b.a.a.c.d
 * [去混淆] 新类: mx.addon.module.AntiEffects
 * [去混淆] 真实模块名: AntiEffects
 * [去混淆] 角色: Player 分类模块类（真实模块名: AntiEffects）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AntiEffects extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting bi = this.bA(new mx.addon.setting.BooleanSetting((String) "Levitation", true));

    public final mx.addon.setting.BooleanSetting bj = this.bA(new mx.addon.setting.BooleanSetting((String) "SlowFalling", true));

    public static AntiEffects bh;

    public static boolean $skidonion$996452429;

    public AntiEffects() {
        super((String) "AntiEffects", mx.addon.module.Category.Player);
        this.aU((String) "反效果");
        bh = this;
    }

    static {
        NativeLoader.___(33, AntiEffects.class);
        NativeRegistration.___33_10(AntiEffects.class);
    }

    private static native Object a(char var0);
}
