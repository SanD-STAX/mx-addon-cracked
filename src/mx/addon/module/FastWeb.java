/*
 * [去混淆] 原类: a.a.a.b.a.a.g.V
 * [去混淆] 新类: mx.addon.module.FastWeb
 * [去混淆] 真实模块名: FastWeb
 * [去混淆] 角色: Movement 分类模块类（真实模块名: FastWeb）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FastWeb extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting rp;

    public final mx.addon.setting.BooleanSetting onlySneak;

    public final mx.addon.setting.DoubleSetting ySpeed;

    public final mx.addon.setting.DoubleSetting xzSpeed;

    public final mx.addon.setting.BooleanSetting abortPacket;

    private final mx.addon.setting.DoubleSetting speed;

    private boolean Aw;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", FastWebMode.jh));

    public static FastWeb Ku;

    public static boolean $skidonion$1676040487;

    @EventSubscribe(c = -100)
    public void lq(mx.addon.event.TimerEvent event) {
        if (this.Aw && this.j.al() == FastWebMode.ji) {
            event.ai(this.speed.P());
        }
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        boolean var2 = this.Aw = !Bh.player.onGround() && (Bh.options.keyShift.isDown() || !this.onlySneak.u()) && MxAddon.g.iA(Bh.player);
        if (this.Aw && this.j.aq(FastWebMode.jh)) {
            mx.addon.nativebridge.NativeBridge01.af(-this.speed.O());
        }
        if (this.rp.u() && (Bh.options.keyShift.isDown() || !this.onlySneak.u())) {
            for (BlockPos var4 : (java.lang.Iterable<BlockPos>) (this.AE())) {
                if (this.abortPacket.u()) {
                    Bh.getConnection().send(new ServerboundPlayerActionPacket(Action.ABORT_DESTROY_BLOCK, var4, Direction.DOWN));
                }
                Bh.getConnection().send(new ServerboundPlayerActionPacket(Action.STOP_DESTROY_BLOCK, var4, Direction.DOWN));
            }
        }
    }

    public native List AE();

    static {
        NativeLoader.___(315, FastWeb.class);
        NativeRegistration.___315_60(FastWeb.class);
    }

    @Override
    public String ak() {
        return ((FastWebMode) this.j.al()).name();
    }

    public FastWeb() {
        super((String) "FastWeb", (String) "So you don't need to keep timer on keybind", mx.addon.module.Category.Movement);
        this.onlySneak = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlySneak", true));
        this.rp = this.bA(new mx.addon.setting.BooleanSetting((String) "Grim", false).B());
        this.abortPacket = this.bA(new mx.addon.setting.BooleanSetting((String) "AbortPacket", true, this.rp::y));
        this.xzSpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "XZSpeed", 25.0, 0.0, 100.0, 0.1, () -> this.j.al() == FastWebMode.jj).X((String) "%"));
        this.ySpeed = this.bz(new mx.addon.setting.DoubleSetting((String) "YSpeed", 100.0, 0.0, 100.0, 0.1, () -> this.j.al() == FastWebMode.jj).X((String) "%"));
        this.speed = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 3.0, 0.0, 8.0, () -> this.j.al() == FastWebMode.jh || this.j.al() == FastWebMode.ji));
        this.Aw = false;
        this.aU((String) "蜘蛛网加速");
        Ku = this;
    }

    private static native Object AF(char var0);
}
