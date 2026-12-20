/*
 * [去混淆] 原类: a.a.a.a.a.a.g
 * [去混淆] 新类: mx.addon.event.WorldRenderEvent
 * [去混淆] 运行语义名: WorldRenderEvent（event；依据: ModuleManager fires with PoseStack and tickDelta）
 * [去混淆] 角色: 事件对象（RenderEvent）
 */
package mx.addon.event;

import java.awt.Color;
import net.minecraft.world.phys.AABB;
import com.mojang.blaze3d.vertex.PoseStack;

public class WorldRenderEvent {

    public PoseStack b;

    public float c;

    private static final WorldRenderEvent a = new WorldRenderEvent();

    public void b(AABB box, Color color) {
        mx.addon.render.WorldRenderHelper.Do(this.b, box, color);
    }

    public void c(AABB box, Color color) {
        mx.addon.render.WorldRenderHelper.Dn(this.b, box, color);
    }

    public static WorldRenderEvent a(PoseStack matrixStack, float tickDelta) {
        a.b = matrixStack;
        a.c = tickDelta;
        return a;
    }
}
