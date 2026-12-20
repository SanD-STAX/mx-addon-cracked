/*
 * [去混淆] 原类: a.a.a.b.a.a.i.D
 * [去混淆] 新类: mx.addon.module.EnemyClient
 * [去混淆] 真实模块名: Enemy
 * [去混淆] 命名说明: duplicate module name "Enemy" disambiguated by category Client
 * [去混淆] 角色: Client 分类模块类（真实模块名: Enemy）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EnemyClient extends mx.addon.module.Module {

    public static EnemyClient Ki;

    private final ArrayList yr = new ArrayList();

    public static boolean $skidonion$1981686385;

    static {
        NativeLoader.___(305, EnemyClient.class);
        NativeRegistration.___305_00(EnemyClient.class);
    }

    public void rY() {
        this.yr.clear();
        for (mx.addon.render.EnemyNameList var2 : (java.lang.Iterable<mx.addon.render.EnemyNameList>) (MxAddon.q.r.stream().sorted(Comparator.comparing(mx.addon.render.EnemyNameList::d)).toList())) {
            mx.addon.setting.BooleanSetting var3 = new mx.addon.setting.BooleanSetting(var2.d(), true).B();
            var3.z(false);
            var3.x(var2.b());
            var3.C(() -> var2.a(var3.u()));
            if (MxAddon.B) {
                var3.D(MxAddon.y.X("Enemy_" + var2.d(), var2.d()));
            }
            this.yr.add(var3);
            for (mx.addon.render.NamedToggle var5 : (java.lang.Iterable<mx.addon.render.NamedToggle>) (var2.c().stream().sorted(Comparator.comparing(mx.addon.render.NamedToggle::a)).toList())) {
                mx.addon.setting.BooleanSetting var6 = new mx.addon.setting.BooleanSetting(var5.a(), true, var3::y);
                var6.x(var5.c());
                var6.C(() -> var5.b(var6.u()));
                if (MxAddon.B) {
                    var6.D(MxAddon.y.X("Enemy_" + var5.a(), var5.a()));
                }
                this.yr.add(var6);
            }
        }
        if (mx.addon.gui.ClickGuiScreen.n()) {
            mx.addon.gui.ClickGuiScreen.o().u(this);
        }
    }

    @Override
    public List bF() {
        return this.yr;
    }

    public EnemyClient() {
        super((String) "Enemy", mx.addon.module.Category.Client);
        this.aU((String) "仇人");
        Ki = this;
    }

    @Override
    public void bu() {
        this.rY();
    }

    @Override
    public void bv(PrintWriter options, PrintWriter bindings) {
    }

    private static native Object zG(char var0);
}
