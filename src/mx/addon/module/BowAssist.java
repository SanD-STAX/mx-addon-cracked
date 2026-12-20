/*
 * [去混淆] 原类: a.a.a.b.a.a.h.P
 * [去混淆] 新类: mx.addon.module.BowAssist
 * [去混淆] 真实模块名: BowAssist
 * [去混淆] 角色: Combat 分类模块类（真实模块名: BowAssist）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BowAssist extends mx.addon.module.Module {

    private BlockPos Dj;

    private final mx.addon.setting.BooleanSetting arrowSwitch;

    private final mx.addon.setting.BooleanSetting head;

    private final mx.addon.setting.EnumSetting prefer;

    private final mx.addon.setting.BooleanSetting onlyNoMove;

    private final mx.addon.setting.BooleanSetting attack;

    private final mx.addon.setting.BooleanSetting onlySneak;

    private int Di;

    private final mx.addon.setting.BooleanSetting effectCheck;

    private final mx.addon.setting.DoubleSetting minDelay;

    private final mx.addon.setting.DoubleSetting predictTicks;

    private final mx.addon.setting.BooleanSetting usingPause;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.BooleanSetting crystal;

    private final mx.addon.setting.BooleanSetting surround;

    private final mx.addon.math.CooldownTimer Dk;

    private final mx.addon.setting.BooleanSetting protect;

    private final mx.addon.setting.BooleanSetting autoShoot;

    private final mx.addon.setting.BooleanSetting afterDrop;

    private final mx.addon.setting.DoubleSetting minDamage;

    private final mx.addon.setting.BooleanSetting aimAssist;

    private final mx.addon.setting.BooleanSetting crossbow;

    private final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", BowAssistPage.bg));

    public static boolean $skidonion$997544537;

    private native Iterable vZ();

    private native ArrayList vW();

    @Override
    public void am() {
        if (this.crossbow.u()) {
            int var1 = mx.addon.nativebridge.NativeBridge03.Ap(item -> item.getItem() == Items.CROSSBOW && CrossbowItem.isCharged(item));
            if (var1 == -1) {
                return;
            }
            if (this.autoShoot.u() && (!this.usingPause.u() || !Bh.player.isUsingItem())) {
                if (!this.Dk.e(this.minDelay.O())) {
                    return;
                }
                this.Dk.a();
                float[] var2 = this.wd(-1);
                if (var2 == null) {
                    return;
                }
                int var3 = Bh.player.getInventory().selected;
                mx.addon.nativebridge.NativeBridge03.zS(var1, var3);
                MxAddon.m.Cn(var2[0], var2[1]);
                bI(id -> new ServerboundUseItemPacket(InteractionHand.MAIN_HAND, id, MxAddon.m.CM(), MxAddon.m.CO()));
                mx.addon.nativebridge.NativeBridge03.zS(var1, var3);
                if (this.afterDrop.u() && mx.addon.nativebridge.NativeBridge03.yV(Items.CROSSBOW) > 1) {
                    mx.addon.nativebridge.NativeBridge03.zY(var1);
                }
            }
        }
    }

    private native Player wa();

    private native boolean pk(BlockPos pos);

    @Override
    public void v() {
        this.Di = 0;
        this.Dj = null;
    }

    private native List vY();

    private native float[] wd(int mode_id);

    public native ItemStack wb(ItemStack crossbowStack);

    private native void vV();

    private native boolean vX(BlockPos pos);

    @EventSubscribe
    private void C(mx.addon.event.PacketSendEvent event) {
        if (!bG()) {
            if (this.arrowSwitch.u() && event.o() instanceof ServerboundPlayerActionPacket var3 && var3.getAction() == Action.RELEASE_USE_ITEM && (Bh.player.getUseItem().getItem() == Items.BOW || Bh.player.getMainHandItem().getItem() == Items.CROSSBOW)) {
                this.vV();
            }
        }
    }

    @EventSubscribe
    private void vU(mx.addon.event.EntityAddEvent event) {
        if (this.crystal.u()) {
            if (event.h() instanceof EndCrystal) {
                boolean var2 = this.pk(event.h().blockPosition());
                boolean var3 = !this.pk(this.Dj);
                boolean var4 = this.Dj == null || Bh.player.distanceToSqr(event.h()) < Bh.player.distanceToSqr(this.Dj.getCenter());
                if (var2 && (var3 || var4)) {
                    this.Dj = event.h().blockPosition();
                }
            }
        }
    }

    private native BowAssistPrefer we();

    static {
        NativeLoader.___(238, BowAssist.class);
        NativeRegistration.___238_350(BowAssist.class);
    }

    public native boolean wf(BlockPos pos);

    @EventSubscribe
    public void vT(mx.addon.event.RotationRequestEvent event) {
        if (this.aimAssist.u()) {
            BowAssistPrefer var2 = this.we();
            if (var2 != null) {
                boolean var3 = Bh.player.getMainHandItem().getItem() == Items.CROSSBOW && CrossbowItem.isCharged(Bh.player.getMainHandItem()) && (!this.autoShoot.u() || var2 == BowAssistPrefer.fc);
                boolean var4 = Bh.player.getUseItem().getItem() == Items.BOW;
                if (var3 || var4) {
                    float[] var5 = this.wd(var2 == BowAssistPrefer.fb ? 0 : 1);
                    if (var5 != null) {
                        event.h(var5[0], var5[1], 0.05F, 1.0F);
                    }
                }
            }
        }
    }

    private native float[] wc(Player target);

    public BowAssist() {
        super((String) "BowAssist", mx.addon.module.Category.Combat);
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 4.0, 1.0, 6.0, 0.5, () -> this.page.aq(BowAssistPage.bg))).Z((String) "范围");
        this.crossbow = this.bA(new mx.addon.setting.BooleanSetting((String) "Crossbow", true, () -> this.page.aq(BowAssistPage.bg))).B().D((String) "弩");
        this.autoShoot = this.bA(new mx.addon.setting.BooleanSetting((String) "Auto Shoot", true, () -> this.page.aq(BowAssistPage.bg) && this.crossbow.y())).D((String) "自动射击").B();
        this.minDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "MinDelay", 100.0, 0.0, 1000.0, 1.0, () -> this.page.aq(BowAssistPage.bg) && this.autoShoot.y())).Z((String) "最小延迟").X((String) "ms");
        this.afterDrop = this.bA(new mx.addon.setting.BooleanSetting((String) "AfterDrop", false, () -> this.page.aq(BowAssistPage.bg) && this.autoShoot.y())).D((String) "丢弃");
        this.usingPause = this.bA(new mx.addon.setting.BooleanSetting((String) "Using Pause", true, () -> this.page.aq(BowAssistPage.bg))).D((String) "使用暂停");
        this.aimAssist = this.bA(new mx.addon.setting.BooleanSetting((String) "Aim Assist", true, () -> this.page.aq(BowAssistPage.bg))).B().D((String) "辅助瞄准");
        this.prefer = this.bB(new mx.addon.setting.EnumSetting((String) "Prefer", BowAssistPrefer.fc, () -> this.page.aq(BowAssistPage.bg))).ap((String) "优先");
        this.attack = this.bA(new mx.addon.setting.BooleanSetting((String) "Attack", true, () -> this.page.aq(BowAssistPage.bh))).D((String) "攻击");
        this.predictTicks = this.bz(new mx.addon.setting.DoubleSetting((String) "Predict Ticks", 8.0, 0.0, 20.0, 1.0, () -> this.page.aq(BowAssistPage.bh))).Z((String) "预测时间");
        this.arrowSwitch = this.bA(new mx.addon.setting.BooleanSetting((String) "Arrow Switch", true, () -> this.page.aq(BowAssistPage.bh))).D((String) "药箭切换");
        this.effectCheck = this.bA(new mx.addon.setting.BooleanSetting((String) "Effect Check", true, () -> this.page.aq(BowAssistPage.bh))).D((String) "效果检查");
        this.protect = this.bA(new mx.addon.setting.BooleanSetting((String) "Protect", true, () -> this.page.aq(BowAssistPage.bi))).D((String) "防御");
        this.crystal = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystal", true, () -> this.page.aq(BowAssistPage.bi))).D((String) "水晶").B();
        this.minDamage = this.bz(new mx.addon.setting.DoubleSetting((String) "MinDamage", 8.0, 0.0, 30.0, 0.5, () -> this.page.aq(BowAssistPage.bi) && this.crystal.y())).Z((String) "最小伤害");
        this.surround = this.bA(new mx.addon.setting.BooleanSetting((String) "Surround", true, () -> this.page.aq(BowAssistPage.bi))).D((String) "环绕");
        this.head = this.bA(new mx.addon.setting.BooleanSetting((String) "Head", true, () -> this.page.aq(BowAssistPage.bi))).D((String) "头");
        this.onlyNoMove = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyNoMove", true, () -> this.page.aq(BowAssistPage.bi))).D((String) "仅不动");
        this.onlySneak = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlySneak", true, () -> this.page.aq(BowAssistPage.bi))).D((String) "仅潜行");
        this.Di = 0;
        this.Dj = null;
        this.Dk = new mx.addon.math.CooldownTimer();
        this.aU((String) "弓辅助");
    }

    private static native Object wo(char var0);
}
