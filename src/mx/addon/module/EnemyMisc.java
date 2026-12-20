/*
 * [去混淆] 原类: a.a.a.b.a.a.b.D
 * [去混淆] 新类: mx.addon.module.EnemyMisc
 * [去混淆] 真实模块名: Enemy
 * [去混淆] 命名说明: duplicate module name "Enemy" disambiguated by category Misc
 * [去混淆] 角色: Misc 分类模块类（真实模块名: Enemy）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.EntityHitResult;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class EnemyMisc extends mx.addon.module.Module {

    public static EnemyMisc NQ;

    public static boolean $skidonion$185638982;

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            HitResult var1 = Bh.hitResult;
            Entity var2;
            if (var1 instanceof EntityHitResult && (var2 = ((EntityHitResult) var1).getEntity()) instanceof Player) {
                Player var3 = (Player) var2;
                MxAddon.q.N(var3);
            }
            this.bl();
        }
    }

    static {
        NativeLoader.___(344, EnemyMisc.class);
        NativeRegistration.___344_10(EnemyMisc.class);
    }

    public EnemyMisc() {
        super((String) "Enemy", mx.addon.module.Category.Misc);
        this.aU((String) "仇人标记");
        NQ = this;
    }

    private static native Object a(char var0);
}
