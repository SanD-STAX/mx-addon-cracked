/*
 * [去混淆] 原类: a.a.a.a.b.g.a
 * [去混淆] 新类: mx.addon.compat.InteractionCallback
 * [去混淆] 运行语义名: InteractionCallback（compat；依据: implements static Handler with onInteraction(hand,pos) and onAttack()）
 * [去混淆] 角色: CompatHelper helper
 */
package mx.addon.compat;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.Handler;

class InteractionCallback implements Handler {
    // [field-restore] restored from original class
    boolean[] a = new boolean[256];


    public void onInteraction(InteractionHand hand, Vec3 pos) {
    }

    public void onAttack() {
        this.a[0] = true;
    }

    public void onInteraction(InteractionHand hand) {
    }

    InteractionCallback(boolean[] var1) {
        this.a = var1;
    }
}
