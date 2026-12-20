/*
 * [去混淆] 原类: a.a.a.b.a
 * [去混淆] 新类: mx.addon.module.NamedObject
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

public class NamedObject implements mx.addon.render.MinecraftHolder {

    private final String fy;

    public String gR() {
        return this.fy;
    }

    public NamedObject(String name) {
        this.fy = name;
    }
}
