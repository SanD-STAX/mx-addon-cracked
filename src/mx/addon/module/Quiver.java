/*
 * [去混淆] 原类: a.a.a.b.a.a.h.X
 * [去混淆] 新类: mx.addon.module.Quiver
 * [去混淆] 真实模块名: Quiver
 * [去混淆] 角色: Combat 分类模块类（真实模块名: Quiver）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Items;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Quiver extends mx.addon.module.Module {

    int Hp;

    private final mx.addon.setting.KeybindSetting activeKey;

    boolean Hm;

    boolean Ho;

    private final mx.addon.setting.BooleanSetting instantRotate = this.bA(new mx.addon.setting.BooleanSetting((String) "InstantRotate", true));

    private final mx.addon.setting.DoubleSetting time = this.bz(new mx.addon.setting.DoubleSetting((String) "Time", 0.11F, 0.0, 1.0, 0.01));

    private final mx.addon.setting.BooleanSetting onlyPress = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyPress", false));

    boolean Hn;

    public static boolean $skidonion$259533064;

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (this.activeKey.p()) {
            int var2;
            if (!this.Hn && !this.Ho && (var2 = mx.addon.nativebridge.NativeBridge03.pv(Items.BOW)) != -1) {
                this.Hp = Bh.player.getInventory().selected;
                mx.addon.nativebridge.NativeBridge03.zU(var2);
                Bh.options.keyUse.setDown(true);
                this.Ho = true;
                this.Hn = true;
            }
        } else {
            this.Hn = false;
        }
        if (this.Ho && (!Bh.options.keyUse.isDown() || mx.addon.nativebridge.NativeBridge02.bH() && Bh.player.getUseItem().getItem() != Items.BOW)) {
            mx.addon.nativebridge.NativeBridge03.zU(this.Hp);
            this.Ho = false;
        }
        if (this.Hm && (!this.onlyPress.u() || this.Ho) && BowItem.getPowerForTime(Bh.player.getTicksUsingItem()) >= this.time.O()) {
            if (this.instantRotate.u()) {
                MxAddon.m.Cn(MxAddon.m.MU, -90.0F);
            }
            Bh.options.keyUse.setDown(false);
            Bh.gameMode.releaseUsingItem(Bh.player);
            if (this.instantRotate.u()) {
                MxAddon.m.Ck();
            }
        }
    }

    @EventSubscribe
    public void L(mx.addon.event.RotationApplyEvent event) {
        if (this.Hm && !this.instantRotate.u()) {
            event.e(-90.0F);
        }
    }

    @Override
    public void v() {
        this.Hm = false;
    }

    public Quiver() {
        super((String) "Quiver", mx.addon.module.Category.Combat);
        this.activeKey = this.bC(new mx.addon.setting.KeybindSetting((String) "ActiveKey", -1));
        this.Hm = false;
        this.Hn = false;
        this.Ho = false;
        this.aU((String) "头顶射箭");
    }

    static {
        NativeLoader.___(262, Quiver.class);
        NativeRegistration.___262_40(Quiver.class);
    }

    private static native Object a(char var0);
}
