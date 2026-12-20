/*
 * [去混淆] 原类: a.a.a.c.a.J
 * [去混淆] 新类: mx.addon.manager.BlurShaderConfig
 * [去混淆] 角色: BlurShaderConfig - blurarea 后处理参数与 uniform 配置
 */
package mx.addon.manager;

import net.minecraft.resources.ResourceLocation;
import org.ladysnake.satin.api.managed.ManagedShaderEffect;
import org.ladysnake.satin.api.managed.ShaderEffectManager;

public class BlurShaderConfig implements mx.addon.render.MinecraftHolder {

    public static ManagedShaderEffect Vu;

    static Object Vv;

    public void IL(float radius, float startX, float startY, float width, float height, float blurType) {
        float var7 = (float) Bh.getWindow().getGuiScale() / 2.0F;
        Vu.setUniformValue("Radius", radius);
        Vu.setUniformValue("BlurType", blurType);
        Vu.setUniformValue("BlurXY", startX * var7, Bh.getWindow().getScreenHeight() / 2.0F - (startY + height) * var7);
        Vu.setUniformValue("BlurCoord", width * var7, height * var7);
        Vu.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
    }

    public void IM(float radius, float blurType) {
        float var3 = Bh.getWindow().getScreenWidth() / 2.0F;
        float var4 = Bh.getWindow().getScreenHeight() / 2.0F;
        Vu.setUniformValue("Radius", radius);
        Vu.setUniformValue("BlurType", blurType);
        Vu.setUniformValue("BlurXY", 0.0F, 0.0F);
        Vu.setUniformValue("BlurCoord", var3, var4);
        Vu.render(Bh.getTimer().getGameTimeDeltaPartialTick(true));
    }

    public void IK(float radius, float startX, float startY, float width, float height) {
        this.IL(radius, startX, startY, width, height, 0.0F);
    }

    static {
        // [deobfuscated] recovered string pool (5 entries)
      Vv = new Object[] { "Radius", "BlurType", "BlurXY", "BlurCoord", "shaders/post/blurarea.json" };

        Vu = ShaderEffectManager.getInstance().manage(ResourceLocation.parse("shaders/post/blurarea.json"));
    }

    private static Object IN(char var0) {
        return ((Object[]) Vv)[var0];
    }
}
