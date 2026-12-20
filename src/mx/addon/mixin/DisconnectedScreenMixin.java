/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.rm
 * [去混淆] 新类: mx.addon.mixin.DisconnectedScreenMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/gui/screens/DisconnectedScreen
 */
package mx.addon.mixin;

import mx.addon.render.MinecraftHolder;
import mx.addon.module.AutoReconnect;
import it.unimi.dsi.fastutil.Pair;
import net.minecraft.network.chat.Component;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.components.Button.Builder;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ DisconnectedScreen.class })
public abstract class DisconnectedScreenMixin extends Screen {

    @Shadow
    @Final
    private LinearLayout layout;

    @Unique
    private Button reconnectBtn;

    @Unique
    private double time = AutoReconnect.Ve.bA.O() * 20.0;

    protected DisconnectedScreenMixin(Component title) {
        super(title);
    }

    @Inject(method = { "Lnet/minecraft/client/gui/screens/DisconnectedScreen;init()V" }, at = { @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/layouts/LinearLayout;arrangeElements()V", shift = Shift.BEFORE) })
    private void addButtons(CallbackInfo ci) {
        if (AutoReconnect.Ve.Vq != null) {
            this.reconnectBtn = new Builder(Component.literal(this.getText()), button -> this.tryConnecting()).build();
            this.layout.addChild(this.reconnectBtn);
        }
    }

    public void tick() {
        if (AutoReconnect.Ve.IJ() && AutoReconnect.Ve.Vq != null) {
            if (this.time <= 0.0) {
                this.tryConnecting();
            } else {
                this.time--;
                if (this.reconnectBtn != null) {
                    this.reconnectBtn.setMessage(Component.literal(this.getText()));
                }
            }
        }
    }

    @Unique
    private String getText() {
        String var1 = "Reconnect";
        if (AutoReconnect.Ve.IJ()) {
            var1 = var1 + " " + String.format("(%.1f)", this.time / 20.0);
        }
        return var1;
    }

    @Unique
    private void tryConnecting() {
        Pair var1 = AutoReconnect.Ve.Vq;
        ConnectScreen.startConnecting(new TitleScreen(), MinecraftHolder.Bh, (ServerAddress) var1.left(), (ServerData) var1.right(), false, null);
    }
}
