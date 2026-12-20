/*
 * [去混淆] 原类: a.a.a.b.a.a.d.v
 * [去混淆] 新类: mx.addon.module.XCarry
 * [去混淆] 真实模块名: XCarry
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: XCarry）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PacketSendEvent;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import org.jetbrains.annotations.NotNull;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class XCarry extends mx.addon.module.Module {

    private final mx.addon.setting.DoubleSetting delay;

    private final mx.addon.math.CooldownTimer KB;

    private final mx.addon.setting.BooleanSetting bypass = this.bA(new mx.addon.setting.BooleanSetting((String) "Bypass", false)).D((String) "绕过");

    public static XCarry Kz;

    Screen KC;

    public static boolean $skidonion$245300248;

    public native ItemStack AH(int slot);

    static {
        NativeLoader.___(316, XCarry.class);
        NativeRegistration.___316_10(XCarry.class);
    }

    public native int Ad(Predicate predicate);

    public native int pv(@NotNull Item item);

    public native int zZ();

    public native boolean AF();

    public XCarry() {
        super((String) "XCarry", mx.addon.module.Category.Exploit);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 100.0, 0.0, 200.0, 1.0, this.bypass::y)).Z((String) "延迟");
        this.KB = new mx.addon.math.CooldownTimer();
        this.KC = null;
        this.aU((String) "合成栏携带");
        Kz = this;
    }

    @Override
    public void am() {
        if (Bh.screen != null && !(Bh.screen instanceof PauseScreen) && !(Bh.screen instanceof ChatScreen) && !(Bh.screen instanceof mx.addon.gui.ClickGuiScreen)) {
            this.KC = Bh.screen;
        }
        if (Bh.screen == null && !(this.KC instanceof InventoryScreen)) {
            this.KC = new InventoryScreen(Bh.player);
            Bh.setScreen(this.KC);
            Bh.screen.onClose();
        }
        if (this.bypass.u() && this.KB.e(this.delay.O()) && !(this.KC instanceof InventoryScreen)) {
            this.KB.a();
            Screen var1 = this.KC;
            var1.onClose();
            this.KC = new InventoryScreen(Bh.player);
            Bh.setScreen(this.KC);
            Bh.setScreen(var1);
        }
    }

    public native List AG();

    @EventSubscribe
    public void C(PacketSendEvent event) {
        if (this.KC instanceof InventoryScreen && event.o() instanceof ServerboundContainerClosePacket) {
            event.p();
        }
    }

    private static native Object AI(char var0);
}
