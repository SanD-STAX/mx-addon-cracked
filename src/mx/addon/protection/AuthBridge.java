/*
 * [去混淆] 原类: skidonion.ZZovm.a
 * [去混淆] 新类: mx.addon.protection.AuthBridge
 * [去混淆] 角色: SkidonionAuthBridge - native int a()，被 ___.___ 调用并进入 G.db()
 * [去保护] 原实现为 native 授权检查（未授权时弹出登录面板 skidonion.ZZovm.G）。
 *          实测 native 侧判定条件为 a() != 0；这里改为纯 Java 桩直接返回 1，
 *          从而绕过登录/订阅/HWID 校验。注意：反向映射打包时不要把本方法改回 native。
 */
package mx.addon.protection;

public class AuthBridge {

    public static int a() {
        return 1;
    }
}
