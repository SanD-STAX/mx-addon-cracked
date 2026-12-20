/*
 * [去混淆] 原类: a.a.a.b.a.a.f.i
 * [去混淆] 新类: mx.addon.module.CrystalESPEntry
 * [去混淆] 运行语义名: CrystalESPEntry（module；依据: CrystalESP entry: EndCrystal + timestamp）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class CrystalESPEntry {

    public final EndCrystal q;

    public final long r;

    static {
        NativeLoader.___(115, CrystalESPEntry.class);
        NativeRegistration.___115_00(CrystalESPEntry.class);
    }

    public EndCrystal r() {
        return this.q;
    }

    public CrystalESPEntry(EndCrystal entity, long time) {
        this.q = entity;
        this.r = time;
    }

    public long s() {
        return this.r;
    }
}
