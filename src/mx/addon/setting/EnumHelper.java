/*
 * [去混淆] 原类: a.a.a.b.a.b.b
 * [去混淆] 新类: mx.addon.setting.EnumHelper
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.setting;

public class EnumHelper {

    public static Enum b(Enum clazz) {
        int var1 = a(clazz);
        for (int var2 = 0; var2 < ((Enum[]) clazz.getDeclaringClass().getEnumConstants()).length; var2++) {
            if (var2 == var1 + 1) {
                return ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[var2];
            }
        }
        return ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[0];
    }

    public Enum c(Enum clazz, String string) {
        try {
            for (int var3 = 0; var3 < ((Enum[]) clazz.getDeclaringClass().getEnumConstants()).length; var3++) {
                Enum var4 = ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[var3];
                if (var4.name().equalsIgnoreCase(string)) {
                    return var4;
                }
            }
            return null;
        } catch (IllegalArgumentException var5) {
            return null;
        }
    }

    public static int a(Enum clazz) {
        for (int var1 = 0; var1 < ((Enum[]) clazz.getDeclaringClass().getEnumConstants()).length; var1++) {
            Enum var2 = ((Enum[]) clazz.getDeclaringClass().getEnumConstants())[var1];
            if (var2.name().equalsIgnoreCase(clazz.name())) {
                return var1;
            }
        }
        return -1;
    }
}
