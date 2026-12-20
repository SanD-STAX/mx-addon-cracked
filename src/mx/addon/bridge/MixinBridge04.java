/*
 * [去混淆] 原类: a.a.a.a.c.e
 * [去混淆] 新类: mx.addon.bridge.MixinBridge04
 * [去混淆] 角色: MixinBridge helper
 */
package mx.addon.bridge;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.TYPE })
public @interface MixinBridge04 {

    String d() default "";

    int c() default 0;
}
