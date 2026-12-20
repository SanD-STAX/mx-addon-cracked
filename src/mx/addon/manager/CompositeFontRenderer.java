/*
 * [去混淆] 原类: a.a.a.c.a.h
 * [去混淆] 新类: mx.addon.manager.CompositeFontRenderer
 * [去混淆] 运行语义名: CompositeFontRenderer（manager；依据: ClientFontManager with wrapped resource+alternate fonts (FontManager.d)）
 * [去混淆] 角色: ManagerSupport helper
 */
package mx.addon.manager;

import mx.addon.module.Fonts;
import java.awt.Font;
import com.mojang.blaze3d.vertex.PoseStack;

class CompositeFontRenderer extends mx.addon.gui.font.ClientFontManager {

    @Override
    public void i(PoseStack stack, String s, float x, float y, float r, float g, float elementCodec, float keyCodec, boolean shadow) {
        float var10 = 0.0F;
        float var11 = 0.0F;
        if (FontManager.a()) {
            var10 = mx.addon.module.Fonts.RN.RR.Q();
            var11 = mx.addon.module.Fonts.RN.RQ.Q();
        }
        super.i(stack, s, x + var10, y + var11, r, g, elementCodec, keyCodec, shadow);
    }

    CompositeFontRenderer(Font font, Font secondFont, float sizePx) {
        super(font, secondFont, sizePx);
    }
}
