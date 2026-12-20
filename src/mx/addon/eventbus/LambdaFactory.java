/*
 * [去混淆] 原类: a.a.a.a.a.b.d
 * [去混淆] 新类: mx.addon.eventbus.LambdaFactory
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.eventbus;

import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public interface LambdaFactory {

    Lookup a(Method var1, Class var2) throws InvocationTargetException, IllegalAccessException;
}
