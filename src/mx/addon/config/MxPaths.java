/*
 * [去混淆] 原类: a.a.a.c.a
 * [去混淆] 新类: mx.addon.config.MxPaths
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.config;

import java.io.File;
import net.minecraft.client.Minecraft;

public class MxPaths {

    public static final Minecraft a = Minecraft.getInstance();

    public static File b() {
        File var0 = new File(a.gameDirectory.getPath() + File.separator + "mx-top");
        if (!var0.exists()) {
            var0.mkdirs();
        }
        return var0;
    }

    public static File c(String name) {
        File var1 = new File(b(), name);
        if (!var1.exists()) {
            var1.mkdirs();
        }
        return var1;
    }

    public static File a(String s) {
        File var1 = b();
        return new File(var1, s);
    }
}
