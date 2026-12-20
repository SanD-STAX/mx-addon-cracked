/*
 * [去混淆] 原类: a.a.a.b.a.a.c.t
 * [去混淆] 新类: mx.addon.module.AirPlace
 * [去混淆] 真实模块名: AirPlace
 * [去混淆] 角色: Player 分类模块类（真实模块名: AirPlace）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.awt.Color;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AirPlace extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting crosshair;

    public final mx.addon.setting.BooleanSetting grimBypass;

    private final mx.addon.setting.ColorSetting box;

    private final mx.addon.setting.ColorSetting fill;

    private final mx.addon.setting.DoubleSetting range;

    private BlockHitResult Ks;

    private int Kt;

    public final mx.addon.setting.BooleanSetting module = this.bA(new mx.addon.setting.BooleanSetting((String) "Module", true));

    public static AirPlace Ko;

    public static boolean $skidonion$625738166;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (this.crosshair.u()) {
            if (this.Kt > 0) {
                this.Kt--;
            }
            HitResult var2;
            this.Ks = (var2 = Bh.getCameraEntity().pick(this.range.O(), 0.0F, false)) instanceof BlockHitResult ? (BlockHitResult) var2 : null;
            if (this.Ks == null || !Bh.level.getBlockState(this.Ks.getBlockPos()).getBlock().equals(Blocks.AIR) || !(Bh.player.getMainHandItem().getItem() instanceof BlockItem)) {
                return;
            }
            boolean var3 = Bh.player.getMainHandItem().getItem() instanceof BlockItem;
            if (Bh.options.keyUse.isDown() && var3 && this.Kt <= 0) {
                mx.addon.world.WorldUtils06.Jg(this.Ks.getBlockPos(), false);
                this.Kt = 2;
            }
        }
    }

    public AirPlace() {
        super((String) "AirPlace", mx.addon.module.Category.Player);
        this.grimBypass = this.bA(new mx.addon.setting.BooleanSetting((String) "GrimBypass", false));
        this.crosshair = this.bA(new mx.addon.setting.BooleanSetting((String) "Crosshair", true).B());
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5.0, 0.0, 6.0, this.crosshair::y));
        this.fill = this.by(new mx.addon.setting.ColorSetting((String) "Fill", new Color(255, 0, 0, 50), this.crosshair::y).f(true));
        this.box = this.by(new mx.addon.setting.ColorSetting((String) "Box", new Color(255, 0, 0, 100), this.crosshair::y).f(true));
        this.aU((String) "空气放置");
        Ko = this;
    }

    static {
        NativeLoader.___(314, AirPlace.class);
        NativeRegistration.___314_20(AirPlace.class);
    }

    @Override
    public void M(PoseStack stack) {
        if (this.crosshair.u()) {
            if (this.Ks == null || !Bh.level.getBlockState(this.Ks.getBlockPos()).getBlock().equals(Blocks.AIR) || !(Bh.player.getMainHandItem().getItem() instanceof BlockItem)) {
                return;
            }
            mx.addon.render.WorldRenderHelper.Dr(stack, new AABB(this.Ks.getBlockPos()), this.fill.a(), this.box.a(), this.box.f, this.fill.f);
        }
    }

    private static native Object a(char var0);
}
