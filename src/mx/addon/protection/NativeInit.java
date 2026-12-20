package mx.addon.protection;

/**
 * 供 interface 字段初始化表达式调用的 native 注册入口。
 * interface 不允许 static 初始化块，这里用字段初始化触发与原 clinit 相同的两步：
 * `___(id, class)` + `NativeRegistration.___id_suffix(class)`。
 */
public final class NativeInit {

    private NativeInit() {
    }

    public static boolean register(int id, Class<?> clazz, String suffix) {
        NativeLoader.___(id, clazz);
        try {
            java.lang.reflect.Method helper = NativeLoader.NativeRegistration.class
                    .getDeclaredMethod("___" + id + "_" + suffix, Class.class);
            helper.setAccessible(true);
            helper.invoke(null, clazz);
        } catch (Throwable t) {
            throw new RuntimeException("native helper ___" + id + "_" + suffix + " failed for " + clazz.getName(), t);
        }
        return true;
    }
}
