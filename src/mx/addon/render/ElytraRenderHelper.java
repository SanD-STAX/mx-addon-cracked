/*
 * [去混淆] 原类: a.a.a.a.b.b.e
 * [去混淆] 新类: mx.addon.render.ElytraRenderHelper
 * [去混淆] 运行语义名: ElytraRenderHelper（render；依据: JiaFei elytra fallback: returns fake netherite chestplate/armor value when JiaFei active）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import mx.addon.module.JiaFei;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class ElytraRenderHelper {

    private static int a;

    private static ItemStack b;

    public static boolean c(Player player) {
        Minecraft var1 = Minecraft.getInstance();
        return player != null && var1.player != null && player == var1.player ? a() && player.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) : false;
    }

    public static boolean b(LivingEntity entity) {
        Minecraft var1 = Minecraft.getInstance();
        if (entity == null || var1.player == null || entity != var1.player) {
            return false;
        } else {
            return a() && entity.getFallFlyingTicks() > 0 ? entity.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA) : false;
        }
    }

    public static ItemStack f() {
        return b.copy();
    }

    public static ItemStack e(ItemStack stack) {
        return a() && stack != null && !stack.isEmpty() && stack.is(Items.ELYTRA) ? f() : stack;
    }

    public static int d(Player player) {
        int var1 = player.getArmorValue();
        return c(player) ? 20 : var1;
    }

    private static ItemStack g() {
        ItemStack var0 = new ItemStack(Items.NETHERITE_CHESTPLATE);
        var0.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        return var0;
    }

    static {
        NativeLoader.___(112, ElytraRenderHelper.class);
        NativeRegistration.___112_60(ElytraRenderHelper.class);
    }

    public static boolean a() {
        return JiaFei.JB != null && JiaFei.JB.bb();
    }

    private ElytraRenderHelper() {
    }
}
