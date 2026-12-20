/*
 * [去混淆] 原类: a.a.a.b.a.a.h.G
 * [去混淆] 新类: mx.addon.module.AutoCrystalPlusPlacement
 * [去混淆] 运行语义名: AutoCrystalPlusPlacement（module；依据: AutoCrystalPlus placement: BlockPos, damage, selfDamage, needBasePlace）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class AutoCrystalPlusPlacement {

    final float b;

    final BlockPos a;

    final boolean d;

    final float c;

    AutoCrystalPlusPlacement(BlockPos pos, float damage, float selfDamage, boolean needBasePlace) {
        this.a = pos;
        this.b = damage;
        this.c = selfDamage;
        this.d = needBasePlace;
    }

    static {
        NativeLoader.___(189, AutoCrystalPlusPlacement.class);
        NativeRegistration.___189_10(AutoCrystalPlusPlacement.class);
    }

    AutoCrystalPlusPlacement(BlockPos pos, float damage, float selfDamage) {
        this(pos, damage, selfDamage, false);
    }
}
