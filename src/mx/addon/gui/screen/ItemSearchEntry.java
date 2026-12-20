/*
 * [去混淆] 原类: a.a.a.b.c.f.a.b
 * [去混淆] 新类: mx.addon.gui.screen.ItemSearchEntry
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.screen;

import net.minecraft.world.item.Item;

class ItemSearchEntry {

    public final float K;

    public final float J;

    public final String M;

    public final Item L;

    public Item S() {
        return this.L;
    }

    public float R() {
        return this.K;
    }

    public float Q() {
        return this.J;
    }

    public String T() {
        return this.M;
    }

    public ItemSearchEntry(float id, float offset, Item item, String key) {
        this.J = id;
        this.K = offset;
        this.L = item;
        this.M = key;
    }
}
