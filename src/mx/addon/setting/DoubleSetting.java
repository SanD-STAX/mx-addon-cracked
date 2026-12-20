/*
 * [去混淆] 原类: a.a.a.b.a.b.b.f
 * [去混淆] 新类: mx.addon.setting.DoubleSetting
 * [去混淆] 角色: DoubleSetting - 浮点滑条/数值设置（min/max/step）
 */
package mx.addon.setting;

import java.util.function.BooleanSupplier;
public class DoubleSetting extends mx.addon.setting.Setting {

    private boolean u;

    private final double C;

    private double D;

    private Runnable t;

    private final double z;

    private final double A;

    private final double B;

    private String E;

    static Object F;

    static {
        // [deobfuscated] recovered string pool (1 entries)
      F = new Object[] { "" };

    }

    public DoubleSetting Y(Runnable task) {
        this.t = task;
        this.u = true;
        return this;
    }

    public DoubleSetting(String name, double value, double min, double max, double increment) {
        super(name);
        this.E = "";
        this.t = null;
        this.u = false;
        this.D = value;
        this.z = value;
        this.A = min;
        this.B = max;
        this.C = increment;
    }

    public void R(double value) {
        this.D = this.U() < 0.0 ? value : Math.round(value / this.U()) * this.U();
        if (this.u) {
            this.t.run();
        }
    }

    public double U() {
        return this.C;
    }

    public DoubleSetting(String name, double value, double min, double max, BooleanSupplier visibilityIn) {
        this(name, value, min, max, 0.1, visibilityIn);
    }

    public DoubleSetting(String name, double value, double min, double max, double increment, BooleanSupplier visibilityIn) {
        super(name, visibilityIn);
        this.E = "";
        this.t = null;
        this.u = false;
        this.D = value;
        this.z = value;
        this.A = min;
        this.B = max;
        this.C = increment;
    }

    public double S() {
        return this.A;
    }

    public DoubleSetting X(String suffix) {
        this.E = suffix;
        return this;
    }

    public DoubleSetting(String name, int value, int min, int max) {
        this(name, value, min, max, 1.0);
    }

    public DoubleSetting(String name, int value, int min, int max, BooleanSupplier visibilityIn) {
        this(name, value, min, max, 1.0, visibilityIn);
    }

    public DoubleSetting Z(String chinese) {
        super.l(chinese);
        return this;
    }

    public String W() {
        return this.E;
    }

    public int Q() {
        return (int) this.D;
    }

    public double N() {
        return this.z;
    }

    public float P() {
        return (float) this.D;
    }

    public double O() {
        return this.D;
    }

    public DoubleSetting(String name, double value, double min, double max) {
        this(name, value, min, max, 0.1);
    }

    public double V() {
        return this.T() - this.S();
    }

    public double T() {
        return this.B;
    }

    private static Object aa(char var0) {
        return ((Object[]) F)[var0];
    }
}
