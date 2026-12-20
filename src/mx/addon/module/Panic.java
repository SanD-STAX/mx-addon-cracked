/*
 * [去混淆] 原类: a.a.a.b.a.a.h.M
 * [去混淆] 新类: mx.addon.module.Panic
 * [去混淆] 真实模块名: Panic
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Panic）
 */
package mx.addon.module;

import java.util.ArrayList;
import java.util.List;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Panic extends mx.addon.module.Module {

    private final mx.addon.setting.StringSetting AJ;

    private final List AK = new ArrayList();

    private final mx.addon.setting.BooleanSetting AI;

    public static boolean $skidonion$9886979;

    public native void uk();

    static {
        NativeLoader.___(218, Panic.class);
        NativeRegistration.___218_10(Panic.class);
    }

    public native void uj();

    public Panic() {
        super((String) "Panic", (String) "紧急停止所有功能", mx.addon.module.Category.Combat);
        this.aU((String) "紧急停止所有功能");
        this.AI = this.bA(new mx.addon.setting.BooleanSetting((String) "恢复启用", true));
        this.AJ = this.bx(new mx.addon.setting.StringSetting((String) "白名单", (String) "ClickGui,HUD,Offhand,IRC"));
    }

    private native boolean ui(mx.addon.module.Module module, List whitelistModules);

    @Override
    public void v() {
        this.AK.clear();
        List var1 = this.ug();
        String[] var2 = this.AJ.ab().split((String) ",");
        ArrayList var3 = new ArrayList();
        for (String var7 : var2) {
            var3.add(var7.trim().toLowerCase());
        }
        for (mx.addon.module.Module var9 : (java.lang.Iterable<mx.addon.module.Module>) (var1)) {
            if (var9 != this && !this.ui(var9, var3) && var9.bb()) {
                this.AK.add(var9);
                var9.bl();
            }
        }
        this.bm("§c已紧急停止 " + this.AK.size() + " 个功能");
    }

    @Override
    public void z() {
        if (this.AI.u() && !this.AK.isEmpty()) {
            int var1 = 0;
            for (mx.addon.module.Module var3 : (java.lang.Iterable<mx.addon.module.Module>) (this.AK)) {
                if (var3.bc()) {
                    var3.bk();
                    var1++;
                }
            }
            this.bm("§a已恢复 " + var1 + " 个功能");
        }
        this.AK.clear();
    }

    @Override
    public String ak() {
        return this.AK.isEmpty() ? (String) "" : this.AK.size() + "";
    }

    private native mx.addon.module.Module uh(String moduleName);

    private native List ug();

    private static native Object ul(char var0);
}
