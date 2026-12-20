/*
 * [去混淆] 原类: a.a.a.b.a.a.b.M
 * [去混淆] 新类: mx.addon.module.AlienPunctuation
 * [去混淆] 真实模块名: AlienPunctuation
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AlienPunctuation）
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

public class AlienPunctuation extends mx.addon.module.Module {

    private boolean Hn;

    private static int[] Tu;

    private final ConcurrentHashMap RX;

    public static AlienPunctuation Tt;

    private final mx.addon.setting.BooleanSetting ignoreAffix;

    private final mx.addon.setting.BooleanSetting sound = this.bA(new mx.addon.setting.BooleanSetting((String) "Sound", true)).D((String) "声音");

    private final mx.addon.setting.DoubleSetting clearTime = this.bz(new mx.addon.setting.DoubleSetting((String) "ClearTime", 10.0, 0.0, 100.0, 0.1).X((String) "s")).Z((String) "清除时间");

    private final mx.addon.setting.ColorSetting color = this.by(new mx.addon.setting.ColorSetting((String) "Color", new Color(255, 255, 255, 100))).h((String) "颜色");

    private final mx.addon.setting.StringSetting encryptKey;

    private final mx.addon.setting.KeybindSetting enemySpot = this.bC(new mx.addon.setting.KeybindSetting((String) "EnemySpot", -1)).o((String) "敌人发现");

    public static boolean $skidonion$441920363;

    private static native int GP(char c);

    private native boolean gP(String str);

    @Override
    public void M(PoseStack matrixStack) {
        for (AlienPunctuationMarker var3 : (java.lang.Iterable<AlienPunctuationMarker>) (this.RX.values())) {
            mx.addon.render.WorldRenderHelper.Dn(matrixStack, new AABB(var3.m.getX() + 0.25, -60.0, var3.m.getZ() + 0.25, var3.m.getX() + 0.75, 320.0, var3.m.getZ() + 0.75), var3.n);
        }
    }

    private static native boolean HM(String text, int start, int end);

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        this.RX.values().removeIf(t -> ((AlienPunctuationMarker) t).h.d(this.clearTime.O()));
        if (this.enemySpot.p() && Bh.screen == null) {
            HitResult var2;
            if (!this.Hn && (var2 = Bh.getCameraEntity().pick(256.0, 0.0F, false)) instanceof BlockHitResult) {
                BlockHitResult var3 = (BlockHitResult) var2;
                BlockPos var4 = var3.getBlockPos();
                String var5 = this.HK("EnemyHere {" + var4.getX() + "," + var4.getY() + "," + var4.getZ() + "}");
                if (var5 != null && Bh.player != null) {
                    Bh.getConnection().sendChat(var5);
                }
                this.RX.put((String) "Local", new AlienPunctuationMarker((String) "Local", new mx.addon.world.WorldUtils02(var4.getX(), var4.getY(), var4.getZ()), this.color.a(), new mx.addon.math.CooldownTimer()));
                mx.addon.manager.CommandManager.bm("Marked locally at §r(" + var4.getX() + ", " + var4.getY() + ", " + var4.getZ() + ")");
            }
            this.Hn = true;
        } else {
            this.Hn = false;
        }
    }

    @EventSubscribe
    private native void GE(mx.addon.event.PacketReceiveEvent event);

    static {
        NativeLoader.___(424, AlienPunctuation.class);
        NativeRegistration.___424_90(AlienPunctuation.class);
    }

    public AlienPunctuation() {
        super((String) "AlienPunctuation", mx.addon.module.Category.Misc);
        this.encryptKey = this.bx(new mx.addon.setting.StringSetting((String) "EncryptKey", (String) "IDKWTFTHIS")).ah((String) "加密密钥");
        this.ignoreAffix = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreAffix", true)).D((String) "无视前后缀");
        this.RX = new ConcurrentHashMap();
        this.Hn = false;
        this.aU((String) "Alien标点");
        Tt = this;
    }

    public native String HK(String strToEncrypt);

    public native void GF(String s);

    @Override
    public void z() {
        this.RX.clear();
    }

    private static native String GR(String text);

    private native String HL(String text, boolean ignoreAffix);

    public static native SecretKeySpec GD(String myKey);

    public native String HJ(String strToDecrypt);

    @Override
    public void D(GuiGraphics context, float tickDelta) {
        for (AlienPunctuationMarker var4 : (java.lang.Iterable<AlienPunctuationMarker>) (this.RX.values())) {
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

    private static native Object HO(char var0);
}
