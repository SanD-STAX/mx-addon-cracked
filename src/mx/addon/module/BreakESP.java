/*
 * [去混淆] 原类: a.a.a.b.a.a.f.P
 * [去混淆] 新类: mx.addon.module.BreakESP
 * [去混淆] 真实模块名: BreakESP
 * [去混淆] 角色: Render 分类模块类（真实模块名: BreakESP）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.awt.Color;
import java.text.DecimalFormat;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AirItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.core.Holder;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BreakESP extends mx.addon.module.Module {

    final Color Tq;

    private final mx.addon.setting.ColorSetting secondFill;

    final Color Tr;

    final Color Ts;

    private final mx.addon.setting.ColorSetting fill;

    private final mx.addon.setting.ColorSetting friendFill;

    private final mx.addon.setting.ColorSetting friendBox;

    private final mx.addon.setting.BooleanSetting second;

    public static BreakESP Tj;

    final DecimalFormat dT;

    private final mx.addon.setting.BooleanSetting progress = this.bA(new mx.addon.setting.BooleanSetting((String) "Progress", true));

    private final mx.addon.setting.EnumSetting ease;

    private final mx.addon.setting.ColorSetting box;

    private final mx.addon.setting.DoubleSetting damage = this.bz(new mx.addon.setting.DoubleSetting((String) "Damage", 1.0, 0.0, 2.0, 0.01));

    private final mx.addon.setting.ColorSetting secondBox;

    public static boolean $skidonion$187172187;

    static int xC(BlockPos pos) {
        AtomicInteger var1 = new AtomicInteger();
        var1.set(-1);
        float var2 = 1.0F;
        for (Entry var4 : (java.lang.Iterable<Entry>) (mx.addon.nativebridge.NativeBridge03.Ao().entrySet())) {
            float var5;
            float var6;
            if (!(((ItemStack) var4.getValue()).getItem() instanceof AirItem) && (var5 = EnchantmentHelper.getItemEnchantmentLevel((Holder) Bh.level.registryAccess().registryOrThrow(Enchantments.EFFICIENCY.registryKey()).getHolder(Enchantments.EFFICIENCY).get(), (ItemStack) var4.getValue())) + (var6 = ((ItemStack) var4.getValue()).getDestroySpeed(Bh.level.getBlockState(pos))) > var2) {
                var2 = var5 + var6;
                var1.set((Integer) var4.getKey());
            }
        }
        return var1.get();
    }

    static {
        NativeLoader.___(418, BreakESP.class);
        NativeRegistration.___418_10(BreakESP.class);
    }

    static float HI(BlockState state, ItemStack itemStack) {
        float var2 = xA(state, itemStack);
        int var3;
        if (var2 > 1.0F && (var3 = EnchantmentHelper.getItemEnchantmentLevel((Holder) Bh.level.registryAccess().registryOrThrow(Enchantments.EFFICIENCY.registryKey()).getHolder(Enchantments.EFFICIENCY).get(), itemStack)) > 0 && !itemStack.isEmpty()) {
            var2 += (float) (StrictMath.pow(var3, 2.0) + 1.0);
        }
        return Math.max(var2, 0.0F);
    }

    static float xy(BlockPos position, ItemStack itemStack) {
        BlockState var2 = Bh.level.getBlockState(position);
        float var3 = var2.getDestroySpeed(Bh.level, position);
        if (var3 < 0.0F) {
            return 0.0F;
        } else {
            float var4 = var2.requiresCorrectToolForDrops() && !itemStack.isCorrectToolForDrops(var2) ? 100.0F : 30.0F;
            return HI(var2, itemStack) / var3 / var4;
        }
    }

    static float xA(BlockState state, ItemStack itemStack) {
        float var2 = 1.0F;
        if (itemStack != null && !itemStack.isEmpty()) {
            var2 *= itemStack.getDestroySpeed(state);
        }
        return var2;
    }

    static double xx(BlockPos pos, int slot, double damage) {
        return 1.0F / xy(pos, Bh.player.getInventory().getItem(slot)) / 20.0F * 1000.0F * damage;
    }

    @Override
    public void M(PoseStack matrixStack) {
        for (mx.addon.manager.BlockBreakEntry var3 : (java.lang.Iterable<mx.addon.manager.BlockBreakEntry>) (MxAddon.n.kj.values())) {
            if (var3 != null && var3.a() != null) {
                Player var4 = (Player) var3.a();
                double var5 = 0.5 * (1.0 - var3.c.g((mx.addon.math.EasingFunction) this.ease.al()));
                AABB var7 = new AABB(var3.a).contract(var5, var5, var5).contract(-var5, -var5, -var5);
                if (this.fill.f) {
                    mx.addon.render.WorldRenderHelper.Dn(matrixStack, var7, this.HF(var4));
                }
                if (this.box.f) {
                    mx.addon.render.WorldRenderHelper.Do(matrixStack, var7, this.HG(var4));
                }
                mx.addon.render.WorldRenderHelper.Dj(var4.getName().getString(), var3.a.getCenter().add(0.0, this.progress.u() ? 0.15 : 0.0, 0.0), -1);
                if (this.progress.u()) {
                    mx.addon.render.WorldRenderHelper.Dk(Component.nullToEmpty(var3.f ? (String) "§4Failed" : (var3.g ? (String) "Broke" : this.dT.format(Math.min(1.0, var3.d.b() / var3.e) * 100.0))), var3.a.getCenter().add(0.0, -0.15, 0.0), 0.0, 0.0, 1.0, var3.g ? (Bh.level.isEmptyBlock(var3.a) ? this.Tr : this.Tq) : mx.addon.render.ColorGradientUtils.a(this.Tq, this.Tr, var3.d.b() / var3.e));
                }
            }
        }
        if (this.second.u()) {
            for (int var8 = 0; var8 < MxAddon.n.kk.size(); var8++) {
                mx.addon.manager.BlockBreakEntry var9 = (mx.addon.manager.BlockBreakEntry) MxAddon.n.kk.get(var8);
                if (var9 != null && var9.a() != null && !Bh.level.isEmptyBlock(var9.a)) {
                    mx.addon.manager.BlockBreakEntry var10 = (mx.addon.manager.BlockBreakEntry) MxAddon.n.kj.get(var8);
                    if (var10 == null || !var10.a.equals(var9.a)) {
                        double var11 = 0.5 * (1.0 - var9.c.g((mx.addon.math.EasingFunction) this.ease.al()));
                        AABB var12 = new AABB(var9.a).contract(var11, var11, var11).contract(-var11, -var11, -var11);
                        if (this.secondFill.f) {
                            mx.addon.render.WorldRenderHelper.Dn(matrixStack, var12, this.secondFill.a());
                        }
                        if (this.secondBox.f) {
                            mx.addon.render.WorldRenderHelper.Do(matrixStack, var12, this.secondBox.a());
                        }
                        mx.addon.render.WorldRenderHelper.Dj(var9.a().getName().getString(), var9.a.getCenter().add(0.0, 0.15, 0.0), -1);
                        mx.addon.render.WorldRenderHelper.Dj((String) "Double", var9.a.getCenter().add(0.0, -0.15, 0.0), this.Ts.getRGB());
                    }
                } else {
                    MxAddon.n.kk.remove(var8);
                }
            }
        }
    }

    public BreakESP() {
        super((String) "BreakESP", mx.addon.module.Category.Render);
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(198, 176, 12, 255)).f(true));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(198, 176, 12, 78)).f(true));
        this.friendBox = this.by(new mx.addon.setting.ColorSetting((String) "FriendBox", new Color(30, 45, 169, 255)).f(true));
        this.friendFill = this.by(new mx.addon.setting.ColorSetting((String) "FriendFill", new Color(30, 45, 169, 78)).f(true));
        this.ease = this.bB(new mx.addon.setting.EnumSetting((String) "Ease", mx.addon.math.EasingFunction.CubicInOut));
        this.second = this.bA(new mx.addon.setting.BooleanSetting((String) "Second", true));
        this.secondBox = this.by(new mx.addon.setting.ColorSetting((String) "SecondBox", new Color(255, 255, 255, 255)).f(true));
        this.secondFill = this.by(new mx.addon.setting.ColorSetting((String) "SecondFill", new Color(255, 255, 255, 100)).f(true));
        this.dT = new DecimalFormat((String) "0.0");
        this.Tq = new Color(255, 6, 6);
        this.Tr = new Color(0, 255, 12);
        this.Ts = new Color(255, 179, 96);
        this.aU((String) "挖掘显示");
        Tj = this;
    }

    private Color HF(Player player) {
        return MxAddon.p.au(player) ? this.friendFill.a() : this.fill.a();
    }

    public static double HH(BlockPos pos, boolean extraBreak) {
        int var2 = xC(pos);
        if (var2 == -1) {
            var2 = Bh.player.getInventory().selected;
        }
        return xx(pos, var2, extraBreak ? 1.0 : Tj.damage.O());
    }

    private Color HG(Player player) {
        return MxAddon.p.au(player) ? this.friendBox.a() : this.box.a();
    }

    private static native Object HJ(char var0);
}
