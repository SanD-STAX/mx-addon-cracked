/*
 * [去混淆] 原类: a.a.a.a.c.d
 * [去混淆] 新类: mx.addon.bridge.MixinBridge03
 * [去混淆] 角色: MixinBridge helper
 */
package mx.addon.bridge;

import net.minecraft.network.chat.Component;

public interface MixinBridge03 {

    void mxClient$addMessage(Component var1);

    void mxClient$addMessage(Component var1, int var2);

    void mxClient$addMessageOutSync(Component var1, int var2);
}
