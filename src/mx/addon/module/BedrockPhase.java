/*
 * [去混淆] 原类: a.a.a.b.a.a.d.e
 * [去混淆] 新类: mx.addon.module.BedrockPhase
 * [去混淆] 真实模块名: BedrockPhase
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: BedrockPhase）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.PlayerMoveEvent;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BedrockPhase extends mx.addon.module.Module {

    private BlockPos ca;

    private final mx.addon.setting.BooleanSetting antiLagBack;

    private final List bY;

    private final mx.addon.setting.DoubleSetting xz = this.bz(new mx.addon.setting.DoubleSetting((String) "XZ", 0.5, 0.0, 1.0, 0.01).Z((String) "XZ"));

    private final mx.addon.setting.DoubleSetting highXz = this.bz(new mx.addon.setting.DoubleSetting((String) "HighXZ", 0.5, 0.0, 0.0, 0.01).Z((String) "高XZ"));

    private final mx.addon.setting.DoubleSetting speed = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 1.0, 1.0, 20.0, 1.0).X((String) "tick").Z((String) "速度"));

    public boolean bZ;

    public static boolean $skidonion$967988826;

    public native void bY();

    static {
        NativeLoader.___(39, BedrockPhase.class);
        NativeRegistration.___39_10(BedrockPhase.class);
    }

    private native Vec3 cb(Vec3 vec, Direction dir, double dist);

    private native Direction ca(Vec3 pos);

    private native ArrayList bZ();

    @Override
    public void am() {
        if (Bh.options.keyUp.isDown() || Bh.options.keyDown.isDown() || Bh.options.keyLeft.isDown() || Bh.options.keyRight.isDown() || Bh.options.keyJump.isDown()) {
            this.bZ = false;
            this.bY.clear();
        } else if (!this.bZ) {
            ArrayList var1 = this.bZ();
            if (!var1.isEmpty()) {
                BlockPos var2 = (BlockPos) var1.get(0);
                if (this.ca != var2) {
                    this.bY();
                    this.ca = var2;
                    this.bZ = false;
                }
                if (!this.bY.isEmpty()) {
                    ServerboundMovePlayerPacket var3 = (ServerboundMovePlayerPacket) this.bY.remove(0);
                    Bh.player.setPos(var3.getX(0.0), var3.getY(0.0), var3.getZ(0.0));
                    Bh.player.connection.send(var3);
                } else {
                    this.bZ = true;
                }
            }
        }
    }

    public BedrockPhase() {
        super((String) "BedrockPhase", mx.addon.module.Category.Exploit);
        this.antiLagBack = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiLagBack", true).D((String) "反回弹"));
        this.bY = new LinkedList();
        this.bZ = false;
        this.aU((String) "卡基岩");
    }

    @Override
    public void v() {
        this.bZ = true;
        this.ca = null;
        this.bY.clear();
    }

    @EventSubscribe
    private void t(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.bY.clear();
        }
    }

    @EventSubscribe
    private void bX(PlayerMoveEvent event) {
        if (this.antiLagBack.u()) {
            Vec3 var2 = new Vec3(event.K(), event.L(), 0.0).scale(1.01).add(0.0, 0.5, 0.0).add(Bh.player.position());
            Vec3 var3 = new Vec3(0.0, event.L(), event.M()).scale(1.01).add(0.0, 0.5, 0.0).add(Bh.player.position());
            mx.addon.world.WorldUtils02 var4 = new mx.addon.world.WorldUtils02(var2, true);
            mx.addon.world.WorldUtils02 var5 = new mx.addon.world.WorldUtils02(var3, true);
            if (mx.addon.world.WorldUtils06.py(var4) == Blocks.BEDROCK || mx.addon.world.WorldUtils06.py(var4.above()) == Blocks.BEDROCK) {
                event.N(0.0);
            }
            if (mx.addon.world.WorldUtils06.py(var5) == Blocks.BEDROCK || mx.addon.world.WorldUtils06.py(var5.above()) == Blocks.BEDROCK) {
                event.P(0.0);
            }
        }
    }

    private static native Object cd(char var0);
}
