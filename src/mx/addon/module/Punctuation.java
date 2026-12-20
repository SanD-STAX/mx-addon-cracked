/*
 * [去混淆] 原类: a.a.a.b.a.a.b.J
 * [去混淆] 新类: mx.addon.module.Punctuation
 * [去混淆] 真实模块名: Punctuation
 * [去混淆] 角色: Misc 分类模块类（真实模块名: Punctuation）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.awt.Color;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.spec.SecretKeySpec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.phys.BlockHitResult;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Punctuation extends mx.addon.module.Module {

    private static int[] RZ;

    private final mx.addon.setting.BooleanSetting ignoreAffix;

    private static char[] RY;

    private final mx.addon.setting.KeybindSetting enemySpot;

    private static int Sb;

    public static Punctuation RS;

    private static byte Sa;

    private final mx.addon.setting.ColorSetting color;

    private final mx.addon.setting.BooleanSetting sound = this.bA(new mx.addon.setting.BooleanSetting((String) "Sound", true)).D((String) "声音");

    private final mx.addon.setting.StringSetting encryptKey;

    private boolean Hn;

    private final mx.addon.setting.DoubleSetting clearTime = this.bz(new mx.addon.setting.DoubleSetting((String) "ClearTime", 10.0, 0.0, 100.0, 0.1).X((String) "s")).Z((String) "清除时间");

    private final ConcurrentHashMap RX;

    public static boolean $skidonion$617360488;

    public Punctuation() {
        super((String) "Punctuation", mx.addon.module.Category.Misc);
        this.color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 100))).h((String) "颜色");
        this.enemySpot = this.bC(new mx.addon.setting.KeybindSetting((String) "EnemySpot", -1)).o((String) "敌人发现");
        this.encryptKey = this.bx(new mx.addon.setting.StringSetting((String) "EncryptKey", (String) "IDKWTFTHIS")).ah((String) "加密密钥");
        this.ignoreAffix = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreAffix", true)).D((String) "无视前后缀");
        this.RX = new ConcurrentHashMap();
        this.Hn = false;
        this.aU((String) "MX标点");
        RS = this;
    }

    private static native String GR(String text);

    public native byte[] GG(String strToDecrypt);

    private static native int[] GO(String key, int length);

    private static native int GJ(byte[] data, int offset);

    private native byte[] GQ(String text, boolean ignoreAffix);

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.RX.values().removeIf(t -> ((mx.addon.module.PunctuationMarker) t).h.d(this.clearTime.O()));
        if (this.enemySpot.p() && Bh.screen == null) {
            HitResult var2;
            if (!this.Hn && (var2 = Bh.getCameraEntity().pick(256.0, 0.0F, false)) instanceof BlockHitResult) {
                BlockHitResult var3 = (BlockHitResult) var2;
                BlockPos var4 = var3.getBlockPos();
                byte[] var5 = new byte[14];
                var5[0] = 77;
                GI(var5, 1, var4.getX());
                GI(var5, 5, var4.getY());
                GI(var5, 9, var4.getZ());
                var5[13] = GK(var5);
                String var6 = this.GH(var5);
                if (var6 != null && Bh.player != null) {
                    Bh.getConnection().sendChat(var6);
                }
                this.RX.put((String) "Local", new PunctuationMarker((String) "Local", new mx.addon.world.WorldUtils02(var4.getX(), var4.getY(), var4.getZ()), this.color.a(), new mx.addon.math.CooldownTimer()));
                mx.addon.manager.CommandManager.bm("Marked locally at §r(" + var4.getX() + ", " + var4.getY() + ", " + var4.getZ() + ")");
            }
            this.Hn = true;
        } else {
            this.Hn = false;
        }
    }

    private static native boolean GL(byte[] data);

    public static native SecretKeySpec GD(String myKey);

    @EventSubscribe
    private native void GE(mx.addon.event.PacketReceiveEvent event);

    static {
        NativeLoader.___(397, Punctuation.class);
        NativeRegistration.___397_130(Punctuation.class);
    }

    public native String GH(byte[] payload);

    private static native byte[] GN(String key, String text);

    private static native byte GK(byte[] data);

    @Override
    public void M(PoseStack matrixStack) {
        for (PunctuationMarker var3 : (java.lang.Iterable<PunctuationMarker>) (this.RX.values())) {
            mx.addon.render.WorldRenderHelper.Dn(matrixStack, new AABB(var3.m.getX() + 0.25, -60.0, var3.m.getZ() + 0.25, var3.m.getX() + 0.75, 320.0, var3.m.getZ() + 0.75), var3.n);
        }
    }

    public native void GF(String s);

    private static native void GI(byte[] data, int offset, int value);

    private static native int GP(char c);

    @Override
    public void z() {
        this.RX.clear();
    }

    private static native String GM(String key, byte[] data);

    @Override
    public void D(GuiGraphics context, float tickDelta) {
        for (PunctuationMarker var4 : (java.lang.Iterable<PunctuationMarker>) (this.RX.values())) {
            Vec3 var5 = mx.addon.render.TextRenderer.zP(var4.m.getCenter().add(0.0, 1.0, 0.0));
            String var6 = "§a" + var4.l + " §f(" + var4.m.getX() + ", " + var4.m.getY() + ", " + var4.m.getZ() + ")";
            if (var5.z > 0.0 && var5.z < 1.0) {
                double var7 = var5.x;
                double var9 = var5.y;
                double var11 = Math.max(var5.x, var5.z);
                float var13 = (float) (var11 - var7) / 2.0F;
                float var14 = Bh.font.width(var6);
                float var15 = (float) (var7 + var13 - var14 / 4.0F);
                context.pose().pushPose();
                context.pose().scale(0.5F, 0.5F, 1.0F);
                Font var16 = Bh.font;
                int var17 = (int) var15 * 2;
                Objects.requireNonNull(Bh.font);
                context.drawString(var16, var6, var17, (int) (var9 - 11.0 + 10.799999999999999) * 2, -1, true);
                context.pose().popPose();
            }
        }
    }

    private static native Object GW(char var0);
}
