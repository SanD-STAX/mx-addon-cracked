/*
 * [去混淆] 原类: a.a.a.b.a.a.f.I
 * [去混淆] 新类: mx.addon.module.Trajectories
 * [去混淆] 真实模块名: Trajectories
 * [去混淆] 角色: Render 分类模块类（真实模块名: Trajectories）
 */
package mx.addon.module;

import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.ThrownExperienceBottle;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.core.Holder;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Trajectories extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting pearl;

    private final mx.addon.setting.ColorSetting arrow;

    private final mx.addon.setting.ColorSetting hand = this.by(new mx.addon.setting.ColorSetting((String) "Hand", new Color(255, 255, 255, 255)).f(true));

    static PoseStack qk;

    private final mx.addon.setting.ColorSetting xp;

    public static boolean $skidonion$1884140989;

    private void FC(Item item, float yaw, double x, double y, double z) {
        y = y + Bh.player.getEyeHeight(Bh.player.getPose()) - 0.1000000014901161;
        if (item == Bh.player.getMainHandItem().getItem()) {
            x -= Mth.cos(yaw / 180.0F * (float) Math.PI) * 0.16F;
            z -= Mth.sin(yaw / 180.0F * (float) Math.PI) * 0.16F;
        } else {
            x += Mth.cos(yaw / 180.0F * (float) Math.PI) * 0.16F;
            z += Mth.sin(yaw / 180.0F * (float) Math.PI) * 0.16F;
        }
        float var9 = this.FE(item);
        double var10 = -Mth.sin(yaw / 180.0F * (float) Math.PI) * Mth.cos(Bh.player.getXRot() / 180.0F * (float) Math.PI) * var9;
        double var12 = -Mth.sin((Bh.player.getXRot() - this.FG(item)) / 180.0F * 3.141593F) * var9;
        double var14 = Mth.cos(yaw / 180.0F * (float) Math.PI) * Mth.cos(Bh.player.getXRot() / 180.0F * (float) Math.PI) * var9;
        float var16 = Bh.player.getTicksUsingItem() / 20.0F;
        var16 = (var16 * var16 + var16 * 2.0F) / 3.0F;
        if (var16 > 1.0F) {
            var16 = 1.0F;
        }
        float var17 = Mth.sqrt((float) (var10 * var10 + var12 * var12 + var14 * var14));
        var10 /= var17;
        var12 /= var17;
        var14 /= var17;
        float var18 = (item instanceof BowItem ? var16 * 2.0F : (item instanceof CrossbowItem ? 2.2F : 1.0F)) * this.FF(item);
        var10 *= var18;
        var12 *= var18;
        var14 *= var18;
        var10 += Bh.player.getDeltaMovement().x();
        var12 += Bh.player.getDeltaMovement().y();
        var14 += Bh.player.getDeltaMovement().z();
        for (int var19 = 0; var19 < 300; var19++) {
            Vec3 var20 = new Vec3(x, y, z);
            if (Bh.level.getBlockState(new BlockPos((int) (x += var10), (int) (y += var12), (int) (z += var14))).getBlock() == Blocks.WATER) {
                var10 *= 0.8;
                var12 *= 0.8;
                var14 *= 0.8;
            } else {
                var10 *= 0.99;
                var12 *= 0.99;
                var14 *= 0.99;
            }
            var12 = item instanceof BowItem ? var12 - 0.05F : (Bh.player.getMainHandItem().getItem() instanceof CrossbowItem ? var12 - 0.05F : var12 - 0.03F);
            Vec3 var21 = new Vec3(x, y, z);
            for (Entity var23 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                if (!(var23 instanceof Arrow) && !var23.equals(Bh.player) && var23.getBoundingBox().intersects(new AABB(x - 0.3, y - 0.3, z - 0.3, x + 0.3, y + 0.3, z + 0.3))) {
                    mx.addon.render.WorldRenderHelper.Do(qk, var23.getBoundingBox(), this.hand.a());
                    break;
                }
            }
            BlockHitResult var24;
            if ((var24 = Bh.level.clip(new ClipContext(var20, var21, Block.OUTLINE, Fluid.NONE, Bh.player))) != null && var24.getType() == Type.BLOCK) {
                mx.addon.render.WorldRenderHelper.Do(qk, new AABB(var24.getBlockPos()), this.hand.a());
                break;
            }
            if (y <= -65.0) {
                break;
            }
            if (var10 != 0.0 || var12 != 0.0 || var14 != 0.0) {
                mx.addon.render.WorldRenderHelper.Du(var20, var21, this.hand.a());
            }
        }
    }

    private void FB(Entity e, Color color) {
        double var3 = e.getDeltaMovement().x;
        double var5 = e.getDeltaMovement().y;
        double var7 = e.getDeltaMovement().z;
        if (var3 != 0.0 || var5 != 0.0 || var7 != 0.0) {
            double var9 = e.getX();
            double var11 = e.getY();
            double var13 = e.getZ();
            for (int var15 = 0; var15 < 300; var15++) {
                Vec3 var16 = new Vec3(var9, var11, var13);
                if (Bh.level.getBlockState(new BlockPos((int) (var9 += var3), (int) (var11 += var5), (int) (var13 += var7))).getBlock() == Blocks.WATER) {
                    var3 *= 0.8;
                    var5 *= 0.8;
                    var7 *= 0.8;
                } else {
                    var3 *= 0.99;
                    var5 *= 0.99;
                    var7 *= 0.99;
                }
                var5 = e instanceof Arrow ? var5 - 0.05F : var5 - 0.03F;
                Vec3 var17 = new Vec3(var9, var11, var13);
                if (Bh.level.clip(new ClipContext(var16, var17, Block.OUTLINE, Fluid.NONE, Bh.player)) != null && (Bh.level.clip(new ClipContext(var16, var17, Block.OUTLINE, Fluid.NONE, Bh.player)).getType() == Type.ENTITY || Bh.level.clip(new ClipContext(var16, var17, Block.OUTLINE, Fluid.NONE, Bh.player)).getType() == Type.BLOCK) || var11 <= -65.0) {
                    break;
                }
                int var18 = (int) mx.addon.math.GeometryUtils.a(255.0F * ((var15 + 1) / 10.0F), 0.0F, 255.0F);
                mx.addon.render.WorldRenderHelper.Du(var16, var17, mx.addon.render.ColorGradientUtils.d(color, var18));
            }
        }
    }

    private float FF(Item item) {
        if (item instanceof SplashPotionItem || item instanceof LingeringPotionItem) {
            return 0.5F;
        } else if (item instanceof ExperienceBottleItem) {
            return 0.59F;
        } else {
            return item instanceof TridentItem ? 2.0F : 1.5F;
        }
    }

    private float FE(Item item) {
        return item instanceof BowItem ? 1.0F : 0.4F;
    }

    private boolean FD(Item item) {
        return item instanceof EnderpearlItem || item instanceof TridentItem || item instanceof ExperienceBottleItem || item instanceof SnowballItem || item instanceof EggItem || item instanceof SplashPotionItem || item instanceof LingeringPotionItem;
    }

    private int FG(Item item) {
        return !(item instanceof SplashPotionItem) && !(item instanceof LingeringPotionItem) && !(item instanceof ExperienceBottleItem) ? 0 : 20;
    }

    static {
        NativeLoader.___(386, Trajectories.class);
        NativeRegistration.___386_60(Trajectories.class);
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!bG()) {
            qk = matrixStack;
            if (this.pearl.f || this.arrow.f || this.xp.f) {
                RenderSystem.disableDepthTest();
                for (Entity var3 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                    if (var3 instanceof ThrownEnderpearl && this.pearl.f) {
                        this.FB(var3, this.pearl.a());
                    }
                    if (var3 instanceof Arrow && this.arrow.f) {
                        this.FB(var3, this.arrow.a());
                    }
                    if (var3 instanceof ThrownExperienceBottle && this.xp.f) {
                        this.FB(var3, this.xp.a());
                    }
                }
                RenderSystem.enableDepthTest();
            }
            if (this.hand.f) {
                if (!Bh.options.getCameraType().isFirstPerson()) {
                    return;
                }
                ItemStack var13 = Bh.player.getMainHandItem();
                ItemStack var4 = Bh.player.getOffhandItem();
                InteractionHand var12;
                if (!(var13.getItem() instanceof BowItem) && !(var13.getItem() instanceof CrossbowItem) && !this.FD(var13.getItem()) && !mx.addon.module.AutoPearl.Pm.EH()) {
                    if (!(var4.getItem() instanceof BowItem) && !(var4.getItem() instanceof CrossbowItem) && !this.FD(var4.getItem())) {
                        return;
                    }
                    var12 = InteractionHand.OFF_HAND;
                } else {
                    var12 = InteractionHand.MAIN_HAND;
                }
                RenderSystem.disableDepthTest();
                boolean var5 = (Boolean) Bh.options.bobView().get();
                Bh.options.bobView().set(false);
                double var6 = mx.addon.math.GeometryUtils.h(Bh.player.xo, Bh.player.getX(), Bh.getTimer().getGameTimeDeltaPartialTick(true));
                double var8 = mx.addon.math.GeometryUtils.h(Bh.player.yo, Bh.player.getY(), Bh.getTimer().getGameTimeDeltaPartialTick(true));
                double var10 = mx.addon.math.GeometryUtils.h(Bh.player.zo, Bh.player.getZ(), Bh.getTimer().getGameTimeDeltaPartialTick(true));
                if (var4.getItem() instanceof CrossbowItem && EnchantmentHelper.getItemEnchantmentLevel((Holder) Bh.level.registryAccess().registryOrThrow(Enchantments.MULTISHOT.registryKey()).getHolder(Enchantments.MULTISHOT).get(), var4) != 0 || var13.getItem() instanceof CrossbowItem && EnchantmentHelper.getItemEnchantmentLevel((Holder) Bh.level.registryAccess().registryOrThrow(Enchantments.MULTISHOT.registryKey()).getHolder(Enchantments.MULTISHOT).get(), var13) != 0) {
                    this.FC(var12 == InteractionHand.OFF_HAND ? var4.getItem() : var13.getItem(), Bh.player.getYRot() - 10.0F, var6, var8, var10);
                    this.FC(var12 == InteractionHand.OFF_HAND ? var4.getItem() : var13.getItem(), Bh.player.getYRot(), var6, var8, var10);
                    this.FC(var12 == InteractionHand.OFF_HAND ? var4.getItem() : var13.getItem(), Bh.player.getYRot() + 10.0F, var6, var8, var10);
                } else {
                    this.FC(var12 == InteractionHand.OFF_HAND ? var4.getItem() : var13.getItem(), Bh.player.getYRot(), var6, var8, var10);
                }
                Bh.options.bobView().set(var5);
                RenderSystem.enableDepthTest();
            }
        }
    }

    public Trajectories() {
        super((String) "Trajectories", mx.addon.module.Category.Render);
        this.pearl = this.by(new mx.addon.setting.ColorSetting((String) "Pearl", new Color(255, 255, 255, 255)).f(true));
        this.arrow = this.by(new mx.addon.setting.ColorSetting((String) "Arrow", new Color(255, 255, 255, 255)).f(true));
        this.xp = this.by(new mx.addon.setting.ColorSetting((String) "XP", new Color(255, 255, 255, 255)).f(true));
        this.aU((String) "抛物线预测");
    }

    private static native Object FH(char var0);
}
