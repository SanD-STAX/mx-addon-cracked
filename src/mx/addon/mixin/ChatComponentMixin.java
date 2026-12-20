/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.en
 * [去混淆] 新类: mx.addon.mixin.ChatComponentMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/components/ChatComponent
 */
package mx.addon.mixin;

import mx.addon.math.AnimationTimer;
import mx.addon.math.EasingFunction;
import mx.addon.render.ColorGradientUtils;
import mx.addon.bridge.MixinBridge03;
import mx.addon.bridge.GuiMessageExtension;
import mx.addon.module.IRC;
import mx.addon.module.ClientSetting;
import com.llamalad7.mixinextras.sugar.Local;
import mx.addon.accessor.ChatComponentAccessor;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.chat.Component;
import net.minecraft.client.GuiMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.client.GuiMessageTag;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ChatComponent.class })
public abstract class ChatComponentMixin implements MixinBridge03 {

    @Unique
    private int nextMessageId = 0;

    @Unique
    private boolean nextSync;

    @Unique
    private int chatLineIndex;

    @Final
    @Shadow
    private List trimmedMessages;

    @Shadow
    @Final
    private List allMessages;

    @Inject(method = { "Lnet/minecraft/client/gui/components/ChatComponent;<init>(Lnet/minecraft/client/Minecraft;)V" }, at = { @At("TAIL") })
    public void onInit(Minecraft client, CallbackInfo ci) {
        ((ChatComponentAccessor) this).setMessages(new CopyOnWriteArrayList());
        ((ChatComponentAccessor) this).setVisibleMessages(new CopyOnWriteArrayList());
    }

    @Override
    public void mxClient$addMessage(Component message, int id) {
        this.nextMessageId = id;
        this.nextSync = true;
        this.addMessage(message);
        this.nextSync = false;
        this.nextMessageId = 0;
    }

    @Override
    public void mxClient$addMessage(Component message) {
        this.nextSync = true;
        this.addMessage(message);
        this.nextSync = false;
    }

    @Override
    public void mxClient$addMessageOutSync(Component message, int id) {
        this.nextMessageId = id;
        this.addMessage(message);
        this.nextMessageId = 0;
    }

    @Inject(method = { "Lnet/minecraft/client/gui/components/ChatComponent;addMessageToDisplayQueue(Lnet/minecraft/client/GuiMessage;)V" }, at = { @At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V", ordinal = 0, shift = Shift.AFTER) })
    private void onAddMessageAfterNewChatHudLineVisible(GuiMessage message, CallbackInfo ci) {
        GuiMessageExtension var3 = (GuiMessageExtension) this.trimmedMessages.getFirst();
        if (var3 != null) {
            var3.mxClient$setMessageId(this.nextMessageId);
            var3.mxClient$setSync(this.nextSync);
            var3.mxClient$setFade(new AnimationTimer(ClientSetting.Xp.wN.Q()));
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/components/ChatComponent;addMessageToQueue(Lnet/minecraft/client/GuiMessage;)V" }, at = { @At(value = "INVOKE", target = "Ljava/util/List;add(ILjava/lang/Object;)V", ordinal = 0, shift = Shift.AFTER) })
    private void onAddMessageAfterNewChatHudLine(GuiMessage message, CallbackInfo ci) {
        GuiMessageExtension var3 = (GuiMessageExtension) this.allMessages.getFirst();
        if (var3 != null) {
            var3.mxClient$setMessageId(this.nextMessageId);
            var3.mxClient$setSync(this.nextSync);
            var3.mxClient$setFade(new AnimationTimer(ClientSetting.Xp.wN.Q()));
        }
    }

    @ModifyVariable(method = { "Lnet/minecraft/client/gui/components/ChatComponent;addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V" }, at = @At("HEAD"), argsOnly = true, index = 1, require = 0)
    private Component mxUserChatTag(Component message) {
        return IRC.Gq(message);
    }

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/gui/components/ChatComponent;addMessage(Lnet/minecraft/network/chat/Component;Lnet/minecraft/network/chat/MessageSignature;Lnet/minecraft/client/GuiMessageTag;)V" })
    private void onAddMessage(Component message, MessageSignature signatureData, GuiMessageTag indicator, CallbackInfo ci) {
        if (this.nextMessageId != 0) {
            this.trimmedMessages.removeIf(msg -> ((GuiMessageExtension) msg).mxClient$getMessageId() == this.nextMessageId);
            this.allMessages.removeIf(msg -> ((GuiMessageExtension) msg).mxClient$getMessageId() == this.nextMessageId);
        }
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/components/ChatComponent;addMessageToDisplayQueue(Lnet/minecraft/client/GuiMessage;)V" }, at = @At(value = "INVOKE", target = "Ljava/util/List;size()I", ordinal = 2, remap = false), require = 0)
    public int chatLinesSize(List list) {
        return ClientSetting.Xp.bb() && ClientSetting.Xp.infiniteChat.u() ? -2147483647 : list.size();
    }

    @Redirect(method = { "Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;IIIZ)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Lnet/minecraft/util/FormattedCharSequence;III)I"), require = 0)
    private int drawStringWithShadow(GuiGraphics drawContext, Font textRenderer, FormattedCharSequence text, int x, int y, int color) {
        GuiMessageExtension var7 = (GuiMessageExtension) this.trimmedMessages.get(this.chatLineIndex);
        if (var7 != null) {
            AnimationTimer var8 = var7.mxClient$getFade();
            double var9 = var8 == null ? 0.0 : var8.g((EasingFunction) ClientSetting.Xp.wO.al());
            double var11 = 1.0 - var9;
            x += (int) (var11 * ClientSetting.Xp.offset.O());
            double var13 = Math.max(10.0, (color >> 24 & 0xFF) * var9);
            return var7.mxClient$getSync() ? drawContext.drawString(textRenderer, text, x, y, ColorGradientUtils.d(ClientSetting.Xp.H.a(), ClientSetting.Xp.iu.u() ? (int) var13 : color >> 24 & 0xFF).getRGB()) : drawContext.drawString(textRenderer, text, x, y, ColorGradientUtils.e(color, ClientSetting.Xp.iu.u() ? (int) var13 : color >> 24 & 0xFF));
        } else {
            return drawContext.drawString(textRenderer, text, x, y, color);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;IIIZ)V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/GuiMessage$Line;comp_895()I") })
    public void getChatLineIndex(CallbackInfo ci, @Local(ordinal = 13) int chatLineIndex) {
        this.chatLineIndex = chatLineIndex;
    }

    @ModifyVariable(method = { "Lnet/minecraft/client/gui/components/ChatComponent;render(Lnet/minecraft/client/gui/GuiGraphics;IIIZ)V" }, at = @At("STORE"))
    private GuiMessageTag removeMessageIndicator(GuiMessageTag messageIndicator) {
        return ClientSetting.Xp.hideIndicator.u() ? null : messageIndicator;
    }

    @Shadow
    public abstract void addMessage(Component var1);

    @Shadow
    public int getWidth() {
        return 0;
    }
}
