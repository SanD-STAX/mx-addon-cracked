/*
 * [去混淆] 原类: a.a.a.b.a.a.b.t
 * [去混淆] 新类: mx.addon.module.AlienPunctuationMarker
 * [去混淆] 运行语义名: AlienPunctuationMarker（module；依据: AlienPunctuation tracked marker: name, BlockPos, Color, CooldownTimer）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.awt.Color;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AlienPunctuationMarker {

    public final BlockPos m;

    public final String l;

    public final mx.addon.math.CooldownTimer h;

    public final Color n;

    @Override
    public final native boolean equals(Object o);

    @Override
    public final native int hashCode();

    public native Color o();

    public native BlockPos n();

    public native String m();

    public native mx.addon.math.CooldownTimer i();

    static {
        NativeLoader.___(227, AlienPunctuationMarker.class);
        NativeRegistration.___227_60(AlienPunctuationMarker.class);
    }

    @Override
    public final native String toString();

    public AlienPunctuationMarker(String name, BlockPos pos, Color color, mx.addon.math.CooldownTimer timer) {
        this.l = name;
        this.m = pos;
        this.n = color;
        this.h = timer;
    }
}
