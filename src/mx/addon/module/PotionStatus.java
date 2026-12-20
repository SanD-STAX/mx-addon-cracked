/*
 * [去混淆] 原类: a.a.a.b.a.a.e.n
 * [去混淆] 新类: mx.addon.module.PotionStatus
 * [去混淆] 运行语义名: PotionStatus（module；依据: Potions entry: MobEffectInstance derived fields）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.awt.Color;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PotionStatus {

    public float f;

    public String e;

    public float i;

    public Color c = Color.WHITE;

    public float n;

    public MobEffectInstance a;

    public boolean l;

    private static int q;

    public long m;

    public float g;

    public float h;

    public int p;

    public float o;

    public float j;

    public MobEffect b;

    public String d = (String) "";

    public int k;

    public static boolean $skidonion$581802439;

    public long a() {
        return System.currentTimeMillis() - this.m;
    }

    static {
        NativeLoader.___(338, PotionStatus.class);
        NativeRegistration.___338_10(PotionStatus.class);
    }

    public PotionStatus(MobEffectInstance instance) {
        this.e = (String) "";
        this.a = instance;
        this.b = (MobEffect) instance.getEffect().value();
        this.c = mx.addon.module.Potions.as(instance);
        this.k = instance.getDuration();
        this.p = q++;
        this.m = System.currentTimeMillis();
        this.n = 0.0F;
        this.o = 1.0F;
        this.h = 0.0F;
        this.i = 1.0F;
    }

    private static native Object b(char var0);
}
