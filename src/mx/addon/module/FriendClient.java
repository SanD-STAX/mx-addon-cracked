/*
 * [去混淆] 原类: a.a.a.b.a.a.i.t
 * [去混淆] 新类: mx.addon.module.FriendClient
 * [去混淆] 真实模块名: Friend
 * [去混淆] 命名说明: duplicate module name "Friend" disambiguated by category Client
 * [去混淆] 角色: Client 分类模块类（真实模块名: Friend）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FriendClient extends mx.addon.module.Module {

    public static FriendClient yq;

    private final ArrayList yr = new ArrayList();

    public static boolean $skidonion$394398739;

    static {
        NativeLoader.___(184, FriendClient.class);
        NativeRegistration.___184_00(FriendClient.class);
    }

    public void rY() {
        this.yr.clear();
        for (mx.addon.compat.FriendGroupEntry var2 : (java.lang.Iterable<mx.addon.compat.FriendGroupEntry>) (MxAddon.p.B.stream().sorted(Comparator.comparing(mx.addon.compat.FriendGroupEntry::e)).toList())) {
            mx.addon.setting.BooleanSetting var3 = new mx.addon.setting.BooleanSetting(var2.e(), true).B();
            var3.z(false);
            var3.x(var2.c());
            var3.C(() -> var2.b(var3.u()));
            if (MxAddon.B) {
                var3.D(MxAddon.y.X("Friend_" + var2.e(), var2.e()));
            }
            this.yr.add(var3);
            for (mx.addon.compat.NamedBooleanFlag var5 : (java.lang.Iterable<mx.addon.compat.NamedBooleanFlag>) (var2.d().stream().sorted(Comparator.comparing(mx.addon.compat.NamedBooleanFlag::a)).toList())) {
                mx.addon.setting.BooleanSetting var6 = new mx.addon.setting.BooleanSetting(var5.a(), true, var3::y);
                var6.x(var5.c());
                var6.C(() -> var5.b(var6.u()));
                if (MxAddon.B) {
                    var6.D(MxAddon.y.X("Friend_" + var5.a(), var5.a()));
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

    public FriendClient() {
        super((String) "Friend", mx.addon.module.Category.Client);
        this.aU((String) "好友");
        yq = this;
    }

    @Override
    public void bu() {
        this.rY();
    }

    @Override
    public void bv(PrintWriter options, PrintWriter bindings) {
    }

    private static native Object sb(char var0);
}
