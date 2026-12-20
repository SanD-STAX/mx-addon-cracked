/*
 * [去混淆] 原类: a.a.a.b.a.a.e.t
 * [去混淆] 新类: mx.addon.module.PlayerDoll
 * [去混淆] 真实模块名: PlayerDoll
 * [去混淆] 角色: HUD 分类模块类（真实模块名: PlayerDoll）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import com.mojang.blaze3d.platform.Lighting;
import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import org.joml.Quaternionf;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PlayerDoll extends mx.addon.module.Module {

    public static PlayerDoll UG;

    public static boolean $skidonion$904498875;

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        if (!bG()) {
            float var3 = MxAddon.A.Pb.h();
            float var4 = MxAddon.A.Pb.i();
            float var5 = MxAddon.A.Pb.k();
            float var6 = MxAddon.A.Pb.j();
            float var7 = Math.max(var6 * 0.7F, 10.0F);
            float var8 = var7 / 1.8F;
            float var9 = var3 + var5 / 2.0F;
            float var10 = var4 + var6 / 2.0F;
            PoseStack var11 = drawContext.pose();
            var11.pushPose();
            var11.translate(var9, var10, 50.0);
            var11.scale(var8, var8, -var8);
            var11.translate(0.0F, 0.9F, 0.0F);
            var11.mulPose(new Quaternionf().rotateZ((float) Math.PI));
            Lighting.setupForEntityInInventory();
            EntityRenderDispatcher var12 = Bh.getEntityRenderDispatcher();
            var12.overrideCameraOrientation(new Quaternionf().rotateZ((float) Math.PI).rotateY((float) Math.PI));
            var12.setRenderShadow(false);
            var12.render(Bh.player, 0.0, 0.0, 0.0, 0.0F, tickDelta, var11, drawContext.bufferSource(), 15728880);
            drawContext.flush();
            var12.setRenderShadow(true);
            var11.popPose();
            Lighting.setupFor3DItems();
        }
    }

    static {
        NativeLoader.___(433, PlayerDoll.class);
        NativeRegistration.___433_10(PlayerDoll.class);
    }

    public PlayerDoll() {
        super((String) "PlayerDoll", mx.addon.module.Category.HUD);
        this.aU((String) "玩家玩偶");
        UG = this;
    }

    private static native Object a(char var0);
}
