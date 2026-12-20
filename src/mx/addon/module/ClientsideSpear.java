/*
 * [去混淆] 原类: a.a.a.b.a.a.c.k
 * [去混淆] 新类: mx.addon.module.ClientsideSpear
 * [去混淆] 真实模块名: ClientsideSpear
 * [去混淆] 角色: Player 分类模块类（真实模块名: ClientsideSpear）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Quaternionf;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ClientsideSpear extends mx.addon.module.Module {

    public static ServerboundPlayerActionPacket Ab;

    private final mx.addon.setting.BooleanSetting strafeCompatible = this.bA(new mx.addon.setting.BooleanSetting((String) "StrafeCompatible", false)).D((String) "灵活移动兼容");

    public static ClientsideSpear Aa;

    public static boolean $skidonion$639116214;

    public static native void tz(float elapsed, int dir, PoseStack matrices);

    public static native void ty(float swingProgress, PoseStack matrices, int sign);

    private static native HumanoidArm tC(LivingEntity entity);

    public static native void tx();

    public static native float tH(float f);

    public ClientsideSpear() {
        super((String) "ClientsideSpear", mx.addon.module.Category.Player);
        this.aU((String) "客户端长矛");
        Aa = this;
    }

    public static native float tF(float val, float start, float end);

    static {
        NativeLoader.___(200, ClientsideSpear.class);
        NativeRegistration.___200_70(ClientsideSpear.class);
    }

    public static native float tG(float f);

    public static native void tA(ModelPart arm, ModelPart head, boolean right, ItemStack stack, LivingEntity entity);

    public static native void tB(ModelPart rightArm, ModelPart leftArm, ModelPart body, LivingEntity entity);

    public static native void tJ(PoseStack ms, Quaternionf q, float x, float y, float z);

    public static native float tI(float f);

    private static native String tD();

    @EventSubscribe(c = -200)
    private void kE(mx.addon.event.PacketReceiveEvent event) {
        if (this.strafeCompatible.u() && Bh.player != null && event.o() instanceof ClientboundSetEntityMotionPacket var3 && var3.getId() == Bh.player.getId()) {
            mx.addon.module.Strafe.ab = new Vec3(var3.getXa(), 0.0, var3.getZa());
        }
    }

    @EventSubscribe(c = 200)
    private void pz(mx.addon.event.RenderHandEvent event) {
        if (mx.addon.world.WorldUtils04.a(event.c()) && Bh.player != null) {
            float var2 = Bh.player.oAttackAnim;
            float var3 = Bh.player.attackAnim;
            float var4 = var3 >= var2 ? Mth.lerp(event.e(), var2, var3) : var3;
            if (var4 > 0.0F) {
                int var5 = event.b() == InteractionHand.MAIN_HAND ? 1 : -1;
                ty(var4, event.f(), var5);
            }
            if (Bh.player.isUsingItem() && Bh.player.getUsedItemHand() == event.b()) {
                float var9 = event.c().getUseDuration(Bh.player);
                float var6 = Bh.player.getUseItemRemainingTicks();
                float var7 = var9 - (var6 - event.e() + 1.0F);
                HumanoidArm var8 = event.b() == InteractionHand.MAIN_HAND ? Bh.player.getMainArm() : Bh.player.getMainArm().getOpposite();
                tz(var7, var8 == HumanoidArm.RIGHT ? 1 : -1, event.f());
            }
        }
    }

    public static native int[] tE(String material);

    private static native Object tK(char var0);
}
