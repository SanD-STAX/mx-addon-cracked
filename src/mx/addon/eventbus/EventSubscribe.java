/*
 * [去混淆] 原类: a.a.a.a.a.b.b
 * [去混淆] 新类: mx.addon.eventbus.EventSubscribe
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.eventbus;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface EventSubscribe {

    int c() default 0;
}
