/*
 * [去混淆] 原类: a.a.a.b.a.a.f.a
 * [去混淆] 新类: mx.addon.module.JumpCircleEffect
 * [去混淆] 运行语义名: JumpCircleEffect（module；依据: JumpCircle effect: Vec3, JumpCirclePhase, impact）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class JumpCircleEffect {

    final JumpCirclePhase b;

    final Vec3 a;

    final mx.addon.math.CooldownTimer d = new mx.addon.math.CooldownTimer();

    final float c;

    JumpCircleEffect(Vec3 pos, JumpCirclePhase type, float impact) {
        this.a = pos;
        this.b = type;
        this.c = impact;
    }

    static {
        NativeLoader.___(7, JumpCircleEffect.class);
        NativeRegistration.___7_10(JumpCircleEffect.class);
    }
}
