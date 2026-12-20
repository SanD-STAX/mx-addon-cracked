/*
 * [去混淆] 原类: a.a.a.c.a.l
 * [去混淆] 新类: mx.addon.manager.FontManager
 * [去混淆] 角色: FontManager - 系统/资源字体选择与缓存
 */
package mx.addon.manager;

import mx.addon.module.Fonts;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
public class FontManager {

    public static mx.addon.gui.font.ClientFontManager b;

    public static mx.addon.gui.font.ClientFontManager c;

    public static mx.addon.gui.font.ClientFontManager a;

    static Object d;

    public static mx.addon.gui.font.ClientFontManager e(float size, String name, int style) throws IOException, FontFormatException {
        ClassLoader var3 = FontManager.class.getClassLoader();
        InputStream var4 = var3.getResourceAsStream("assets/mx/font/" + name + ".ttf");
        InputStream var5 = var3.getResourceAsStream("assets/minecraft/font/font.ttf");
        InputStream var6 = var4 != null ? var4 : var5;
        mx.addon.gui.font.ClientFontManager var8;
        try (InputStream var7 = Objects.requireNonNull(var6)) {
            var8 = new mx.addon.gui.font.ClientFontManager(Font.createFont(0, var7).deriveFont(style, size), size);
        }
        return var8;
    }

    static {
        // [deobfuscated] recovered string pool (8 entries)
      d = new Object[] { "assets/minecraft/font/font.ttf", "C:\\Windows\\Fonts", ".ttf", "", ".ttc", ".otf", "default", "icon" };

    }

    public static mx.addon.gui.font.ClientFontManager h(int size, String font, int style) {
        return new NamedFontRenderer(i(font, style, size), size);
    }

    public static mx.addon.gui.font.ClientFontManager g(int size, String font, int style, String alternate) {
        return new DualFontRenderer(i(font, style, size), i(alternate, style, size), size);
    }

    private static Font i(String font, int style, int size) {
        File var3 = new File("C:\\Windows\\Fonts");
        try {
            for (File var7 : var3.listFiles()) {
                if (var7.getName().replace(".ttf", "").replace(".ttc", "").replace(".otf", "").equalsIgnoreCase(font)) {
                    try {
                        return Font.createFont(0, var7).deriveFont(style, size);
                    } catch (Exception var9) {
                        var9.printStackTrace();
                    }
                }
            }
            for (File var15 : var3.listFiles()) {
                if (var15.getName().startsWith(font)) {
                    try {
                        return Font.createFont(0, var15).deriveFont(style, size);
                    } catch (Exception var10) {
                        var10.printStackTrace();
                    }
                }
            }
        } catch (Exception var11) {
        }
        return new Font(null, style, size);
    }

    public static mx.addon.gui.font.ClientFontManager f(float size, String name, int style) throws IOException, FontFormatException {
        ClassLoader var3 = FontManager.class.getClassLoader();
        InputStream var4 = var3.getResourceAsStream("assets/mx/font/" + name + ".ttf");
        InputStream var5 = var3.getResourceAsStream("assets/minecraft/font/font.ttf");
        InputStream var6 = var4 != null ? var4 : var5;
        ResourceFontRenderer var9;
        try (InputStream var7 = Objects.requireNonNull(var6)) {
            Font var8 = Font.createFont(0, var7).deriveFont(style, size);
            var9 = new ResourceFontRenderer(var8, size);
        }
        return var9;
    }

    public static void c() {
        try {
            if (a != null) {
                a.close();
            }
            if (b != null) {
                b.close();
            }
            if (c != null) {
                c.close();
            }
            a = f(8.0F, "default", 0);
            b = f(6.0F, "default", 0);
            c = e(8.0F, "icon", 0);
        } catch (Exception var1) {
            var1.printStackTrace();
        }
    }

    public static boolean a() {
        return Fonts.RN != null && Fonts.RN.bb();
    }

    public static mx.addon.gui.font.ClientFontManager d(float size, String font, int style, String alternate) throws IOException, FontFormatException {
        ClassLoader var4 = FontManager.class.getClassLoader();
        InputStream var5 = var4.getResourceAsStream("assets/mx/font" + font + ".ttf");
        InputStream var6 = var4.getResourceAsStream("assets/minecraft/font/font.ttf");
        InputStream var7 = var5 != null ? var5 : var6;
        CompositeFontRenderer var10;
        try (InputStream var8 = Objects.requireNonNull(var7)) {
            Font var9 = Font.createFont(0, var8).deriveFont(style, size);
            var10 = new CompositeFontRenderer(var9, i(alternate, style, (int) size), size);
        }
        return var10;
    }

    public static boolean b() {
        return Fonts.RN == null || Fonts.RN.aZ.u();
    }

    private static Object j(char var0) {
        return ((Object[]) d)[var0];
    }
}
