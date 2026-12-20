/*
 * [去混淆] 原类: a.a.a.a.c.g
 * [去混淆] 新类: mx.addon.bridge.GuiMessageExtension
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.bridge;

import mx.addon.math.AnimationTimer;

public interface GuiMessageExtension {

    void mxClient$setSync(boolean var1);

    AnimationTimer mxClient$getFade();

    int mxClient$getMessageId();

    void mxClient$setMessageId(int var1);

    boolean mxClient$getSync();

    void mxClient$setFade(AnimationTimer var1);
}
