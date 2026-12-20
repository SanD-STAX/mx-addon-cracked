/*
 * [去混淆] 原类: a.a.a.a.a.b.f
 * [去混淆] 新类: mx.addon.eventbus.LambdaListener
 * [去混淆] 角色: EventBusLookup/EventBusSupport - 提供 privateLookupIn 与 accept 回调，配合事件总线
 */
package mx.addon.eventbus;

import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.Consumer;
public class LambdaListener implements Listener {

    private final boolean c;

    private final int d;

    private final Class b;

    private static Method a;

    private Consumer e;

    static Object f;

    static {
        // [deobfuscated] recovered string pool (2 entries)
      f = new Object[] { "privateLookupIn", "accept" };

        try {
            a = MethodHandles.class.getDeclaredMethod("privateLookupIn", Class.class, Lookup.class);
        } catch (NoSuchMethodException var8) {
            var8.printStackTrace();
        }
    }

    @Override
    public Class b() {
        return this.b;
    }

    @Override
    public int c() {
        return this.d;
    }

    @Override
    public void a(Object event) {
        this.e.accept(event);
    }

    @Override
    public boolean d() {
        return this.c;
    }

    public LambdaListener(LambdaFactory factory, Class klass, Object object, Method method) {
        this.b = method.getParameters()[0].getType();
        this.c = Modifier.isStatic(method.getModifiers());
        this.d = method.getAnnotation(EventSubscribe.class).c();
        try {
            String var5 = method.getName();
            Lookup var6 = factory.a(a, klass);
            MethodType var7 = MethodType.methodType(void.class, method.getParameters()[0].getType());
            MethodHandle var8;
            MethodType var9;
            if (this.c) {
                var8 = var6.findStatic(klass, var5, var7);
                var9 = MethodType.methodType(Consumer.class);
            } else {
                var8 = var6.findVirtual(klass, var5, var7);
                var9 = MethodType.methodType(Consumer.class, klass);
            }
            MethodHandle var10 = LambdaMetafactory.metafactory(var6, "accept", var9, MethodType.methodType(void.class, Object.class), var8, var7).getTarget();
            this.e = (Consumer) (this.c ? (Object) var10.invoke() : (Object) var10.invoke((Object) object));
        } catch (Throwable var11) {
            var11.printStackTrace();
        }
    }

    private static Object a(char var0) {
        return ((Object[]) f)[var0];
    }
}
