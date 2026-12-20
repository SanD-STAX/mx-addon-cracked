/*
 * [去混淆] 原类: skidonion.ZZovm.s
 * [去混淆] 新类: mx.addon.protection.NativeJsonArrayIterator
 * [恢复] 由原 jar (mx-addon-2.1.4-fix.jar) 经 CFR 0.152 反编译恢复；
 *        类名/引用已按 maps/rename_map.csv + Minecraft Mojmap(tiny) 重写。
 * [恢复] 原 InnerClasses 证据: 声明于 skidonion.ZZovm.m (NativeJsonArray)
 * [恢复] native 方法: 4 个; 静态注册: NativeLoader.___(482, NativeJsonArrayIterator.class);
 *        NativeRegistration.___482_50(NativeJsonArrayIterator.class);
 * [注意] 原 class 为被扁平化的内部/匿名类，已去掉顶层 'static' 修饰；
 *        构造方法按新类名命名（src 中同类保留的是旧构造名，属已知快照差异）。
 */
package mx.addon.protection;

import java.util.Iterator;
import mx.addon.protection.NativeLoader.NativeRegistration;

class NativeJsonArrayIterator implements Iterator {
    final Iterator a;
    final NativeJsonArray b;

    NativeJsonArrayIterator(NativeJsonArray m2, Iterator iterator) {
        this.b = m2;
        this.a = iterator;
    }

    @Override
    public native boolean hasNext();

    public native NativeJsonElement a();

    @Override
    public native void remove();

    static {
        NativeLoader.___(482, NativeJsonArrayIterator.class);
        NativeRegistration.___482_50(NativeJsonArrayIterator.class);
    }

    // [恢复] 原字节码中的桥接方法（access=0x1141, ACC_BRIDGE|ACC_SYNTHETIC|ACC_NATIVE）
    // 描述符为 ()Ljava/lang/Object;，CFR 默认省略 synthetic 桥接方法。
    // 重新编译时 javac 会基于 a()/b() 自动生成同样的桥接方法（旋转调用到主方法），
    // 届时请删除本声明；此处按“原样阅读”保留以对齐原始 native 注册（共 19 个 native）。
    public native Object next();
}
