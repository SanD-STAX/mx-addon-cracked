/*
 * [去混淆] 原类: a.a.a.a.b.a.H
 * [去混淆] 新类: mx.addon.math.LineSegment
 * [去混淆] 运行语义名: LineSegment（helper；依据: holds start/end Vec3 segment (Q/R, X()/Y())）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class LineSegment {

    private final Vec3 Q;

    private final Vec3 R;

    static {
        NativeLoader.___(402, LineSegment.class);
        NativeRegistration.___402_00(LineSegment.class);
    }

    public Vec3 X() {
        return this.Q;
    }

    public LineSegment(Vec3 start, Vec3 end) {
        this.Q = start;
        this.R = end;
    }

    public Vec3 Y() {
        return this.R;
    }
}
