/*
 * [去混淆] 原类: skidonion.ZZovm.x
 * [去混淆] 新类: mx.addon.protection.LoginKeyListener
 * [恢复] 由原 jar (mx-addon-2.1.4-fix.jar) 经 CFR 0.152 反编译恢复；
 *        类名/引用已按 maps/rename_map.csv + Minecraft Mojmap(tiny) 重写。
 * [恢复] 原 InnerClasses 证据: 声明于 skidonion.ZZovm.G (SkidonionLoginPanel), 匿名内部类
 * [恢复] native 方法: 1 个; 静态注册: NativeLoader.___(504, LoginKeyListener.class);
 *        NativeRegistration.___504_20(LoginKeyListener.class);
 * [注意] 原 class 为被扁平化的内部/匿名类，已去掉顶层 'static' 修饰；
 *        构造方法按新类名命名（src 中同类保留的是旧构造名，属已知快照差异）。
 */
package mx.addon.protection;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import mx.addon.protection.NativeLoader.NativeRegistration;

class LoginKeyListener extends KeyAdapter {
    final SkidonionLoginPanel a;

    LoginKeyListener(SkidonionLoginPanel g) {
        this.a = g;
    }

    @Override
    public native void keyPressed(KeyEvent var1);

    static {
        NativeLoader.___(504, LoginKeyListener.class);
        NativeRegistration.___504_20(LoginKeyListener.class);
    }
}
