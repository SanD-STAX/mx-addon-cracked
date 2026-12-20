/*
 * [去混淆] 原类: a.a.a.a.b.e.a
 * [去混淆] 新类: mx.addon.render.NamedToggle
 * [去混淆] 运行语义名: NamedToggle（helper；依据: name/enabled value object used in RenderSupport03 set）
 * [去混淆] 角色: RenderSupport helper
 */
package mx.addon.render;

import java.util.Objects;

public class NamedToggle {

    private final String a;

    private boolean b;

    public boolean c() {
        return this.b;
    }

    @Override
    public boolean equals(Object object) {
        return object instanceof NamedToggle var2 ? Objects.equals(this.a, var2.a) : false;
    }

    public NamedToggle(String name) {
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
