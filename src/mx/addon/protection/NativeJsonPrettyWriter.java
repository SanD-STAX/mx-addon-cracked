/*
 * [去混淆] 原类: skidonion.ZZovm.A
 * [去混淆] 新类: mx.addon.protection.NativeJsonPrettyWriter
 * [恢复] 由原 jar (mx-addon-2.1.4-fix.jar) 经 CFR 0.152 反编译恢复；
 *        类名/引用已按 maps/rename_map.csv + Minecraft Mojmap(tiny) 重写。
 * [恢复] 原 InnerClasses 证据: 声明于 skidonion.ZZovm.z (NativeJsonWriterBase), 匿名静态内部类
 * [恢复] native 方法: 1 个; 静态注册: NativeLoader.___(500, NativeJsonPrettyWriter.class);
 *        NativeRegistration.___500_20(NativeJsonPrettyWriter.class);
 * [注意] 原 class 为被扁平化的内部/匿名类，已去掉顶层 'static' 修饰；
 *        构造方法按新类名命名（src 中同类保留的是旧构造名，属已知快照差异）。
 */
package mx.addon.protection;

import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class NativeJsonPrettyWriter extends NativeJsonWriterBase {
    NativeJsonPrettyWriter() {
    }

    @Override
    native NativeJsonScope d(Writer var1);

    static {
        NativeLoader.___(500, NativeJsonPrettyWriter.class);
        NativeRegistration.___500_20(NativeJsonPrettyWriter.class);
    }
}
