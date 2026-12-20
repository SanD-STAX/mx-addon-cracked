/*
 * [去混淆] 原类: a.a.a.a.b.a.w
 * [去混淆] 新类: mx.addon.math.InterpolationUtils
 * [去混淆] 运行语义名: InterpolationUtils（helper；依据: smooth interpolation helpers uV(float...)/uW(double...)）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import mx.addon.MxAddon;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class InterpolationUtils implements mx.addon.render.MinecraftHolder {

    public static float uV(float end, float start, float multiple) {
        float var3 = GeometryUtils.a(uU() * multiple, 0.0F, 1.0F);
        return (1.0F - var3) * end + var3 * start;
    }

    public static double uW(double current, double endPoint, double speed) {
        if (speed >= 1.0) {
            return endPoint;
        } else if (speed == 0.0) {
            return current;
        } else {
            boolean var6 = endPoint > current;
            double var7 = Math.max(endPoint, current) - Math.min(endPoint, current);
            if (Math.abs(var7) <= 0.001) {
                return endPoint;
            } else {
                double var9 = var7 * speed;
                return current + (var6 ? var9 : -var9);
            }
        }
    }

    public static float uU() {
        return MxAddon.v.b() > 5 ? 1.0F / MxAddon.v.b() : 0.016F;
    }

    static {
        NativeLoader.___(235, InterpolationUtils.class);
        NativeRegistration.___235_40(InterpolationUtils.class);
    }
}
