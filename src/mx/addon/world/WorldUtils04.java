/*
 * [去混淆] 原类: a.a.a.a.b.i.d
 * [去混淆] 新类: mx.addon.world.WorldUtils04
 * [去混淆] 角色: WorldUtils helper
 */
package mx.addon.world;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.core.component.DataComponents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class WorldUtils04 {

    private static int h;

    private static int d;

    private static int e;

    private static int g;

    private static String a;

    private static int b;

    private static int c;

    private static int f;

    public static boolean $skidonion$1553964030;

    public static boolean a(ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            CustomData var1 = (CustomData) stack.get(DataComponents.CUSTOM_DATA);
            if (var1 != null && var1.contains((String) "VB|Protocol1_21_11To1_21_9|id")) {
                int var2 = var1.getUnsafe().getInt((String) "VB|Protocol1_21_11To1_21_9|id");
                return var2 == 1296 || var2 == 1297 || var2 == 1298 || var2 == 1299 || var2 == 1300 || var2 == 1301 || var2 == 1302;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    static {
        NativeLoader.___(247, WorldUtils04.class);
        NativeRegistration.___247_20(WorldUtils04.class);
    }

    public static String b(ItemStack stack) {
        if (stack != null && !stack.isEmpty()) {
            CustomData var1 = (CustomData) stack.get(DataComponents.CUSTOM_DATA);
            if (var1 != null && var1.contains((String) "VB|Protocol1_21_11To1_21_9|id")) {
                int var2 = var1.getUnsafe().getInt((String) "VB|Protocol1_21_11To1_21_9|id");
                return switch(var2) {
                    case 1296 ->
                        (String) "wooden";
                    case 1297 ->
                        (String) "stone";
                    case 1298 ->
                        (String) "copper";
                    case 1299 ->
                        (String) "iron";
                    case 1300 ->
                        (String) "golden";
                    case 1301 ->
                        (String) "diamond";
                    case 1302 ->
                        (String) "netherite";
                    default ->
                        null;
                };
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    private static native Object c(char var0);
}
