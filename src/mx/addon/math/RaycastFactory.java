/*
 * [去混淆] 原类: a.a.a.a.b.a.K
 * [去混淆] 新类: mx.addon.math.RaycastFactory
 * [去混淆] 运行语义名: RaycastFactory（helper；依据: BiFunction passed as raycastFactory to NativeMathUtils explosion ray tracing）
 * [去混淆] 角色: MathHelper helper
 */
package mx.addon.math;

import java.util.function.BiFunction;
import mx.addon.protection.NativeInit;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

@FunctionalInterface
public interface RaycastFactory extends BiFunction {

    boolean __registered = NativeInit.register(457, RaycastFactory.class, "00");
}
