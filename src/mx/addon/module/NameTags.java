/*
 * [去混淆] 原类: a.a.a.b.a.a.f.N
 * [去混淆] 新类: mx.addon.module.NameTags
 * [去混淆] 真实模块名: NameTags
 * [去混淆] 角色: Render 分类模块类（真实模块名: NameTags）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import com.mojang.blaze3d.systems.RenderSystem;
import mx.addon.MxAddon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.ChatFormatting;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.phys.Vec3;
import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.client.Camera;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.Holder;
import com.mojang.math.Axis;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NameTags extends mx.addon.module.Module {

    final mx.addon.setting.ColorSetting rectangle;

    final mx.addon.setting.DoubleSetting distance;

    final mx.addon.setting.BooleanSetting health;

    final mx.addon.setting.ColorSetting color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255)));

    final mx.addon.setting.ColorSetting sneaking;

    final mx.addon.setting.DoubleSetting height;

    final mx.addon.setting.ColorSetting died;

    final mx.addon.setting.BooleanSetting durability;

    public static NameTags SC;

    final mx.addon.setting.DoubleSetting scaling;

    final mx.addon.setting.ColorSetting enemy;

    final mx.addon.setting.BooleanSetting forceBar;

    final mx.addon.setting.BooleanSetting entityId;

    final mx.addon.setting.DoubleSetting offset;

    final mx.addon.setting.BooleanSetting armor;

    final mx.addon.setting.DoubleSetting scale;

    final mx.addon.setting.BooleanSetting itemName;

    final mx.addon.setting.BooleanSetting factor;

    final mx.addon.setting.ColorSetting friend = this.by(new mx.addon.setting.ColorSetting((String) "Friend", new Color(155, 155, 255)).f(true));

    final mx.addon.setting.BooleanSetting gamemode;

    final DecimalFormat dT;

    final mx.addon.setting.ColorSetting invisible = this.by(new mx.addon.setting.ColorSetting((String) "Invisible", new Color(200, 200, 200)).f(true));

    final mx.addon.setting.BooleanSetting ping;

    final mx.addon.setting.BooleanSetting totems;

    final mx.addon.setting.BooleanSetting enchantments;

    final mx.addon.setting.BooleanSetting potion;

    final mx.addon.setting.BooleanSetting drawItem;

    public static boolean $skidonion$1950435996;

    private void Hk(String info, float width, Player entity, double x, double y, double z, Camera camera, PoseStack matrices) {
        Vec3 var12 = camera.getPosition();
        double var13 = y + entity.getBbHeight() + (entity.isShiftKeyDown() ? 0.4F : 0.43F) + this.height.P();
        float var15 = (float) (-0.025F * this.scale.P() + (this.factor.u() && var12.distanceToSqr(x, var13, z) > this.distance.P() * this.distance.P() ? (Math.sqrt(var12.distanceToSqr(x, var13, z)) - this.distance.P()) * -0.0025F * this.scaling.P() : 0.0));
        matrices.pushPose();
        matrices.mulPose(Axis.XP.rotationDegrees(camera.getXRot()));
        matrices.mulPose(Axis.YP.rotationDegrees(camera.getYRot() + 180.0F));
        matrices.translate(x - var12.x(), var13 - var12.y() + (var15 / -0.025F - 1.0F) / 4.0F, z - var12.z());
        matrices.mulPose(Axis.YP.rotationDegrees(-camera.getYRot()));
        matrices.mulPose(Axis.XP.rotationDegrees(camera.getXRot()));
        matrices.scale(var15, var15, -1.0F);
        if (this.rectangle.f) {
            float var16 = -width - 2.0F;
            Objects.requireNonNull(Bh.font);
            mx.addon.render.RenderUtils.dI(matrices, var16, -1.0F, width * 2.0F + 3.0F, 10.0F, this.rectangle.a());
        }
        this.Hl(matrices, info, -width, 0.0F, this.Hv(entity));
        if (this.armor.u()) {
            this.Hm(matrices, entity);
        }
        matrices.popPose();
    }

    private float Hr(int n) {
        if (this.enchantments.u() && n > 2) {
            float var2 = -2.0F;
            return var2 - (n - 3) * 4.5F;
        } else {
            return 0.0F;
        }
    }

    private void Hn(PoseStack matrixStack, ItemStack stack, float x, float y) {
        matrixStack.pushPose();
        matrixStack.translate(x, y, 0.0F);
        matrixStack.translate(8.0F, 8.0F, 0.0F);
        matrixStack.scale(16.0F, 16.0F, 1.0E-8F);
        matrixStack.mulPose(new Matrix4f().scaling(1.0F, -1.0F, 1.0F));
        Lighting.setupForFlatItems();
        BakedModel var5 = Bh.getItemRenderer().getModel(stack, Bh.level, null, 0);
        BufferSource var6 = Bh.renderBuffers().bufferSource();
        Bh.getItemRenderer().render(stack, ItemDisplayContext.GUI, false, matrixStack, var6, 16711680, OverlayTexture.NO_OVERLAY, var5);
        var6.endBatch();
        Lighting.setupFor3DItems();
        matrixStack.popPose();
    }

    @EventSubscribe
    public void or(mx.addon.event.WorldRenderEvent event) {
        if (Bh.gameRenderer != null && Bh.getCameraEntity() != null) {
            Camera var2 = Bh.gameRenderer.getMainCamera();
            RenderSystem.enableBlend();
            GL11.glDepthFunc(519);
            try {
                PoseStack var3 = new PoseStack();
                for (Player var6 : (java.lang.Iterable<Player>) (new ArrayList(MxAddon.x.tm()))) {
                    if ((this.died.f || var6.isAlive()) && (var6 != Bh.player || !Bh.options.getCameraType().isFirstPerson()) && (this.invisible.f || !var6.isInvisible())) {
                        String var7 = this.Ht(var6);
                        Vec3 var8 = mx.addon.math.GeometryUtils.m(var6, event.c);
                        double var9 = var8.x();
                        double var11 = var8.y();
                        double var13 = var8.z();
                        int var15 = Bh.font.width(var7);
                        float var16 = var15 / 2.0F;
                        this.Hk(var7, var16, var6, var9, var11, var13, var2, var3);
                    }
                }
            } finally {
                GL11.glDepthFunc(515);
                RenderSystem.disableBlend();
            }
        }
    }

    static {
        NativeLoader.___(410, NameTags.class);
        NativeRegistration.___410_40(NameTags.class);
    }

    public NameTags() {
        super((String) "NameTags", (String) "Renders info on player NameTags", mx.addon.module.Category.Render);
        this.died = this.by(new mx.addon.setting.ColorSetting((String) "Died", new Color(180, 0, 0)).f(true));
        this.sneaking = this.by(new mx.addon.setting.ColorSetting((String) "Sneaking", new Color(200, 200, 0)).f(true));
        this.enemy = this.by(new mx.addon.setting.ColorSetting((String) "Enemy", new Color(255, 0, 0)).f(true)).h((String) "敌人");
        this.rectangle = this.by(new mx.addon.setting.ColorSetting((String) "Rectangle", new Color(0, 0, 0, 100)).f(true));
        this.armor = this.bA(new mx.addon.setting.BooleanSetting((String) "Armor", true).B());
        this.drawItem = this.bA(new mx.addon.setting.BooleanSetting((String) "DrawItem", true, this.armor::y));
        this.offset = this.bz(new mx.addon.setting.DoubleSetting((String) "Offset", -20.0, -30.0, 10.0, 0.01, this.armor::y));
        this.enchantments = this.bA(new mx.addon.setting.BooleanSetting((String) "Enchantments", true));
        this.durability = this.bA(new mx.addon.setting.BooleanSetting((String) "Durability", true).B());
        this.forceBar = this.bA(new mx.addon.setting.BooleanSetting((String) "ForceBar", true, this.durability::y));
        this.itemName = this.bA(new mx.addon.setting.BooleanSetting((String) "ItemName", false));
        this.entityId = this.bA(new mx.addon.setting.BooleanSetting((String) "EntityId", false));
        this.gamemode = this.bA(new mx.addon.setting.BooleanSetting((String) "Gamemode", false));
        this.ping = this.bA(new mx.addon.setting.BooleanSetting((String) "Ping", true));
        this.health = this.bA(new mx.addon.setting.BooleanSetting((String) "Health", true));
        this.totems = this.bA(new mx.addon.setting.BooleanSetting((String) "Totems", false));
        this.potion = this.bA(new mx.addon.setting.BooleanSetting((String) "Potion", false)).D((String) "药水");
        this.scale = this.bz(new mx.addon.setting.DoubleSetting((String) "Scale", 1.0, 0.0, 3.0, 0.1));
        this.factor = this.bA(new mx.addon.setting.BooleanSetting((String) "Factor", true).B());
        this.scaling = this.bz(new mx.addon.setting.DoubleSetting((String) "Scaling", 1.0, 0.0, 3.0, 0.1, this.factor::y));
        this.distance = this.bz(new mx.addon.setting.DoubleSetting((String) "Distance", 6.0, 0.0, 20.0, 0.1, this.factor::y));
        this.height = this.bz(new mx.addon.setting.DoubleSetting((String) "Height", 0.0, -3.0, 3.0, 0.01));
        this.dT = new DecimalFormat((String) "0.0");
        this.aU((String) "名字标签");
        SC = this;
    }

    private void Ho(PoseStack matrixStack, ItemStack stack, float x, float y) {
        matrixStack.pushPose();
        if (stack.getCount() != 1) {
            String var5 = String.valueOf(stack.getCount());
            this.Hl(matrixStack, var5, x + 17.0F - Bh.font.width(var5), y + 9.0F, -1);
        }
        if (stack.isBarVisible() || stack.isDamageableItem() && this.forceBar.u()) {
            int var9 = stack.getBarWidth();
            int var6 = stack.getBarColor();
            float var7 = x + 2.0F;
            float var8 = y + 13.0F;
            mx.addon.render.RenderUtils.dH(matrixStack, var7, var8, 13.0F, 2.0F, -16777216);
            mx.addon.render.RenderUtils.dH(matrixStack, var7, var8, var9, 1.0F, var6 | 0xFF000000);
        }
        matrixStack.popPose();
    }

    private void Hq(PoseStack matrixStack, ItemStack itemStack, float x, float y) {
        if (itemStack.getItem() == Items.ENCHANTED_GOLDEN_APPLE) {
            this.Hl(matrixStack, (String) "God", x * 2.0F, y * 2.0F, -3977663);
        } else if (itemStack.isEnchanted()) {
            ItemEnchantments var5 = EnchantmentHelper.getEnchantmentsForCrafting(itemStack);
            float var6 = 0.0F;
            for (Holder var8 : var5.keySet()) {
                int var9 = var5.getLevel(var8);
                StringBuilder var10 = new StringBuilder();
                String var11 = ((Enchantment) var8.value()).toString().replace((String) "Enchantment ", (String) "");
                if (var11.contains((String) "Vanish")) {
                    var10.append((String) "§cVan");
                } else if (var11.contains((String) "Bind")) {
                    var10.append((String) "§cBind");
                } else {
                    int var12 = var9 > 1 ? 2 : 3;
                    if (var11.length() > var12) {
                        var11 = var11.substring(0, var12);
                    }
                    var10.append(var11);
                    var10.append(var9);
                }
                this.Hl(matrixStack, var10.toString(), x * 2.0F, (y + var6) * 2.0F, -1);
                var6 -= 4.5F;
            }
        }
    }

    private void Hs(PoseStack matrixStack, ItemStack itemStack, float y) {
        String var4 = itemStack.getHoverName().getString();
        float var5 = Bh.font.width(var4) / 4.0F;
        this.Hl(matrixStack, var4, (0.0F - var5) * 2.0F, y * 2.0F, -1);
    }

    private void Hm(PoseStack matrixStack, Player player) {
        CopyOnWriteArrayList var3 = new CopyOnWriteArrayList();
        if (!player.getOffhandItem().isEmpty()) {
            var3.add(player.getOffhandItem());
        }
        player.getInventory().armor.forEach(armorStack -> {
            if (!armorStack.isEmpty()) {
                var3.add(player == Bh.player ? mx.addon.render.ElytraRenderHelper.e(armorStack) : armorStack);
            }
        });
        if (!player.getMainHandItem().isEmpty()) {
            var3.add(player.getMainHandItem());
        }
        Collections.reverse(var3);
        float var4 = 0.0F;
        int var5 = 0;
        for (ItemStack var7 : (java.lang.Iterable<ItemStack>) (var3)) {
            var4 -= 8.0F;
            if (var7.getEnchantments().size() > var5) {
                var5 = var7.getEnchantments().size();
            }
        }
        float var9 = this.offset.P();
        for (ItemStack var8 : (java.lang.Iterable<ItemStack>) (var3)) {
            GL11.glDepthFunc(519);
            if (this.drawItem.u()) {
                this.Hn(matrixStack, var8, var4, var9 + 1.0F);
            }
            this.Ho(matrixStack, var8, var4, var9 + 2.5F);
            matrixStack.scale(0.5F, 0.5F, 0.5F);
            if (this.durability.u()) {
                this.Hp(matrixStack, var8, var4 + 2.0F, var9 + 11.5F);
            }
            if (this.enchantments.u()) {
                this.Hq(matrixStack, var8, var4 + 2.0F, var9 + 7.0F);
            }
            matrixStack.scale(2.0F, 2.0F, 2.0F);
            var4 += 16.0F;
            GL11.glDepthFunc(515);
        }
        ItemStack var11 = player.getMainHandItem();
        if (!var11.isEmpty()) {
            matrixStack.scale(0.5F, 0.5F, 0.5F);
            if (this.itemName.u()) {
                this.Hs(matrixStack, var11, var9 - 4.5F + this.Hr(var5));
            }
            matrixStack.scale(2.0F, 2.0F, 2.0F);
        }
    }

    private void Hl(PoseStack matrices, String info, float x, float y, int color) {
        BufferSource var6 = Bh.renderBuffers().bufferSource();
        Bh.font.drawInBatch(info, x, y, color, false, matrices.last().pose(), var6, DisplayMode.SEE_THROUGH, 0, 15728880);
        var6.endBatch();
    }

    private int Hv(Player player) {
        if (mx.addon.manager.FriendManager.am(player.getGameProfile().getName())) {
            return -7278960;
        } else if (this.friend.f && player.getDisplayName() != null && MxAddon.p.au(player)) {
            return this.friend.a().getRGB();
        } else if ((!mx.addon.module.IRC.Rv.bb() || !mx.addon.module.IRC.Rv.FX(player)) && !MxAddon.q.M(player)) {
            if (this.invisible.f && player.isInvisible()) {
                return this.invisible.a().getRGB();
            } else if (this.sneaking.f && player.isShiftKeyDown()) {
                return this.sneaking.a().getRGB();
            } else {
                return !player.isAlive() ? this.died.a().getRGB() : this.color.a().getRGB();
            }
        } else {
            return this.enemy.a().getRGB();
        }
    }

    private String Hu(Player entity) {
        if (Bh.getConnection() == null) {
            return (String) "§7-1";
        } else {
            PlayerInfo var2 = Bh.getConnection().getPlayerInfo(entity.getUUID());
            if (var2 == null) {
                return (String) "§7-1";
            } else {
                int var3 = var2.getLatency();
                ChatFormatting var4 = var3 >= 200 ? ChatFormatting.RED : (var3 >= 100 ? ChatFormatting.YELLOW : ChatFormatting.GREEN);
                return var4.toString() + var3;
            }
        }
    }

    private void Hp(PoseStack matrixStack, ItemStack itemStack, float x, float y) {
        if (itemStack.isDamageableItem()) {
            int var5 = itemStack.getMaxDamage();
            int var6 = itemStack.getDamageValue();
            int var7 = (int) ((float) (var5 - var6) / var5 * 100.0F);
            this.Hl(matrixStack, var7 + "%", x * 2.0F, y * 2.0F, mx.addon.render.ColorGradientUtils.b((float) (var5 - var6) / var5 * 120.0F, 100.0F, 50.0F, 1.0F).getRGB());
        }
    }

    private String Ht(Player player) {
        StringBuilder var2 = new StringBuilder();
        if (this.gamemode.u()) {
            if (player.isCreative()) {
                var2.append(ChatFormatting.GOLD);
                var2.append((String) "[C] ");
            } else if (player.isSpectator()) {
                var2.append(ChatFormatting.GRAY);
                var2.append((String) "[I] ");
            } else {
                var2.append(ChatFormatting.BOLD);
                var2.append((String) "[S] ");
            }
        }
        if (this.ping.u()) {
            var2.append(this.Hu(player));
            var2.append((String) "ms ");
            var2.append(ChatFormatting.RESET);
        }
        String var3 = player.getName().getString();
        var2.append(mx.addon.module.IRC.Rv.Gk(var3));
        var2.append(var3);
        var2.append((String) " ");
        if (this.entityId.u()) {
            var2.append((String) "ID: ");
            var2.append(player.getId());
            var2.append((String) " ");
        }
        if (this.health.u()) {
            double var4 = player.getHealth() + player.getAbsorptionAmount();
            ChatFormatting var6 = var4 > 18.0 ? ChatFormatting.GREEN : (var4 > 16.0 ? ChatFormatting.DARK_GREEN : (var4 > 12.0 ? ChatFormatting.YELLOW : (var4 > 8.0 ? ChatFormatting.GOLD : (var4 > 4.0 ? ChatFormatting.RED : ChatFormatting.DARK_RED))));
            String var7 = this.dT.format(var4);
            var2.append(var6);
            var2.append(var7);
            var2.append((String) " ");
        }
        int var8;
        if (this.totems.u() && (var8 = MxAddon.o.pe(player)) > 0) {
            ChatFormatting var9 = mx.addon.module.TextRadar.kS(var8);
            var2.append(var9);
            var2.append(-var8);
            var2.append((String) " ");
        }
        if (this.potion.u() && MxAddon.g.iy(player) > 0L) {
            ChatFormatting var10 = ChatFormatting.AQUA;
            var2.append(var10);
            var2.append(MxAddon.g.iy(player) / 20L);
            var2.append((String) " ");
        }
        return var2.toString().trim();
    }

    private static native Object Hx(char var0);
}
