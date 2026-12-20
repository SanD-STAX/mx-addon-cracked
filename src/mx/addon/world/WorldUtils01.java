/*
 * [去混淆] 原类: a.a.a.a.b.i.a
 * [去混淆] 新类: mx.addon.world.WorldUtils01
 * [去混淆] 角色: WorldUtils helper
 */
package mx.addon.world;


import net.minecraft.world.item.Items;
import net.minecraft.world.item.Item;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum WorldUtils01 {
    RED(Items.RED_SHULKER_BOX),
    GREEN(Items.GREEN_SHULKER_BOX),
    BLUE(Items.BLUE_SHULKER_BOX),
    YELLOW(Items.YELLOW_SHULKER_BOX),
    CYAN(Items.CYAN_SHULKER_BOX),
    MAGENTA(Items.MAGENTA_SHULKER_BOX),
    WHITE(Items.WHITE_SHULKER_BOX),
    BLACK(Items.BLACK_SHULKER_BOX),
    ORANGE(Items.ORANGE_SHULKER_BOX),
    LIME(Items.LIME_SHULKER_BOX),
    PINK(Items.PINK_SHULKER_BOX),
    LIGHT_BLUE(Items.LIGHT_BLUE_SHULKER_BOX),
    PURPLE(Items.PURPLE_SHULKER_BOX),
    BROWN(Items.BROWN_SHULKER_BOX),
    GRAY(Items.GRAY_SHULKER_BOX),
    LIGHT_GRAY(Items.LIGHT_GRAY_SHULKER_BOX)
;

    private static WorldUtils01[] ek;

    final Item ej;

    public static boolean $skidonion$1862957408;

    static {
        NativeLoader.___(136, WorldUtils01.class);
        NativeRegistration.___136_00(WorldUtils01.class);
    }

    private WorldUtils01(Item item) {
        this.ej = item;
    }

    public Item R() {
        return this.ej;
    }

    private static native Object T(char var0);
}
