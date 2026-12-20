/*
 * [去混淆] 原类: a.a.a.a.b.b.k
 * [去混淆] 新类: mx.addon.render.PlaceStyleRenderer
 * [去混淆] 运行语义名: PlaceStyleRenderer（render；依据: renders PlaceStyle visuals from Vec3 center, color, radius, speed and time）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import java.awt.Color;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class PlaceStyleRenderer {

    private static float b(long timeMs, float speed) {
        float var3 = speed <= 0.0F ? 1.0F : speed;
        long var4 = (long) (800.0F / var3);
        if (var4 <= 0L) {
            var4 = 800L;
        }
        return (float) (timeMs % var4) / (float) var4;
    }

    private static void c(PoseStack matrices, Vec3 center, float r, Color color, float heightScale, boolean centerDot) {
        double var6 = center.y;
        double var8 = 0.02 * heightScale;
        WorldRenderHelper.Dn(matrices, new AABB(center.x - r, var6, center.z - r, center.x + r, var6 + var8, center.z + r), color);
        if (centerDot) {
            double var10 = Math.max(0.06, r * 0.18);
            WorldRenderHelper.Dn(matrices, new AABB(center.x - var10, var6, center.z - var10, center.x + var10, var6 + var8, center.z + var10), color);
        }
    }

    public static void a(PlaceStyle style, PoseStack matrices, Vec3 center, Color color, float radius, float speed, float scale, long timeMs, boolean centerDot) {
        if (matrices != null && center != null && color != null) {
            if (color.getAlpha() > 3 && !(radius <= 0.0F)) {
                float var10 = b(timeMs, speed);
                float var11 = Math.max(0.02F, radius * scale);
                switch(style) {
                    case n:
                        c(matrices, center, var11, color, 1.0F, centerDot);
                        break;
                    case p:
                        c(matrices, center, var11 * 0.35F, color, 1.0F, centerDot);
                        break;
                    default:
                        float var12 = var11 * (0.25F + 0.75F * var10);
                        int var13 = Math.max(0, (int) (color.getAlpha() * (1.0F - var10)));
                        c(matrices, center, var12, new Color(color.getRed(), color.getGreen(), color.getBlue(), var13), 1.0F, centerDot);
                }
            }
        }
    }

    private PlaceStyleRenderer() {
    }

    static {
        NativeLoader.___(208, PlaceStyleRenderer.class);
        NativeRegistration.___208_40(PlaceStyleRenderer.class);
    }
}
