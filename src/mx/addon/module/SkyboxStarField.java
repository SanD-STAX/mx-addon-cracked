/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a.a
 * [去混淆] 新类: mx.addon.module.SkyboxStarField
 * [去混淆] 运行语义名: SkyboxStarField（module；依据: Skybox star/particle tessellator builder）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import mx.addon.protection.NativeInit;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

@FunctionalInterface
public interface SkyboxStarField {

    BufferBuilder a(Tesselator var1, float var2, float var3, int var4, long var5);

    boolean __registered = NativeInit.register(103, SkyboxStarField.class, "10");
}
