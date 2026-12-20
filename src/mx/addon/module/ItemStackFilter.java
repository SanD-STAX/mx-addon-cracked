/*
 * [去混淆] 原类: a.a.a.b.a.a.i.c
 * [去混淆] 新类: mx.addon.module.ItemStackFilter
 * [去混淆] 运行语义名: ItemStackFilter（module；依据: ItemStack predicate singleton with boolean a(ItemStack) returning false by default）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.item.ItemStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ItemStackFilter {

    public static ItemStackFilter a;

    public boolean a(ItemStack stack) {
        return false;
    }

    static {
        NativeLoader.___(65, ItemStackFilter.class);
        NativeRegistration.___65_10(ItemStackFilter.class);
    }
}
