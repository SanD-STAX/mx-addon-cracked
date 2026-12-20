/*
 * [去混淆] 原类: a.a.a.a.a.a.b
 * [去混淆] 新类: mx.addon.event.RenderHandEvent
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import com.mojang.blaze3d.vertex.PoseStack;

public class RenderHandEvent extends mx.addon.event.Event {

    private PoseStack f;

    private ItemStack c;

    private float d;

    private InteractionHand b;

    private float e;

    private static final RenderHandEvent a = new RenderHandEvent();

    public ItemStack c() {
        return this.c;
    }

    public float d() {
        return this.d;
    }

    public PoseStack f() {
        return this.f;
    }

    private RenderHandEvent() {
    }

    public static RenderHandEvent a(InteractionHand hand, ItemStack item, float equipProgress, float tickDelta, PoseStack stack) {
        a.b = hand;
        a.c = item;
        a.d = equipProgress;
        a.e = tickDelta;
        a.f = stack;
        return a;
    }

    public InteractionHand b() {
        return this.b;
    }

    public float e() {
        return this.e;
    }
}
