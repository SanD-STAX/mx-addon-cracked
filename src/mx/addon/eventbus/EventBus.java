/*
 * [去混淆] 原类: a.a.a.a.a.b.h
 * [去混淆] 新类: mx.addon.eventbus.EventBus
 * [去混淆] 角色: EventBus - 以注解/反射分发事件的发布订阅总线（Pre/Post/事件对象）
 */
package mx.addon.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;

public class EventBus implements EventBusApi {

    private final Map b;

    public final Map a = new ConcurrentHashMap();

    private final List d;

    private final Map c;

    @Override
    public void l(Listener listener) {
        this.n(listener, false);
    }

    private void n(Listener listener, boolean staticOnly) {
        List var3 = (List) this.a.get(listener.b());
        if (var3 != null) {
            if (staticOnly) {
                if (listener.d()) {
                    var3.remove(listener);
                }
            } else {
                var3.remove(listener);
            }
        }
    }

    private boolean q(Method method) {
        if (!method.isAnnotationPresent(EventSubscribe.class)) {
            return false;
        } else if (method.getReturnType() != void.class) {
            return false;
        } else {
            return method.getParameterCount() != 1 ? false : !method.getParameters()[0].getType().isPrimitive();
        }
    }

    private void i(List listeners, Listener listener) {
        int var3 = 0;
        while (var3 < listeners.size() && listener.c() <= ((Listener) listeners.get(var3)).c()) {
            var3++;
        }
        listeners.add(var3, listener);
    }

    @Override
    public Cancellable c(Cancellable event) {
        List var2 = (List) this.a.get(event.getClass());
        if (var2 != null) {
            event.c(false);
            for (Listener var4 : (java.lang.Iterable<Listener>) (var2)) {
                var4.a(event);
                if (event.b()) {
                    break;
                }
            }
        }
        return event;
    }

    @Override
    public void d(Object object) {
        this.g(this.o(object.getClass(), object), false);
    }

    private void g(List listeners, boolean onlyStatic) {
        for (Listener var4 : (java.lang.Iterable<Listener>) (listeners)) {
            this.h(var4, onlyStatic);
        }
    }

    @Override
    public void a(LambdaFactory factory) {
        synchronized (this.d) {
            this.d.add(new ListenerFactoryHolder(factory));
        }
    }

    private void m(List listeners, boolean staticOnly) {
        for (Listener var4 : (java.lang.Iterable<Listener>) (listeners)) {
            this.n(var4, staticOnly);
        }
    }

    private void h(Listener listener, boolean onlyStatic) {
        if (onlyStatic) {
            if (listener.d()) {
                this.i((List) this.a.computeIfAbsent(listener.b(), aClass -> new CopyOnWriteArrayList()), listener);
            }
        } else {
            this.i((List) this.a.computeIfAbsent(listener.b(), aClass -> new CopyOnWriteArrayList()), listener);
        }
    }

    @Override
    public Object b(Object event) {
        List var2 = (List) this.a.get(event.getClass());
        if (var2 != null) {
            for (Listener var4 : (java.lang.Iterable<Listener>) (var2)) {
                var4.a(event);
            }
        }
        return event;
    }

    private List o(Class klass, Object object) {
        Function var3 = o -> {
            CopyOnWriteArrayList var4 = new CopyOnWriteArrayList();
            this.p(var4, klass, object);
            return var4;
        };
        if (object == null) {
            return (List) this.c.computeIfAbsent(klass, k -> {
                CopyOnWriteArrayList var3x = new CopyOnWriteArrayList();
                this.p(var3x, klass, null);
                return var3x;
            });
        } else {
            for (Object var5 : this.b.keySet()) {
                if (var5 == object) {
                    return (List) this.b.get(object);
                }
            }
            List var6 = (List) var3.apply(object);
            this.b.put(object, var6);
            return var6;
        }
    }

    private LambdaFactory r(Class klass) {
        synchronized (this.d) {
            Iterator var3 = this.d.iterator();
            if (var3.hasNext()) {
                ListenerFactoryHolder var4 = (ListenerFactoryHolder) var3.next();
                return var4.w;
            }
        }
        throw new NoLambdaListenerException(klass);
    }

    @Override
    public void k(Class klass) {
        this.m(this.o(klass, null), true);
    }

    @Override
    public void f(Listener listener) {
        this.h(listener, false);
    }

    @Override
    public void j(Object object) {
        this.m(this.o(object.getClass(), object), false);
    }

    private void p(List listeners, Class klass, Object object) {
        for (Method var7 : klass.getDeclaredMethods()) {
            if (this.q(var7)) {
                listeners.add(new LambdaListener(this.r(klass), klass, object, var7));
            }
        }
        if (klass.getSuperclass() != null) {
            this.p(listeners, klass.getSuperclass(), object);
        }
    }

    @Override
    public void e(Class klass) {
        this.g(this.o(klass, null), true);
    }

    public EventBus() {
        this.b = new ConcurrentHashMap();
        this.c = new ConcurrentHashMap();
        this.d = new ArrayList();
    }
}
