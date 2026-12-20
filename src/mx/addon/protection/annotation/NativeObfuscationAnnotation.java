/*
 * [去混淆] 原类: tech.skidonion.obfuscator.annotations.NativeObfuscation
 * [去混淆] 新类: mx.addon.protection.annotation.NativeObfuscationAnnotation
 * [去混淆] 角色: NativeObfuscation - 原生混淆标记注解
 */
package mx.addon.protection.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.CONSTRUCTOR })
public @interface NativeObfuscationAnnotation {
}
