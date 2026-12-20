/*
 * [去混淆] 原类: a.a.a.b.a.a.f.p
 * [去混淆] 新类: mx.addon.module.ESP
 * [去混淆] 真实模块名: ESP
 * [去混淆] 角色: Render 分类模块类（真实模块名: ESP）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import mx.addon.accessor.EntityAccessor;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Comparator;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownEnderpearl;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.entity.TheEndPortalBlockEntity;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ESP extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting shulkerBoxOutline;

    private final mx.addon.setting.ColorSetting enderChestOutline;

    public final mx.addon.setting.BooleanSetting vt;

    private final mx.addon.setting.ColorSetting midHealth;

    private final mx.addon.setting.ColorSetting endPortalFill;

    private final mx.addon.setting.ColorSetting playerOutline;

    private final mx.addon.setting.DoubleSetting duraScale;

    private final mx.addon.setting.ColorSetting chestFill;

    private final mx.addon.setting.ColorSetting shulkerBoxFill;

    private final mx.addon.setting.ColorSetting itemOutline;

    private final mx.addon.setting.ColorSetting enderChestFill;

    public final mx.addon.setting.BooleanSetting vv;

    private final mx.addon.setting.ColorSetting armorDuraColor;

    public static ESP uW;

    private final mx.addon.setting.ColorSetting playerFill;

    public final mx.addon.setting.BooleanSetting vg;

    private final mx.addon.setting.ColorSetting endPortalOutline;

    private final mx.addon.setting.ColorSetting lowHealth;

    private final mx.addon.setting.ColorSetting text;

    public final mx.addon.setting.BooleanSetting pearlOwner;

    private final mx.addon.setting.ColorSetting chestOutline;

    private final mx.addon.setting.ColorSetting itemFill;

    private final mx.addon.setting.BooleanSetting setting2DArmorDura;

    private final mx.addon.setting.BooleanSetting setting2DHealth;

    private final mx.addon.setting.ColorSetting highHealth;

    public final mx.addon.setting.BooleanSetting customName;

    public final mx.addon.setting.BooleanSetting target;

    private final mx.addon.setting.BooleanSetting setting2DOutline;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", ESPMode.hj));

    public static boolean $skidonion$191965482;

    static {
        NativeLoader.___(167, ESP.class);
        NativeRegistration.___167_30(ESP.class);
    }

    private void qb(PoseStack matrices, float minX, float minY, float maxY, LivingEntity living) {
        float var6 = maxY - minY;
        float var7 = living.getHealth();
        float var8 = living.getMaxHealth();
        float var9 = Math.max(0.0F, Math.min(1.0F, var7 / var8));
        mx.addon.render.RenderUtils.dI(matrices, minX - 4.0F, minY, 1.0F, var6, Color.BLACK);
        mx.addon.render.RenderUtils.dI(matrices, minX - 4.0F, maxY - var6 * var9, 1.0F, var6 * var9, this.qc(var7));
    }

    private void qf(GuiGraphics drawContext, ItemEntity itemEntity, float tickDelta) {
        double[] var4 = this.qe(itemEntity, tickDelta);
        if (var4 != null) {
            int var5 = itemEntity.getItem().getCount();
            String var6 = this.vv.u() && var5 > 1 ? " x" + var5 : (String) "";
            String var7 = (this.customName.u() ? itemEntity.getItem().getHoverName() : itemEntity.getItem().getItem().getDescription()).getString();
            String var8 = var7 + var6;
            int var9 = Bh.font.width(var8);
            float var10 = (float) (var4[0] + (var4[2] - var4[0]) / 2.0 - var9 / 2.0);
            drawContext.drawString(Bh.font, var8, (int) var10, (int) (var4[1] - 10.0), this.text.a().getRGB(), false);
        }
    }

    private Color qc(float health) {
        if (health >= 20.0F) {
            return this.highHealth.a();
        } else {
            return health > 10.0F ? this.midHealth.a() : this.lowHealth.a();
        }
    }

    private void pZ(PoseStack matrices, Entity entity, Color outlineColor, Color fillColor, boolean outline, boolean fill, float tickDelta, boolean isPlayer) {
        double[] var9 = this.qe(entity, tickDelta);
        if (var9 != null) {
            float var10 = (float) var9[0];
            float var11 = (float) var9[1];
            float var12 = (float) var9[2];
            float var13 = (float) var9[3];
            if (!(var12 - var10 <= 0.0F) && !(var13 - var11 <= 0.0F)) {
                if (fill) {
                    mx.addon.render.RenderUtils.dI(matrices, var10, var11, var12 - var10, var13 - var11, fillColor);
                }
                if (outline) {
                    this.qa(matrices, var10, var11, var12, var13, outlineColor);
                }
                if (this.setting2DHealth.u() && entity instanceof LivingEntity var14 && var14.getMaxHealth() > 0.0F && var14.getHealth() > 0.0F) {
                    this.qb(matrices, var10, var11, var13, var14);
                }
                if (isPlayer && this.setting2DArmorDura.u() && entity instanceof Player) {
                    this.qd(matrices, var12, var11, var13, (Player) entity);
                }
            }
        }
    }

    private void qd(PoseStack matrices, float maxX, float minY, float maxY, Player player) {
        float var6 = maxY - minY;
        float var7 = var6 / 4.0F;
        ArrayList var8 = new ArrayList();
        var8.add((ItemStack) player.getInventory().armor.get(3));
        var8.add((ItemStack) player.getInventory().armor.get(2));
        var8.add((ItemStack) player.getInventory().armor.get(1));
        var8.add((ItemStack) player.getInventory().armor.get(0));
        for (int var9 = 0; var9 < var8.size(); var9++) {
            ItemStack var10 = (ItemStack) var8.get(var9);
            if (!var10.isEmpty() && var10.getMaxDamage() > 0) {
                float var11 = (float) (var10.getMaxDamage() - var10.getDamageValue()) / var10.getMaxDamage();
                var11 = Math.max(0.0F, Math.min(1.0F, var11));
                float var12 = minY + var7 * var9;
                float var13 = var12 + var7;
                float var14 = var7 * var11 * this.duraScale.P();
                var14 = Math.min(var7, var14);
                mx.addon.render.RenderUtils.dI(matrices, maxX + 1.5F, var13 - var14, 1.5F, var14, this.armorDuraColor.a());
            }
        }
    }

    private double[] qe(Entity ent, float tickDelta) {
        double var3 = mx.addon.math.GeometryUtils.h(ent.xOld, ent.getX(), tickDelta);
        double var5 = mx.addon.math.GeometryUtils.h(ent.yOld, ent.getY(), tickDelta);
        double var7 = mx.addon.math.GeometryUtils.h(ent.zOld, ent.getZ(), tickDelta);
        AABB var9 = ent.getBoundingBox();
        AABB var10 = new AABB(var9.minX - ent.getX() + var3 - 0.05, var9.minY - ent.getY() + var5, var9.minZ - ent.getZ() + var7 - 0.05, var9.maxX - ent.getX() + var3 + 0.05, var9.maxY - ent.getY() + var5 + 0.15, var9.maxZ - ent.getZ() + var7 + 0.05);
        Vec3[] var11 = new Vec3[] { new Vec3(var10.minX, var10.minY, var10.minZ), new Vec3(var10.minX, var10.maxY, var10.minZ), new Vec3(var10.maxX, var10.minY, var10.minZ), new Vec3(var10.maxX, var10.maxY, var10.minZ), new Vec3(var10.minX, var10.minY, var10.maxZ), new Vec3(var10.minX, var10.maxY, var10.maxZ), new Vec3(var10.maxX, var10.minY, var10.maxZ), new Vec3(var10.maxX, var10.maxY, var10.maxZ) };
        double var12 = Double.POSITIVE_INFINITY;
        double var14 = Double.POSITIVE_INFINITY;
        double var16 = Double.NEGATIVE_INFINITY;
        double var18 = Double.NEGATIVE_INFINITY;
        boolean var20 = false;
        for (Vec3 var24 : var11) {
            Vec3 var25 = mx.addon.render.TextRenderer.zP(new Vec3(var24.x, var24.y, var24.z));
            if (var25.z > 0.0 && var25.z < 1.0) {
                var20 = true;
                var12 = Math.min(var25.x, var12);
                var14 = Math.min(var25.y, var14);
                var16 = Math.max(var25.x, var16);
                var18 = Math.max(var25.y, var18);
            }
        }
        return !var20 ? null : new double[] { var12, var14, var16, var18 };
    }

    @EventSubscribe
    public void qg(mx.addon.event.EntityAddedEvent event) {
        if (!bG()) {
            Entity var2;
            if (this.pearlOwner.u() && (var2 = event.b()) instanceof ThrownEnderpearl) {
                ThrownEnderpearl var3 = (ThrownEnderpearl) var2;
                if (var3.getOwner() != null) {
                    var3.setCustomName(var3.getOwner().getName());
                    var3.setCustomNameVisible(true);
                } else {
                    Bh.level.players().stream().min(Comparator.comparingDouble(p -> p.position().distanceTo(new Vec3(var3.getX(), var3.getY(), var3.getZ())))).ifPresent(player -> {
                        var3.setCustomName(player.getName());
                        var3.setCustomNameVisible(true);
                    });
                }
            }
        }
    }

    private void qa(PoseStack matrices, float posX, float posY, float endPosX, float endPosY, Color col) {
        if (this.setting2DOutline.u()) {
            mx.addon.render.RenderUtils.dI(matrices, posX - 1.0F, posY, 1.5F, endPosY - posY + 0.5F, Color.BLACK);
            mx.addon.render.RenderUtils.dI(matrices, posX - 1.0F, posY - 0.5F, endPosX - posX + 1.5F, 1.5F, Color.BLACK);
            mx.addon.render.RenderUtils.dI(matrices, endPosX - 1.0F, posY, 1.5F, endPosY - posY + 0.5F, Color.BLACK);
            mx.addon.render.RenderUtils.dI(matrices, posX - 1.0F, endPosY - 1.0F, endPosX - posX + 1.5F, 1.5F, Color.BLACK);
        }
        mx.addon.render.RenderUtils.dI(matrices, posX - 0.5F, posY, 0.5F, endPosY - posY, col);
        mx.addon.render.RenderUtils.dI(matrices, posX, endPosY - 0.5F, endPosX - posX, 0.5F, col);
        mx.addon.render.RenderUtils.dI(matrices, posX - 0.5F, posY, endPosX - posX + 0.5F, 0.5F, col);
        mx.addon.render.RenderUtils.dI(matrices, endPosX - 0.5F, posY, 0.5F, endPosY - posY, col);
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (this.j.al() == ESPMode.hk) {
            if (!bG()) {
                if (this.target.u()) {
                    for (Entity var4 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                        if (var4 instanceof ItemEntity) {
                            boolean var5 = this.itemOutline.f;
                            boolean var6 = this.itemFill.f;
                            if (var5 || var6) {
                                this.pZ(drawContext.pose(), var4, this.itemOutline.a(), this.itemFill.a(), var5, var6, tickDelta, false);
                            }
                        } else if ((var4 != Bh.player || this.vg.u() && !Bh.options.getCameraType().isFirstPerson()) && var4 instanceof Player) {
                            boolean var9 = this.playerOutline.f;
                            boolean var10 = this.playerFill.f;
                            if (var9 || var10) {
                                this.pZ(drawContext.pose(), var4, this.playerOutline.a(), this.playerFill.a(), var9, var10, tickDelta, true);
                            }
                        }
                    }
                }
                if (this.vt.u()) {
                    for (Entity var8 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                        if (var8 instanceof ItemEntity) {
                            this.qf(drawContext, (ItemEntity) var8, tickDelta);
                        }
                    }
                }
            }
        }
    }

    public ESP() {
        super((String) "ESP", mx.addon.module.Category.Render);
        this.setting2DOutline = this.bA(new mx.addon.setting.BooleanSetting((String) "2DOutline", true, () -> this.j.al() == ESPMode.hk));
        this.setting2DHealth = this.bA(new mx.addon.setting.BooleanSetting((String) "2DHealth", true, () -> this.j.al() == ESPMode.hk));
        this.highHealth = this.by(new mx.addon.setting.ColorSetting((String) "HighHealth", new Color(0, 255, 0, 255), () -> this.j.al() == ESPMode.hk));
        this.midHealth = this.by(new mx.addon.setting.ColorSetting((String) "MidHealth", new Color(255, 255, 0, 255), () -> this.j.al() == ESPMode.hk));
        this.lowHealth = this.by(new mx.addon.setting.ColorSetting((String) "LowHealth", new Color(255, 0, 0, 255), () -> this.j.al() == ESPMode.hk));
        this.setting2DArmorDura = this.bA(new mx.addon.setting.BooleanSetting((String) "2DArmorDura", true, () -> this.j.al() == ESPMode.hk));
        this.armorDuraColor = this.by(new mx.addon.setting.ColorSetting((String) "ArmorDuraColor", new Color(3145472), () -> this.j.al() == ESPMode.hk && this.setting2DArmorDura.u()));
        this.duraScale = this.bz(new mx.addon.setting.DoubleSetting((String) "DuraScale", 1.0, 0.0, 2.0, 0.1, () -> this.j.al() == ESPMode.hk && this.setting2DArmorDura.u()));
        this.target = this.bA(new mx.addon.setting.BooleanSetting((String) "Target", true).B());
        this.vg = this.bA(new mx.addon.setting.BooleanSetting((String) "Self", false, this.target::y));
        this.endPortalFill = this.by(new mx.addon.setting.ColorSetting((String) "EndPortalFill", new Color(255, 243, 129, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.endPortalOutline = this.by(new mx.addon.setting.ColorSetting((String) "EndPortalOutline", new Color(255, 243, 129, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.itemFill = this.by(new mx.addon.setting.ColorSetting((String) "ItemFill", new Color(255, 255, 255, 100), this.target::y).f(true));
        this.itemOutline = this.by(new mx.addon.setting.ColorSetting((String) "ItemOutline", new Color(255, 255, 255, 100), this.target::y).f(true));
        this.playerFill = this.by(new mx.addon.setting.ColorSetting((String) "PlayerFill", new Color(255, 255, 255, 100), this.target::y).f(true));
        this.playerOutline = this.by(new mx.addon.setting.ColorSetting((String) "PlayerOutline", new Color(255, 255, 255, 100), this.target::y).f(true));
        this.chestFill = this.by(new mx.addon.setting.ColorSetting((String) "ChestFill", new Color(255, 198, 123, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.chestOutline = this.by(new mx.addon.setting.ColorSetting((String) "ChestOutline", new Color(255, 198, 123, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.enderChestFill = this.by(new mx.addon.setting.ColorSetting((String) "EnderChestFill", new Color(255, 100, 255, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.enderChestOutline = this.by(new mx.addon.setting.ColorSetting((String) "EnderChestOutline", new Color(255, 100, 255, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.shulkerBoxFill = this.by(new mx.addon.setting.ColorSetting((String) "ShulkerBoxFill", new Color(15, 255, 255, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.shulkerBoxOutline = this.by(new mx.addon.setting.ColorSetting((String) "ShulkerBoxOutline", new Color(15, 255, 255, 100), () -> this.j.al() != ESPMode.hk && this.target.y()).f(false));
        this.vt = this.bA(new mx.addon.setting.BooleanSetting((String) "ItemName", false).B());
        this.customName = this.bA(new mx.addon.setting.BooleanSetting((String) "CustomName", false, this.vt::y));
        this.vv = this.bA(new mx.addon.setting.BooleanSetting((String) "Count", true, this.vt::y));
        this.text = this.by(new mx.addon.setting.ColorSetting((String) "Text", new Color(255, 255, 255, 255), this.vt::y));
        this.pearlOwner = this.bA(new mx.addon.setting.BooleanSetting((String) "PearlOwner", true));
        this.aU((String) "透视");
        uW = this;
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.j.al() != ESPMode.hk) {
            if (this.vt.u()) {
                for (Entity var3 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                    if (var3 instanceof ItemEntity var4) {
                        int var5 = var4.getItem().getCount();
                        String var6 = this.vv.u() && var5 > 1 ? " x" + var5 : (String) "";
                        String var7 = (this.customName.u() ? var4.getItem().getHoverName() : var4.getItem().getItem().getDescription()).getString();
                        mx.addon.render.WorldRenderHelper.Di(var7 + var6, ((EntityAccessor) var4).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(var4.xOld, var4.getX(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(var4.yOld, var4.getY(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(var4.zOld, var4.getZ(), Bh.getTimer().getGameTimeDeltaPartialTick(true)))).inflate(0.0, 0.1, 0.0).getCenter().add(0.0, 0.5, 0.0), this.text.a());
                    }
                }
            }
            if (this.target.u()) {
                if (this.itemFill.f || this.playerFill.f) {
                    for (Entity var10 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                        if (!(var10 instanceof ItemEntity) || !this.itemFill.f && !this.itemOutline.f) {
                            if ((var10 != Bh.player || this.vg.u() && !Bh.options.getCameraType().isFirstPerson()) && var10 instanceof Player && (this.playerFill.f || this.playerOutline.f)) {
                                Color var13 = this.playerFill.a();
                                mx.addon.render.WorldRenderHelper.Dr(matrixStack, ((EntityAccessor) var10).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(var10.xOld, var10.getX(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(var10.yOld, var10.getY(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(var10.zOld, var10.getZ(), Bh.getTimer().getGameTimeDeltaPartialTick(true)))).inflate(0.0, 0.1, 0.0), var13, this.playerOutline.a(), this.playerOutline.f, this.playerFill.f);
                            }
                        } else {
                            Color var12 = this.itemFill.a();
                            mx.addon.render.WorldRenderHelper.Dr(matrixStack, ((EntityAccessor) var10).getDimensions().makeBoundingBox(new Vec3(mx.addon.math.GeometryUtils.h(var10.xOld, var10.getX(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(var10.yOld, var10.getY(), Bh.getTimer().getGameTimeDeltaPartialTick(true)), mx.addon.math.GeometryUtils.h(var10.zOld, var10.getZ(), Bh.getTimer().getGameTimeDeltaPartialTick(true)))), var12, this.itemOutline.a(), this.itemOutline.f, this.itemFill.f);
                        }
                    }
                }
                for (BlockEntity var14 : (java.lang.Iterable<BlockEntity>) (mx.addon.world.WorldUtils06.Ju())) {
                    if (!(var14 instanceof ChestBlockEntity) || !this.chestFill.f && !this.chestOutline.f) {
                        if (!(var14 instanceof EnderChestBlockEntity) || !this.enderChestFill.f && !this.enderChestOutline.f) {
                            if (!(var14 instanceof ShulkerBoxBlockEntity) || !this.shulkerBoxFill.f && !this.shulkerBoxOutline.f) {
                                if (var14 instanceof TheEndPortalBlockEntity && (this.endPortalFill.f || this.endPortalOutline.f)) {
                                    AABB var18 = new AABB(var14.getBlockPos());
                                    mx.addon.render.WorldRenderHelper.Dr(matrixStack, var18, this.endPortalFill.a(), this.endPortalOutline.a(), this.endPortalOutline.f, this.endPortalFill.f);
                                }
                            } else {
                                AABB var17 = new AABB(var14.getBlockPos());
                                mx.addon.render.WorldRenderHelper.Dr(matrixStack, var17, this.shulkerBoxFill.a(), this.shulkerBoxOutline.a(), this.shulkerBoxOutline.f, this.shulkerBoxFill.f);
                            }
                        } else {
                            AABB var16 = new AABB(var14.getBlockPos());
                            mx.addon.render.WorldRenderHelper.Dr(matrixStack, var16, this.enderChestFill.a(), this.enderChestOutline.a(), this.enderChestOutline.f, this.enderChestFill.f);
                        }
                    } else {
                        AABB var15 = new AABB(var14.getBlockPos());
                        mx.addon.render.WorldRenderHelper.Dr(matrixStack, var15, this.chestFill.a(), this.chestOutline.a(), this.chestOutline.f, this.chestFill.f);
                    }
                }
            }
        }
    }

    private static native Object qj(char var0);
}
