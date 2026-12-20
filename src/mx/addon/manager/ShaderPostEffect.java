/*
 * [去混淆] 原类: a.a.a.c.a.B
 * [去混淆] 新类: mx.addon.manager.ShaderPostEffect
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.pipeline.RenderTarget;

public class ShaderPostEffect extends RenderTarget {

    public ShaderPostEffect(int width, int height) {
        super(false);
        RenderSystem.assertOnRenderThreadOrInit();
        this.resize(width, height, true);
        this.setClearColor(0.0F, 0.0F, 0.0F, 0.0F);
    }
}
