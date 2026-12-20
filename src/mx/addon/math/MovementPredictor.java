/*
 * [去混淆] 原类: a.a.a.a.b.a.k
 * [去混淆] 新类: mx.addon.math.MovementPredictor
 * [去混淆] 运行语义名: MovementPredictor（helper；依据: native movement simulation: ln(Entity...)/lo(Vec3,Entity)/lm(Player,ticks)）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class MovementPredictor implements mx.addon.render.MinecraftHolder {

    public static native Vec3 ln(Entity e, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause);

    public static native boolean lo(Vec3 pos, Entity entity);

    public static native Vec3 lm(Player entity, int ticks);

    static {
        NativeLoader.___(96, MovementPredictor.class);
        NativeRegistration.___96_40(MovementPredictor.class);
    }
}
