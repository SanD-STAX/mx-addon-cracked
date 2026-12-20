/*
 * [去混淆] 原类: a.a.a.b.a.a.g.q
 * [去混淆] 新类: mx.addon.module.ElytraReplace
 * [去混淆] 真实模块名: ElytraReplace
 * [去混淆] 角色: Movement 分类模块类（真实模块名: ElytraReplace）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ElytraItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ElytraReplace extends mx.addon.module.Module {

    private int nV;

    private final mx.addon.setting.DoubleSetting pressCount;

    private final mx.addon.setting.DoubleSetting pressDelay;

    private final mx.addon.setting.DoubleSetting durability = this.bz(new mx.addon.setting.DoubleSetting((String) "Durability", 10.0, 1.0, 50.0, 1.0).Z((String) "耐久阈值"));

    private final mx.addon.math.CooldownTimer O;

    public static ElytraReplace nR;

    public static boolean $skidonion$764525948;

    static {
        NativeLoader.___(118, ElytraReplace.class);
        NativeRegistration.___118_00(ElytraReplace.class);
    }

    @Override
    public void z() {
        this.nV = 0;
    }

    @Override
    public String ak() {
        return String.format((String) "%d", this.durability.Q());
    }

    @Override
    public void v() {
        this.nV = 0;
    }

    @EventSubscribe
    public void G(mx.addon.event.MinecraftTickEvent event) {
        if (!bG() && !event.s()) {
            if (this.nV > 0) {
                if (this.O.e(this.pressDelay.O())) {
                    Bh.options.keyJump.setDown(true);
                    this.nV--;
                    this.O.a();
                }
            } else if (Bh.player.isFallFlying()) {
                ItemStack var2 = Bh.player.getItemBySlot(EquipmentSlot.CHEST);
                if (var2.is(Items.ELYTRA) && ElytraItem.isFlyEnabled(var2)) {
                    int var3 = var2.getMaxDamage() - var2.getDamageValue();
                    if (var3 <= this.durability.Q()) {
                        this.nV = this.pressCount.Q();
                        this.O.a();
                    }
                }
            }
        }
    }

    public ElytraReplace() {
        super((String) "ElytraReplace", (String) "Detects low elytra durability and auto-presses space.", mx.addon.module.Category.Movement);
        this.pressCount = this.bz(new mx.addon.setting.DoubleSetting((String) "PressCount", 1.0, 0.0, 10.0, 1.0).Z((String) "按空格次数"));
        this.pressDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PressDelay", 50.0, 0.0, 500.0, 10.0).X((String) "ms").Z((String) "按键间隔"));
        this.O = new mx.addon.math.CooldownTimer();
        this.aU((String) "鞘翅替换");
        nR = this;
    }

    private static native Object a(char var0);
}
