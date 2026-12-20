/*
 * [去混淆] 原类: a.a.a.a.b.b.a
 * [去混淆] 新类: mx.addon.render.DynamicFontTexture
 * [去混淆] 运行语义名: DynamicFontTexture（render；依据: wraps FontResource + BufferedImage and binds shader texture）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.image.BufferedImage;
import org.apache.commons.lang3.RandomStringUtils;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class DynamicFontTexture {

    mx.addon.render.text.FontResource a = new mx.addon.render.text.FontResource("texture/remote/" + RandomStringUtils.randomAlphanumeric(16));

    public void a() {
        RenderSystem.setShaderTexture(0, this.a.b());
    }

    static {
        NativeLoader.___(8, DynamicFontTexture.class);
        NativeRegistration.___8_10(DynamicFontTexture.class);
    }

    public DynamicFontTexture(BufferedImage bufferedImage) {
        RenderUtils.fo(this.a, bufferedImage);
    }
}
