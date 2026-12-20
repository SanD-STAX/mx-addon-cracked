/*
 * [去混淆] 原类: a.a.a.b.a.a.f.D
 * [去混淆] 新类: mx.addon.module.Tracers
 * [去混淆] 真实模块名: Tracers
 * [去混淆] 角色: Render 分类模块类（真实模块名: Tracers）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Tracers extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting shulkerBox;

    private final mx.addon.setting.ColorSetting enemy;

    private final mx.addon.setting.ColorSetting chest;

    private final mx.addon.setting.ColorSetting player;

    private final mx.addon.setting.ColorSetting enderChest;

    private final mx.addon.setting.ColorSetting item = this.by(new mx.addon.setting.ColorSetting((String) "Item", new Color(255, 255, 255, 100)).f(true));

    public static boolean $skidonion$2122732014;

    @Override
    public void M(PoseStack matrixStack) {
        Bh.options.bobView().set(false);
        if (this.item.f || this.player.f) {
            for (Entity var3 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                if (var3 instanceof ItemEntity && this.item.f) {
                    this.Ex(var3.position(), this.item.a());
                } else if (var3 instanceof Player && this.player.f && var3 != Bh.player) {
                    this.Ex(var3.position(), this.player.a());
                }
            }
        }
        for (BlockEntity var4 : (java.lang.Iterable<BlockEntity>) (mx.addon.world.WorldUtils06.Ju())) {
            if (var4 instanceof ChestBlockEntity && this.chest.f) {
                this.Ex(var4.getBlockPos().getCenter(), this.chest.a());
            } else if (var4 instanceof EnderChestBlockEntity && this.enderChest.f) {
                this.Ex(var4.getBlockPos().getCenter(), this.enderChest.a());
            } else if (var4 instanceof ShulkerBoxBlockEntity && this.shulkerBox.f) {
                this.Ex(var4.getBlockPos().getCenter(), this.shulkerBox.a());
            }
        }
    }

    public Tracers() {
        super((String) "Tracers", mx.addon.module.Category.Render);
        this.player = this.by(new mx.addon.setting.ColorSetting((String) "Player", new Color(255, 255, 255, 100)).f(true));
        this.enemy = this.by(new mx.addon.setting.ColorSetting((String) "Enemy", new Color(255, 0, 0, 100)).f(true)).h((String) "敌人");
        this.chest = this.by(new mx.addon.setting.ColorSetting((String) "Chest", new Color(255, 255, 255, 100)).f(false));
        this.enderChest = this.by(new mx.addon.setting.ColorSetting((String) "EnderChest", new Color(255, 100, 255, 100)).f(false));
        this.shulkerBox = this.by(new mx.addon.setting.ColorSetting((String) "ShulkerBox", new Color(15, 255, 255, 100)).f(false));
        this.aU((String) "追踪者");
    }

    static {
        NativeLoader.___(360, Tracers.class);
        NativeRegistration.___360_20(Tracers.class);
    }

    private void Ex(Vec3 pos, Color color) {
        mx.addon.render.WorldRenderHelper.Du(pos, Bh.gameRenderer.getMainCamera().getPosition().add(Vec3.directionFromRotation(Bh.player.getViewXRot(Bh.getTimer().getGameTimeDeltaPartialTick(true)), Bh.player.getViewYRot(Bh.getTimer().getGameTimeDeltaPartialTick(true))).scale(0.2)), color);
    }

    private static native Object Ey(char var0);
}
