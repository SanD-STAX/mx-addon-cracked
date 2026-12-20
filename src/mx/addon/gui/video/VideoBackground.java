/*
 * [去混淆] 原类: a.a.a.b.c.a.a
 * [去混淆] 新类: mx.addon.gui.video.VideoBackground
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.video;

import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.platform.NativeImage.Format;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.bytedeco.javacv.Frame;
import org.bytedeco.javacv.Java2DFrameConverter;

public class VideoBackground {

    private FFmpegFrameGrabber c;

    private int j;

    private NativeImage f;

    private final String b;

    private Java2DFrameConverter p;

    private static Map<String, VideoBackground> a;

    private long g;

    private int i;

    private volatile boolean k = false;

    private ResourceLocation e;

    private DynamicTexture d;

    private volatile boolean n;

    private volatile boolean m;

    private int h;

    private volatile Frame o;

    private volatile boolean l = false;

    static Object q;

    private InputStream c(String resourcePath) {
        return VideoBackground.class.getResourceAsStream(resourcePath);
    }

    public boolean h() {
        return this.k;
    }

    public void d(GuiGraphics context, int screenWidth, int screenHeight) {
        if (!this.n) {
            if (this.l) {
                try {
                    this.f = new NativeImage(Format.RGBA, this.i, this.j, true);
                    this.d = new DynamicTexture(this.f);
                    this.e = Minecraft.getInstance().getTextureManager().register("video_bg_" + this.b, this.d);
                    if (this.o != null) {
                        this.e(this.o);
                        this.o = null;
                    }
                    this.g = System.currentTimeMillis();
                    this.m = true;
                } catch (Exception var13) {
                    var13.printStackTrace();
                    this.n = true;
                } finally {
                    this.l = false;
                    this.k = false;
                }
            }
            if (!this.n) {
                if (this.m && this.c != null && this.e != null) {
                    long var6 = System.currentTimeMillis();
                    if (var6 - this.g >= this.h) {
                        try {
                            Frame var8 = this.c.grabImage();
                            if (var8 == null) {
                                this.c.setFrameNumber(0);
                                var8 = this.c.grabImage();
                            }
                            if (var8 != null) {
                                this.e(var8);
                            }
                        } catch (Exception var12) {
                            var12.printStackTrace();
                            this.n = true;
                        }
                        this.g = var6;
                    }
                    context.blit(this.e, 0, 0, screenWidth, screenHeight, 0.0F, 0.0F, this.i, this.j, this.i, this.j);
                } else {
                    context.fill(0, 0, screenWidth, screenHeight, -16777216);
                }
            }
        }
    }

    public void f() {
        try {
            if (this.c != null) {
                this.c.stop();
                this.c.close();
            }
            if (this.p != null) {
                this.p.close();
            }
            if (this.e != null) {
                Minecraft.getInstance().getTextureManager().release(this.e);
            }
            if (this.f != null) {
                this.f.close();
            }
            this.m = false;
            this.k = false;
            this.l = false;
            this.n = false;
            this.o = null;
        } catch (Exception var2) {
            var2.printStackTrace();
        }
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      q = new Object[] { "videos" };

        a = new HashMap<>();
    }

    public boolean i() {
        return this.n;
    }

    private void e(Frame frame) throws Exception {
        if (frame.image != null && frame.image.length != 0 && frame.image[0] != null) {
            if (frame.image[0] instanceof ByteBuffer var2) {
                var2.rewind();
                int var3 = this.i * this.j;
                int var4 = var2.remaining();
                if (var4 < var3 * 3) {
                    return;
                }
                boolean var5 = var4 >= var3 * 4;
                if (var5) {
                    for (int var18 = 0; var18 < this.j; var18++) {
                        for (int var20 = 0; var20 < this.i; var20++) {
                            int var22 = (var18 * this.i + var20) * 4;
                            int var24 = var2.get(var22) & 255;
                            int var25 = var2.get(var22 + 1) & 255;
                            int var26 = var2.get(var22 + 2) & 255;
                            int var13 = var2.get(var22 + 3) & 255;
                            this.f.setPixelRGBA(var20, var18, var13 << 24 | var24 << 16 | var25 << 8 | var26);
                        }
                    }
                } else {
                    for (int var7 = 0; var7 < this.j; var7++) {
                        for (int var8 = 0; var8 < this.i; var8++) {
                            int var9 = (var7 * this.i + var8) * 3;
                            int var10 = var2.get(var9) & 255;
                            int var11 = var2.get(var9 + 1) & 255;
                            int var12 = var2.get(var9 + 2) & 255;
                            this.f.setPixelRGBA(var8, var7, 0xFF000000 | var10 << 16 | var11 << 8 | var12);
                        }
                    }
                }
                this.d.upload();
            } else {
                BufferedImage var17 = this.p.convert(frame);
                if (var17 != null) {
                    for (int var14 = 0; var14 < this.j; var14++) {
                        for (int var15 = 0; var15 < this.i; var15++) {
                            int var16 = var17.getRGB(var15, var14);
                            int var6 = var16 >> 24 & 0xFF;
                            int var19 = var16 >> 16 & 0xFF;
                            int var21 = var16 >> 8 & 0xFF;
                            int var23 = var16 & 0xFF;
                            this.f.setPixelRGBA(var15, var14, var6 << 24 | var19 << 16 | var21 << 8 | var23);
                        }
                    }
                    this.d.upload();
                }
            }
        }
    }

    public boolean g() {
        return this.m;
    }

    private VideoBackground(String videoName) {
        this.m = false;
        this.n = false;
        this.o = null;
        this.b = videoName;
    }

    public void b(String resourcePath) {
        if (!this.m && !this.k) {
            this.k = true;
            CompletableFuture.runAsync(() -> {
                try {
                    Path var4;
                    Path var2 = Minecraft.getInstance().gameDirectory.toPath();
                    Path var3 = var2.resolve("videos");
                    Files.createDirectories(var3);
                    var4 = var3.resolve(this.b + ".mp4");
                    label38: if (!Files.exists(var4)) {
                        try (InputStream var5 = this.c(resourcePath)) {
                            if (var5 != null) {
                                Files.copy(var5, var4, StandardCopyOption.REPLACE_EXISTING);
                                break label38;
                            }
                            this.k = false;
                            this.n = true;
                        }
                        return;
                    }
                    this.c = new FFmpegFrameGrabber(var4.toString());
                    this.c.start();
                    this.i = this.c.getImageWidth();
                    this.j = this.c.getImageHeight();
                    int var11 = (int) this.c.getFrameRate();
                    this.h = 1000 / Math.max(24, var11);
                    this.p = new Java2DFrameConverter();
                    this.o = this.c.grabImage();
                    this.l = true;
                } catch (Exception var10) {
                    var10.printStackTrace();
                    this.k = false;
                    this.n = true;
                }
            });
        }
    }

    public static VideoBackground a(String videoName) {
        return a.computeIfAbsent(videoName, VideoBackground::new);
    }

    private static Object k(char var0) {
        return ((Object[]) q)[var0];
    }
}
