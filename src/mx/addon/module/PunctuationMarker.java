/*
 * [去混淆] 原类: a.a.a.b.a.a.b.g
 * [去混淆] 新类: mx.addon.module.PunctuationMarker
 * [去混淆] 运行语义名: PunctuationMarker（module；依据: Punctuation tracked marker: name, BlockPos, Color, CooldownTimer）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.awt.Color;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class PunctuationMarker {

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
        NativeLoader.___(99, PunctuationMarker.class);
        NativeRegistration.___99_60(PunctuationMarker.class);
    }

    @Override
    public final native String toString();

    public PunctuationMarker(String name, BlockPos pos, Color color, mx.addon.math.CooldownTimer timer) {
        this.l = name;
        this.m = pos;
        this.n = color;
        this.h = timer;
    }
}
