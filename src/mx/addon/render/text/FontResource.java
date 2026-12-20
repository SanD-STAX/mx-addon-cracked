/*
 * [去混淆] 原类: a.a.a.a.b.c.g
 * [去混淆] 新类: mx.addon.render.text.FontResource
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

import net.minecraft.resources.ResourceLocation;

public class FontResource {

    final ResourceLocation a;

    static Object b;

    String a(String path) {
        if (ResourceLocation.isValidPath(path)) {
            return path;
        } else {
            StringBuilder var2 = new StringBuilder();
            for (char var6 : path.toLowerCase().toCharArray()) {
                if (ResourceLocation.validPathChar(var6)) {
                    var2.append(var6);
                }
            }
            return var2.toString();
        }
    }

    public ResourceLocation b() {
        return this.a;
    }

    public FontResource(ResourceLocation i) {
        this.a = ResourceLocation.fromNamespaceAndPath(i.getNamespace(), i.getPath());
    }

    public FontResource(String path) {
        this.a = ResourceLocation.fromNamespaceAndPath("mx", this.a(path));
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      b = new Object[] { "mx" };

    }

    private static Object c(char var0) {
        return ((Object[]) b)[var0];
    }
}
