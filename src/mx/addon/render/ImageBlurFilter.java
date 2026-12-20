/*
 * [去混淆] 原类: a.a.a.a.b.b.j
 * [去混淆] 新类: mx.addon.render.ImageBlurFilter
 * [去混淆] 运行语义名: ImageBlurFilter（render；依据: image convolution/blur kernel and BufferedImage filter methods）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.Kernel;
import org.jetbrains.annotations.NotNull;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ImageBlurFilter {

    protected float a;

    protected Kernel b;

    public static boolean $skidonion$215174464;

    public static Kernel c(float radius) {
        int var1 = (int) Math.ceil(radius);
        int var2 = var1 * 2 + 1;
        float[] var3 = new float[var2];
        float var4 = radius / 3.0F;
        float var5 = 2.0F * var4 * var4;
        float var6 = (float) (Math.PI * 2) * var4;
        float var7 = (float) Math.sqrt(var6);
        float var8 = radius * radius;
        float var9 = 0.0F;
        int var10 = 0;
        for (int var11 = -var1; var11 <= var1; var11++) {
            float var12 = var11 * var11;
            if (var12 > var8) {
                var3[var10] = 0.0F;
            } else {
                var3[var10] = (float) Math.exp(-var12 / var5) / var7;
            }
            var9 += var3[var10];
            var10++;
        }
        for (int var13 = 0; var13 < var2; var13++) {
            var3[var13] /= var9;
        }
        return new Kernel(var2, 1, var3);
    }

    public static int b(int c) {
        return c < 0 ? 0 : Math.min(c, 255);
    }

    public BufferedImage f(BufferedImage src, ColorModel dstCM) {
        if (dstCM == null) {
            dstCM = src.getColorModel();
        }
        return new BufferedImage(dstCM, dstCM.createCompatibleWritableRaster(src.getWidth(), src.getHeight()), dstCM.isAlphaPremultiplied(), null);
    }

    public BufferedImage e(BufferedImage src, BufferedImage dst) {
        int var3 = src.getWidth();
        int var4 = src.getHeight();
        if (dst == null) {
            dst = this.f(src, null);
        }
        int[] var5 = new int[var3 * var4];
        int[] var6 = new int[var3 * var4];
        src.getRGB(0, 0, var3, var4, var5, 0, var3);
        if (this.a > 0.0F) {
            a(this.b, var5, var6, var3, var4, true, true, false, 1);
            a(this.b, var6, var5, var4, var3, true, false, true, 1);
        }
        dst.setRGB(0, 0, var3, var4, var5, 0, var3);
        return dst;
    }

    public void d(float radius) {
        this.a = radius;
        this.b = c(radius);
    }

    @Override
    public String toString() {
        return (String) "Blur/Gaussian Blur...";
    }

    static {
        NativeLoader.___(204, ImageBlurFilter.class);
        NativeRegistration.___204_60(ImageBlurFilter.class);
    }

    public static void a(@NotNull Kernel kernel, int[] inPixels, int[] outPixels, int width, int height, boolean alpha, boolean premultiply, boolean unpremultiply, int edgeAction) {
        float[] var9 = kernel.getKernelData(null);
        int var10 = kernel.getWidth();
        int var11 = var10 / 2;
        for (int var12 = 0; var12 < height; var12++) {
            int var13 = var12;
            int var14 = var12 * width;
            for (int var15 = 0; var15 < width; var15++) {
                float var16 = 0.0F;
                float var17 = 0.0F;
                float var18 = 0.0F;
                float var19 = 0.0F;
                int var20 = var11;
                for (int var21 = -var11; var21 <= var11; var21++) {
                    float var22 = var9[var20 + var21];
                    if (var22 != 0.0F) {
                        int var23 = var15 + var21;
                        if (var23 < 0) {
                            if (edgeAction == 1) {
                                var23 = 0;
                            } else if (edgeAction == 2) {
                                var23 = (var15 + width) % width;
                            }
                        } else if (var23 >= width) {
                            if (edgeAction == 1) {
                                var23 = width - 1;
                            } else if (edgeAction == 2) {
                                var23 = (var15 + width) % width;
                            }
                        }
                        int var24 = inPixels[var14 + var23];
                        int var25 = var24 >> 24 & 0xFF;
                        int var26 = var24 >> 16 & 0xFF;
                        int var27 = var24 >> 8 & 0xFF;
                        int var28 = var24 & 0xFF;
                        if (premultiply) {
                            float var29 = var25 * 0.003921569F;
                            var26 = (int) (var26 * var29);
                            var27 = (int) (var27 * var29);
                            var28 = (int) (var28 * var29);
                        }
                        var19 += var22 * var25;
                        var16 += var22 * var26;
                        var17 += var22 * var27;
                        var18 += var22 * var28;
                    }
                }
                if (unpremultiply && var19 != 0.0F && var19 != 255.0F) {
                    float var30 = 255.0F / var19;
                    var16 *= var30;
                    var17 *= var30;
                    var18 *= var30;
                }
                int var31 = alpha ? b((int) (var19 + 0.5)) : 255;
                int var32 = b((int) (var16 + 0.5));
                int var33 = b((int) (var17 + 0.5));
                int var34 = b((int) (var18 + 0.5));
                outPixels[var13] = var31 << 24 | var32 << 16 | var33 << 8 | var34;
                var13 += height;
            }
        }
    }

    public ImageBlurFilter(float radius) {
        this.d(radius);
    }

    private static native Object g(char var0);
}
