/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.qf
 * [去混淆] 新类: mx.addon.mixin.PostChainMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/PostChain
 */
package mx.addon.mixin;

import mx.addon.bridge.ShaderHookAccess;
import mx.addon.accessor.PostPassAccessor;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ PostChain.class })
public class PostChainMixin implements ShaderHookAccess {

    @Unique
    private List fakedBufferNames;

    @Shadow
    @Final
    private Map customRenderTargets;

    @Shadow
    @Final
    private List passes;

    @Override
    public void mxClient$addHook(String name, RenderTarget buffer) {
        if (this.fakedBufferNames == null) {
            this.fakedBufferNames = new ArrayList();
        }
        RenderTarget var3 = (RenderTarget) this.customRenderTargets.get(name);
        if (var3 != buffer) {
            if (var3 != null) {
                for (PostPass var5 : (java.lang.Iterable<PostPass>) (this.passes)) {
                    if (var5.inTarget == var3) {
                        ((PostPassAccessor) var5).setInput(buffer);
                    }
                    if (var5.outTarget == var3) {
                        ((PostPassAccessor) var5).setOutput(buffer);
                    }
                }
                this.customRenderTargets.remove(name);
                this.fakedBufferNames.remove(name);
                var3.destroyBuffers();
            }
            this.customRenderTargets.put(name, buffer);
            this.fakedBufferNames.add(name);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/PostChain;close()V" }, at = { @At("HEAD") })
    void deleteFakeBuffersHook(CallbackInfo ci) {
        if (this.fakedBufferNames != null) {
            for (String var3 : (java.lang.Iterable<String>) (this.fakedBufferNames)) {
                this.customRenderTargets.remove(var3);
            }
        }
    }
}
