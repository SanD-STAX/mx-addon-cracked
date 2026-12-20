/*
 * [去混淆] 原类: a.a.a.a.b.a.t
 * [去混淆] 新类: mx.addon.math.EasingFunction
 * [去混淆] 角色: 手工语义命名
 * [重构] 常量顺序 = 实测 ordinal/values() 顺序（Linear..Bounce）
 * [重构] 各常量委托给原 ProGuard 抽出的兄弟实现类 EasingCurve01..22
 */
package mx.addon.math;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum EasingFunction {

    Linear { @Override public double f(double var1) { return new EasingCurve09().f(var1); } },
    SineOut { @Override public double f(double var1) { return new EasingCurve22().f(var1); } },
    SineInOut { @Override public double f(double var1) { return new EasingCurve10().f(var1); } },
    CubicIn { @Override public double f(double var1) { return new EasingCurve08().f(var1); } },
    CubicOut { @Override public double f(double var1) { return new EasingCurve04().f(var1); } },
    CubicInOut { @Override public double f(double var1) { return new EasingCurve03().f(var1); } },
    QuadIn { @Override public double f(double var1) { return new EasingCurve21().f(var1); } },
    QuadOut { @Override public double f(double var1) { return new EasingCurve05().f(var1); } },
    QuadInOut { @Override public double f(double var1) { return new EasingCurve13().f(var1); } },
    QuartIn { @Override public double f(double var1) { return new EasingCurve14().f(var1); } },
    QuartOut { @Override public double f(double var1) { return new EasingCurve17().f(var1); } },
    QuartInOut { @Override public double f(double var1) { return new EasingCurve15().f(var1); } },
    QuintIn { @Override public double f(double var1) { return new EasingCurve01().f(var1); } },
    QuintOut { @Override public double f(double var1) { return new EasingCurve06().f(var1); } },
    QuintInOut { @Override public double f(double var1) { return new EasingCurve02().f(var1); } },
    CircIn { @Override public double f(double var1) { return new EasingCurve11().f(var1); } },
    CircOut { @Override public double f(double var1) { return new EasingCurve18().f(var1); } },
    CircInOut { @Override public double f(double var1) { return new EasingCurve07().f(var1); } },
    Expo { @Override public double f(double var1) { return new EasingCurve16().f(var1); } },
    BackOut { @Override public double f(double var1) { return new EasingCurve19().f(var1); } },
    BackInOut { @Override public double f(double var1) { return new EasingCurve20().f(var1); } },
    Bounce { @Override public double f(double var1) { return new EasingCurve12().f(var1); } };

    private static EasingFunction[] hi;

    public static boolean $skidonion$884056730;

    static {
        NativeLoader.___(225, EasingFunction.class);
        NativeRegistration.___225_00(EasingFunction.class);
    }

    public abstract double f(double var1);

    private static native Object av(char var0);
}
