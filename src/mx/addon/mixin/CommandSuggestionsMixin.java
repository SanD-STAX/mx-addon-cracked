/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.qx
 * [去混淆] 新类: mx.addon.mixin.CommandSuggestionsMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/components/CommandSuggestions
 */
package mx.addon.mixin;

import mx.addon.render.RenderUtils;
import mx.addon.module.ClientSetting;
import mx.addon.command.Command;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import mx.addon.MxAddon;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.CommandSuggestions;
import org.apache.commons.lang3.StringUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ CommandSuggestions.class })
public abstract class CommandSuggestionsMixin {

    @Final
    @Shadow
    EditBox input;

    @Shadow
    private CompletableFuture pendingSuggestions;

    @Final
    @Shadow
    private List commandUsage;

    @Unique
    private boolean showOutline = false;

    @Shadow
    public abstract void showSuggestions(boolean var1);

    @Inject(at = { @At("HEAD") }, method = { "Lnet/minecraft/client/gui/components/CommandSuggestions;render(Lnet/minecraft/client/gui/GuiGraphics;II)V" })
    private void onRender(GuiGraphics context, int mouseX, int mouseY, CallbackInfo ci) {
        if (this.showOutline) {
            int var5 = this.input.getX() - 3;
            int var6 = this.input.getY() - 3;
            RenderUtils.dH(context.pose(), var5, var6, this.input.getWidth() + 1, 1.0F, ClientSetting.Xp.H.a().getRGB());
            RenderUtils.dH(context.pose(), var5, var6 + this.input.getHeight() + 1, this.input.getWidth() + 1, 1.0F, ClientSetting.Xp.H.a().getRGB());
            RenderUtils.dH(context.pose(), var5, var6, 1.0F, this.input.getHeight() + 1, ClientSetting.Xp.H.a().getRGB());
            RenderUtils.dH(context.pose(), var5 + this.input.getWidth() + 1, var6, 1.0F, this.input.getHeight() + 2, ClientSetting.Xp.H.a().getRGB());
        }
    }

    @Inject(at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/EditBox;getCursorPosition()I", ordinal = 0) }, method = { "Lnet/minecraft/client/gui/components/CommandSuggestions;updateCommandInfo()V" })
    private void onRefresh(CallbackInfo ci) {
        String var2 = MxAddon.a();
        String var3 = this.input.getValue();
        this.showOutline = var3.startsWith(var2);
        String var4;
        if (!var3.isEmpty() && (var2.startsWith(var4 = var3.substring(0, this.input.getCursorPosition())) || var4.startsWith(var2))) {
            int var5 = 0;
            Matcher var6 = Pattern.compile("(\\s+)").matcher(var4);
            while (var6.find()) {
                var5 = var6.end();
            }
            SuggestionsBuilder var7 = new SuggestionsBuilder(var4, var5);
            if (var4.length() < var2.length()) {
                if (!var2.startsWith(var4)) {
                    return;
                }
                var7.suggest(var2);
            } else {
                if (!var4.startsWith(var2)) {
                    return;
                }
                int var8 = StringUtils.countMatches(var4, " ");
                List var9 = Arrays.asList(var4.split(" "));
                if (var8 == 0) {
                    for (Object var13 : MxAddon.k.HU().keySet().toArray()) {
                        String var14 = (String) var13;
                        var7.suggest(MxAddon.a() + var14 + " ");
                    }
                } else {
                    if (var9.isEmpty()) {
                        return;
                    }
                    Command var16 = MxAddon.k.HT(((String) var9.getFirst()).substring(var2.length()));
                    if (var16 == null) {
                        this.commandUsage.add(Component.nullToEmpty(" §4no commands found: §f" + ((String) var9.getFirst()).substring(var2.length())).getVisualOrderText());
                        return;
                    }
                    String[] var17 = var16.K(var8, var9);
                    if (var17 == null || var17.length == 0) {
                        return;
                    }
                    for (String var15 : var17) {
                        var7.suggest(var15 + " ");
                    }
                }
            }
            this.pendingSuggestions = var7.buildFuture();
            this.showSuggestions(false);
        }
    }
}
