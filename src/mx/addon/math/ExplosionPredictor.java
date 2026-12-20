/*
 * [去混淆] 原类: a.a.a.a.b.a.n
 * [去混淆] 新类: mx.addon.math.ExplosionPredictor
 * [去混淆] 运行语义名: ExplosionPredictor（helper；依据: native explosion damage/knockback prediction lF(BlockPos,LivingEntity,...)/lG(Vec3,...)）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ExplosionPredictor implements mx.addon.render.MinecraftHolder {

    public static native float lF(BlockPos pos, LivingEntity target, LivingEntity predict);

    static {
        NativeLoader.___(106, ExplosionPredictor.class);
        NativeRegistration.___106_20(ExplosionPredictor.class);
    }

    public static native float lG(Vec3 pos, LivingEntity entity, LivingEntity predict, float power);
}
