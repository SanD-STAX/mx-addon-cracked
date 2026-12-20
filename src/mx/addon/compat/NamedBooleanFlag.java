/*
 * [去混淆] 原类: a.a.a.a.b.g.d
 * [去混淆] 新类: mx.addon.compat.NamedBooleanFlag
 * [去混淆] 运行语义名: NamedBooleanFlag（compat；依据: name + enabled value object with equals/hashCode and accessors）
 * [去混淆] 角色: CompatHelper helper
 */
package mx.addon.compat;

import java.util.Objects;

public class NamedBooleanFlag {

    private final String a;

    private boolean b;

    public boolean c() {
        return this.b;
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof NamedBooleanFlag var2 ? Objects.equals(this.a, var2.a) : false;
    }

    public NamedBooleanFlag(String name) {
        this.a = name;
        this.b = true;
    }

    public String a() {
        return this.a;
    }

    public void b(boolean enabled) {
        this.b = enabled;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.a);
    }
}
