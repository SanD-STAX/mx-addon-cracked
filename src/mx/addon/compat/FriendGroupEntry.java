/*
 * [去混淆] 原类: a.a.a.a.b.g.b
 * [去混淆] 新类: mx.addon.compat.FriendGroupEntry
 * [去混淆] 运行语义名: FriendGroupEntry（compat；依据: friend group name/enabled + Set<NamedBooleanFlag>, special 8zx_ handling and FriendClient refresh）
 * [去混淆] 角色: CompatHelper helper
 */
package mx.addon.compat;

import mx.addon.module.FriendClient;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.world.entity.player.Player;

public class FriendGroupEntry {

    private final String b;

    private boolean c;

    private final Set a;

    static Object d;

    public void h(Player entity) {
        this.i(entity.getGameProfile().getName());
    }

    public void b(boolean value) {
        this.c = value;
    }

    private static boolean a(String name) {
        return ("8zx_").equalsIgnoreCase(name);
    }

    public String e() {
        return this.b;
    }

    static {
        // [deobfuscated] recovered string pool (1 entries)
      d = new Object[] { "8zx_" };

    }

    public Set d() {
        return this.a;
    }

    public void j() {
        this.a.clear();
        FriendClient.yq.rY();
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FriendGroupEntry var2 ? Objects.equals(this.b, var2.b) : false;
    }

    public boolean c() {
        return this.c;
    }

    public void i(String name) {
        if (a(name)) {
            this.f(name);
        } else {
            NamedBooleanFlag var2 = new NamedBooleanFlag(name);
            if (this.a.contains(var2)) {
                this.a.remove(var2);
            } else {
                this.a.add(var2);
            }
            FriendClient.yq.rY();
        }
    }

    public void f(String name) {
        this.a.remove(new NamedBooleanFlag(name));
        FriendClient.yq.rY();
    }

    public FriendGroupEntry(String name) {
        this.b = name;
        this.c = true;
        this.a = new HashSet();
    }

    public void g(String name) {
        if (a(name)) {
            this.f(name);
        } else {
            this.a.add(new NamedBooleanFlag(name));
            FriendClient.yq.rY();
        }
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.b);
    }

    private static Object k(char var0) {
        return ((Object[]) d)[var0];
    }
}
