/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.ig
 * [去混淆] 新类: mx.addon.mixin.GuiMessageLineMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/GuiMessage$Line
 */
package mx.addon.mixin;

import mx.addon.math.AnimationTimer;
import mx.addon.bridge.GuiMessageExtension;
import net.minecraft.client.GuiMessage.Line;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ Line.class })
public class GuiMessageLineMixin implements GuiMessageExtension {

    @Unique
    private int id = 0;

    @Unique
    private boolean sync = false;

    @Unique
    private AnimationTimer fade;

    @Override
    public int mxClient$getMessageId() {
        return this.id;
    }

    @Override
    public void mxClient$setMessageId(int id) {
        this.id = id;
    }

    @Override
    public boolean mxClient$getSync() {
        return this.sync;
    }

    @Override
    public void mxClient$setSync(boolean sync) {
        this.sync = sync;
    }

    @Override
    public AnimationTimer mxClient$getFade() {
        return this.fade;
    }

    @Override
    public void mxClient$setFade(AnimationTimer fade) {
        this.fade = fade;
    }
}
