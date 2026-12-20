/*
 * [去混淆] 原类: a.a.a.a.b.e.b
 * [去混淆] 新类: mx.addon.render.EnemyNameList
 * [去混淆] 运行语义名: EnemyNameList（helper；依据: named set of enemy player names with add/remove/update and EnemyClient refresh）
 * [去混淆] 角色: RenderSupport helper
 */
package mx.addon.render;

import mx.addon.module.EnemyClient;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.world.entity.player.Player;

public class EnemyNameList {

    private final String b;

    private boolean c;

    private final Set a;

    @Override
    public boolean equals(Object o) {
        return o instanceof EnemyNameList var2 ? Objects.equals(this.b, var2.b) : false;
    }

    public void f(String name) {
        this.a.add(new NamedToggle(name));
        EnemyClient.Ki.rY();
    }

    public void i() {
        this.a.clear();
        EnemyClient.Ki.rY();
    }

    public String d() {
        return this.b;
    }

    public EnemyNameList(String name) {
        this.b = name;
        this.c = true;
        this.a = new HashSet();
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.b);
    }

    public Set c() {
        return this.a;
    }

    public void a(boolean value) {
        this.c = value;
    }

    public void e(String name) {
        this.a.remove(new NamedToggle(name));
        EnemyClient.Ki.rY();
    }

    public void h(String name) {
        NamedToggle var2 = new NamedToggle(name);
        if (this.a.contains(var2)) {
            this.a.remove(var2);
        } else {
            this.a.add(var2);
        }
        EnemyClient.Ki.rY();
    }

    public boolean b() {
        return this.c;
    }

    public void g(Player entity) {
        this.h(entity.getGameProfile().getName());
    }
}
