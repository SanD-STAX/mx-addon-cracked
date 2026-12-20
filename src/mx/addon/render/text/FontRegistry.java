/*
 * [去混淆] 原类: a.a.a.a.b.c.e
 * [去混淆] 新类: mx.addon.render.text.FontRegistry
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class FontRegistry {

    public static TextLayout h;

    public static TextLayout d;

    public static TextLayout e;

    public static TextLayout g;

    public static TextLayout a;

    public static TextLayout b;

    public static TextLayout c;

    public static TextLayout f;

    static Object i;

    public static void b(float size) {
        try {
            a = a(size, "misans");
            b = a(size + 4.0F, "misans");
            d = a(size + 4.0F, "icons");
            c = a(size + 4.0F, "boze_icons");
            e = a(size, "icons");
            g = a(size, "sf_bold");
            h = a(size + 4.0F, "sf_bold");
        } catch (FontFormatException | IOException var2) {
            throw new RuntimeException(var2);
        }
    }

    public static FontFileLoader c(String name, int style, float size) {
        return new FontFileLoader(new Font(name, style, (int) size), size);
    }

    @NotNull
    public static FontFileLoader a(float size, String name) throws IOException, FontFormatException {
        return new FontFileLoader(Font.createFont(0, Objects.requireNonNull(FontRegistry.class.getClassLoader().getResourceAsStream("assets/minecraft/font/" + name + ".ttf"))).deriveFont(0, size), size);
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      i = new Object[] { "misans", "icons", "boze_icons", "sf_bold" };

    }

    private static Object d(char var0) {
        return ((Object[]) i)[var0];
    }
}
