/*
 * [去混淆] 原类: a.a.a.b.a.a.b.l
 * [去混淆] 新类: mx.addon.module.AutoDupe
 * [去混淆] 真实模块名: AutoDupe
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoDupe）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.network.protocol.game.ServerboundPlayerInputPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoDupe extends mx.addon.module.Module {

    int oY;

    Donkey oV;

    private final mx.addon.setting.DoubleSetting delay;

    Set oT;

    Queue oS;

    mx.addon.math.CooldownTimer oO;

    final int oM;

    private final mx.addon.setting.DoubleSetting ac;

    BlockPos oQ;

    Donkey oX;

    Set oU;

    Donkey oW;

    mx.addon.math.CooldownTimer bO;

    private final mx.addon.setting.DoubleSetting timeout;

    AABB oR;

    mx.addon.math.CooldownTimer oN;

    AutoDupeStage oP;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5, 1, 8)).Z((String) "范围");

    public static boolean $skidonion$1875858665;

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            this.oQ = Bh.player.blockPosition();
            this.oR = new AABB(-this.range.Q(), -1.5, -this.range.Q(), this.range.Q(), 1.5, this.range.Q()).move(this.oQ);
            this.oU.addAll(Bh.level.getEntities(EntityType.DONKEY, this.oR, AbstractHorse::isTamed));
            this.oS.addAll(this.oU);
            this.oP = AutoDupeStage.hX;
        }
    }

    private native boolean ni(Donkey donkey);

    @Override
    public void am() {
        if (this.bO.e(this.ng())) {
            this.bO.a();
            switch(this.oP) {
                case if_:
                    this.oN.a();
                    this.oP = AutoDupeStage.hY;
                    break;
                case hZ:
                    if (this.oU.size() < 2) {
                        mx.addon.manager.CommandManager.bm((String) "Not enough donkey to dupe");
                        this.bl();
                        return;
                    }
                    if (this.oS.size() < 2) {
                        this.oP = AutoDupeStage.ij;
                        return;
                    }
                    this.oV = (Donkey) this.oS.poll();
                    this.oW = (Donkey) this.oS.poll();
                    this.oP = AutoDupeStage.hZ;
                    break;
                case hX:
                    int var11 = mx.addon.nativebridge.NativeBridge03.pv(Items.ENCHANTED_GOLDEN_APPLE);
                    if (var11 == -1) {
                        mx.addon.manager.CommandManager.bm((String) "No apples found");
                        this.bl();
                        return;
                    }
                    if (Bh.player.getMainHandItem().getItem() != Items.ENCHANTED_GOLDEN_APPLE) {
                        mx.addon.nativebridge.NativeBridge03.zU(var11);
                    }
                    this.oP = AutoDupeStage.ia;
                    break;
                case ic:
                    if (!this.ni(this.oV)) {
                        this.oP = AutoDupeStage.hY;
                        return;
                    }
                    if (Bh.player.getMainHandItem().getItem() != Items.ENCHANTED_GOLDEN_APPLE) {
                        this.oP = AutoDupeStage.hZ;
                        return;
                    }
                    if (Bh.player.distanceTo(this.oV) > 3.0F) {
                        mx.addon.compat.BaritoneBridge.mC(this.oV.blockPosition());
                        return;
                    }
                    this.nj(this.oV);
                    this.oT.add(this.oV);
                    this.oV = null;
                    this.oP = AutoDupeStage.ib;
                    break;
                case ib:
                    if (!this.ni(this.oW)) {
                        this.oP = AutoDupeStage.hY;
                        return;
                    }
                    if (Bh.player.getMainHandItem().getItem() != Items.ENCHANTED_GOLDEN_APPLE) {
                        this.oP = AutoDupeStage.hZ;
                        return;
                    }
                    if (Bh.player.distanceTo(this.oW) > 3.0F) {
                        mx.addon.compat.BaritoneBridge.mC(this.oW.blockPosition());
                        return;
                    }
                    this.nj(this.oW);
                    this.oT.add(this.oW);
                    this.oW = null;
                    this.oO.a();
                    this.oP = AutoDupeStage.ic;
                    break;
                case ih:
                    if (this.oO.d(this.timeout.O())) {
                        this.oP = AutoDupeStage.hY;
                    }
                    List var10 = Bh.level.getEntities(EntityType.DONKEY, this.oR, AgeableMob::isBaby);
                    if (var10.isEmpty()) {
                        return;
                    }
                    this.oX = (Donkey) var10.getFirst();
                    this.oY = 0;
                    this.oP = AutoDupeStage.id;
                    break;
                case ii:
                    if (this.oX.isDeadOrDying()) {
                        this.oP = AutoDupeStage.hY;
                        this.oX = null;
                        return;
                    }
                    if (Bh.player.getMainHandItem().getItem() != Items.ENCHANTED_GOLDEN_APPLE) {
                        this.oP = AutoDupeStage.hZ;
                        return;
                    }
                    if (Bh.player.distanceTo(this.oX) > 3.0F) {
                        mx.addon.compat.BaritoneBridge.mC(this.oX.blockPosition());
                        return;
                    }
                    if (this.oY < 32) {
                        this.nj(this.oX);
                        this.oY++;
                    }
                    if (!this.oX.isBaby()) {
                        this.oP = AutoDupeStage.ie;
                    }
                    break;
                case ia:
                    if (!Bh.player.isHandsBusy()) {
                        int var8 = mx.addon.nativebridge.NativeBridge03.pv(Items.AIR);
                        if (var8 == -1) {
                            byte var9 = 0;
                            mx.addon.nativebridge.NativeBridge03.zU(var9);
                            mx.addon.nativebridge.NativeBridge03.zY(mx.addon.nativebridge.NativeBridge05.If(var9));
                        } else {
                            mx.addon.nativebridge.NativeBridge03.zU(var8);
                        }
                        this.nj(this.oX);
                    }
                    if (!this.oX.isTamed()) {
                        return;
                    }
                    if (Bh.player.isPassenger()) {
                        Bh.getConnection().send(new ServerboundPlayerInputPacket(0.0F, 0.0F, false, true));
                        Bh.player.removeVehicle();
                    }
                    this.oP = AutoDupeStage.if_;
                    break;
                case ig:
                    int var7 = mx.addon.nativebridge.NativeBridge03.pv(Items.CHEST);
                    if (var7 == -1) {
                        mx.addon.manager.CommandManager.bm((String) "No chest found");
                        this.bl();
                        return;
                    }
                    if (Bh.player.getMainHandItem().getItem() != Items.CHEST) {
                        mx.addon.nativebridge.NativeBridge03.zU(var7);
                    }
                    this.nj(this.oX);
                    this.oP = AutoDupeStage.ig;
                    break;
                case id:
                    if (Bh.player.isPassenger()) {
                        Bh.player.sendOpenInventory();
                        this.oY = 0;
                        this.oP = AutoDupeStage.ih;
                        return;
                    }
                    int var5 = mx.addon.nativebridge.NativeBridge03.pv(Items.AIR);
                    if (var5 == -1) {
                        byte var6 = 0;
                        mx.addon.nativebridge.NativeBridge03.zU(var6);
                        mx.addon.nativebridge.NativeBridge03.zY(mx.addon.nativebridge.NativeBridge05.If(var6));
                    } else {
                        mx.addon.nativebridge.NativeBridge03.zU(var5);
                    }
                    this.nj(this.oX);
                    break;
                case hY:
                    if (this.oY > 15) {
                        Bh.getConnection().send(new ServerboundPlayerInputPacket(0.0F, 0.0F, false, true));
                        Bh.player.removeVehicle();
                        this.oP = AutoDupeStage.ii;
                        return;
                    }
                    for (int var4 = 0; var4 < 36; var4++) {
                        if (mx.addon.nativebridge.NativeBridge03.Aa(var4).getItem() instanceof BlockItem var3 && var3.getBlock() instanceof ShulkerBoxBlock) {
                            Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, mx.addon.nativebridge.NativeBridge05.If(var4), 0, ClickType.QUICK_MOVE, Bh.player);
                            this.oY++;
                            return;
                        }
                    }
                    this.oY = 999;
                    break;
                case ie:
                    if (this.oX.isDeadOrDying()) {
                        this.oX = null;
                        this.oP = AutoDupeStage.hY;
                        return;
                    }
                    int var1 = mx.addon.nativebridge.NativeBridge03.Ad(x -> x.getItem() instanceof AxeItem || x.getItem() instanceof SwordItem);
                    if (var1 == -1) {
                        mx.addon.manager.CommandManager.bm((String) "No weapon found");
                        this.bl();
                        return;
                    }
                    if (!(Bh.player.getMainHandItem().getItem() instanceof AxeItem) && !(Bh.player.getMainHandItem().getItem() instanceof SwordItem)) {
                        mx.addon.nativebridge.NativeBridge03.zU(var1);
                    }
                    mx.addon.compat.BaritoneBridge.mC(this.oX.blockPosition());
                    MxAddon.m.Co(this.oX.position());
                    Bh.gameMode.attack(Bh.player, this.oX);
                    break;
                case ij:
                    if (!this.oN.d(330.0)) {
                        return;
                    }
                    this.oS.addAll(this.oT);
                    this.oT.clear();
                    this.oP = AutoDupeStage.hY;
            }
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        Color var2 = new Color(255, 0, 0, 90);
        Color var3 = new Color(255, 255, 0, 90);
        Color var4 = new Color(0, 255, 0, 90);
        for (Entity var6 : (java.lang.Iterable<Entity>) (this.oS)) {
            mx.addon.render.WorldRenderHelper.Dq(matrixStack, var6.getBoundingBox(), var2, var2.darker());
        }
        for (Entity var8 : (java.lang.Iterable<Entity>) (this.oT)) {
            mx.addon.render.WorldRenderHelper.Dq(matrixStack, var8.getBoundingBox(), var3, var3.darker());
        }
        if (this.oX != null) {
            mx.addon.render.WorldRenderHelper.Dq(matrixStack, this.oX.getBoundingBox(), var4, var4.darker());
        }
    }

    static {
        NativeLoader.___(128, AutoDupe.class);
        NativeRegistration.___128_50(AutoDupe.class);
    }

    private native void nj(Donkey donkey);

    @Override
    public void z() {
        this.oT.clear();
        this.oS.clear();
        this.oU.clear();
        this.oV = null;
        this.oW = null;
        this.oX = null;
        mx.addon.compat.BaritoneBridge.mE();
    }

    private native boolean nh();

    native int ng();

    @Override
    public String ak() {
        return this.oP != null ? this.oP.name() + (this.oP == AutoDupeStage.ij ? String.format((String) " %ds", 330L - this.oN.b() / 1000L) : (String) "") : (String) "";
    }

    public AutoDupe() {
        super((String) "AutoDupe", mx.addon.module.Category.Misc);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100, 0, 1000).X((String) "ms")).Z((String) "延迟");
        this.ac = this.bz(new mx.addon.setting.DoubleSetting((String) "AC", 700, 0, 3000)).X((String) "ms").Z((String) "攻击冷却");
        this.timeout = this.bz(new mx.addon.setting.DoubleSetting((String) "Timeout", 15, 0, 30)).X((String) "s").Z((String) "繁殖超时");
        this.oM = 330;
        this.bO = new mx.addon.math.CooldownTimer();
        this.oN = new mx.addon.math.CooldownTimer();
        this.oO = new mx.addon.math.CooldownTimer();
        this.oS = new LinkedList();
        this.oT = new HashSet();
        this.oU = new HashSet();
        this.aU((String) "自动驴刷");
    }

    private static native Object nl(char var0);
}
