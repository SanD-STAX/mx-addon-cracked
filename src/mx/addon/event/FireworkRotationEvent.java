/*
 * [去混淆] 原类: a.a.a.a.a.a.I
 * [去混淆] 新类: mx.addon.event.FireworkRotationEvent
 * [去混淆] 运行语义名: FireworkRotationEvent（event；依据: FireworkRocketEntityMixin fires with yaw/pitch）
 * [去混淆] 角色: 事件对象（EntityEvent）
 */
package mx.addon.event;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;

public class FireworkRotationEvent extends mx.addon.event.Event {

    public LivingEntity Q;

    private static final FireworkRotationEvent P = new FireworkRotationEvent();

    public float S;

    public float R;

    public static FireworkRotationEvent Y(LivingEntity shooter, float yaw, float pitch) {
        P.Q = shooter;
        P.S = yaw;
        P.R = pitch;
        P.r(false);
        return P;
    }

    private FireworkRotationEvent() {
    }

    public final Vec3 Z() {
        float var1 = this.R * (float) (Math.PI / 180.0);
        float var2 = -this.S * (float) (Math.PI / 180.0);
        float var3 = Mth.cos(var2);
        float var4 = Mth.sin(var2);
        float var5 = Mth.cos(var1);
        float var6 = Mth.sin(var1);
        return new Vec3(var4 * var5, -var6, var3 * var5);
    }
}
