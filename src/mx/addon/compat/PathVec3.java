/*
 * [去混淆] 原类: a.a.a.a.b.h.e
 * [去混淆] 新类: mx.addon.compat.PathVec3
 * [去混淆] 运行语义名: PathVec3（compat；依据: path position x/y/z with distance/add/sub and Vec3 conversion）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import net.minecraft.world.phys.Vec3;

public class PathVec3 {

    private final double u;

    private final double v;

    private final double t;

    public double A() {
        return this.u;
    }

    @Override
    public String toString() {
        return "[" + this.t + ";" + this.u + ";" + this.v + "]";
    }

    public double z() {
        return this.t;
    }

    public PathVec3 x(PathVec3 v) {
        return this.u(v.z(), v.A(), v.B());
    }

    public PathVec3(double x, double y, double z) {
        this.t = x;
        this.u = y;
        this.v = z;
    }

    public double B() {
        return this.v;
    }

    public double w(PathVec3 v) {
        return Math.pow(v.t - this.t, 2.0) + Math.pow(v.u - this.u, 2.0) + Math.pow(v.v - this.v, 2.0);
    }

    public PathVec3 u(double x, double y, double z) {
        return new PathVec3(this.t + x, this.u + y, this.v + z);
    }

    public Vec3 y() {
        return new Vec3(this.t, this.u, this.v);
    }

    public PathVec3 v() {
        return new PathVec3(Math.floor(this.t), Math.floor(this.u), Math.floor(this.v));
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof PathVec3 other)) {
            return false;
        }
        return this.t == other.t && this.u == other.u && this.v == other.v;
    }
}
