/*
 * [去混淆] 原类: a.a.a.b.a.a.h.ad
 * [去混淆] 新类: mx.addon.module.InteractPacketHandler
 * [去混淆] 运行语义名: InteractPacketHandler（module；依据: implements ServerboundInteractPacket.Handler with onInteraction/onAttack/action types）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType;
import net.minecraft.network.protocol.game.ServerboundInteractPacket.Handler;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class InteractPacketHandler implements Handler {
    // [field-restore] restored from original class
    net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType[] b = new net.minecraft.network.protocol.game.ServerboundInteractPacket.ActionType[256];


    public native void onInteraction(InteractionHand hand, Vec3 pos);

    public native void onAttack();

    public native void onInteraction(InteractionHand hand);

    InteractPacketHandler(ActionType[] var1) {
        this.b = var1;
    }

    static {
        NativeLoader.___(273, InteractPacketHandler.class);
        NativeRegistration.___273_40(InteractPacketHandler.class);
    }
}
