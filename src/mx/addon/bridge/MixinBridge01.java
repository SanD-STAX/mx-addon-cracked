/*
 * [去混淆] 原类: a.a.a.a.c.a
 * [去混淆] 新类: mx.addon.bridge.MixinBridge01
 * [去混淆] 角色: MixinBridge helper
 */
package mx.addon.bridge;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.TYPE })
public @interface MixinBridge01 {

    boolean b() default true;

    RenderBackendMode a() default RenderBackendMode.VIRTUALIZATION;
}
