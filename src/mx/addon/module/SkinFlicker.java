/*
 * [去混淆] 原类: a.a.a.b.a.a.d.k
 * [去混淆] 新类: mx.addon.module.SkinFlicker
 * [去混淆] 真实模块名: SkinFlicker
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: SkinFlicker）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.util.Random;
import net.minecraft.world.entity.player.PlayerModelPart;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SkinFlicker extends mx.addon.module.Module {

    final Random lp;

    boolean qj;

    private final mx.addon.setting.BooleanSetting hat;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", mx.addon.module.SkinFlickerMode.dP));

    private final mx.addon.setting.BooleanSetting rightPantsLeg;

    private final mx.addon.setting.BooleanSetting cape = this.bA(new mx.addon.setting.BooleanSetting((String) "CAPE", true));

    private final mx.addon.setting.BooleanSetting jacket = this.bA(new mx.addon.setting.BooleanSetting((String) "JACKET", true));

    private final mx.addon.setting.BooleanSetting leftSleeve = this.bA(new mx.addon.setting.BooleanSetting((String) "LEFT_SLEEVE", true));

    private final mx.addon.setting.BooleanSetting leftPantsLeg;

    private final mx.addon.setting.BooleanSetting rightSleeve = this.bA(new mx.addon.setting.BooleanSetting((String) "RIGHT_SLEEVE", true));

    public static boolean $skidonion$1954335626;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.qj = !this.qj;
        for (PlayerModelPart var5 : PlayerModelPart.values()) {
            switch(var5.getBit()) {
                case 0:
                    if (!this.cape.u()) {
                        continue;
                    }
                    break;
                case 1:
                    if (!this.jacket.u()) {
                        continue;
                    }
                    break;
                case 2:
                    if (!this.leftSleeve.u()) {
                        continue;
                    }
                    break;
                case 3:
                    if (!this.rightSleeve.u()) {
                        continue;
                    }
                    break;
                case 4:
                    if (!this.leftPantsLeg.u()) {
                        continue;
                    }
                    break;
                case 5:
                    if (!this.rightPantsLeg.u()) {
                        continue;
                    }
                    break;
                case 6:
                    if (!this.hat.u()) {
                        continue;
                    }
            }
            boolean var6 = true;
            switch((SkinFlickerMode) this.mode.al()) {
                case dQ:
                    var6 = this.lp.nextBoolean();
                    break;
                case dP:
                    var6 = !Bh.options.isModelPartEnabled(var5);
                    break;
                case dR:
                    var6 = this.qj;
            }
            Bh.options.toggleModelPart(var5, var6);
        }
    }

    static {
        NativeLoader.___(139, SkinFlicker.class);
        NativeRegistration.___139_10(SkinFlicker.class);
    }

    public SkinFlicker() {
        super((String) "SkinFlicker", mx.addon.module.Category.Exploit);
        this.leftPantsLeg = this.bA(new mx.addon.setting.BooleanSetting((String) "LEFT_PANTS_LEG", true));
        this.rightPantsLeg = this.bA(new mx.addon.setting.BooleanSetting((String) "RIGHT_PANTS_LEG", true));
        this.hat = this.bA(new mx.addon.setting.BooleanSetting((String) "HAT", true));
        this.lp = new Random();
        this.qj = false;
        this.aU((String) "皮肤闪烁");
    }

    private static native Object a(char var0);
}
