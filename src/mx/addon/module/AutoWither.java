/*
 * [去混淆] 原类: a.a.a.b.a.a.b.r
 * [去混淆] 新类: mx.addon.module.AutoWither
 * [去混淆] 真实模块名: AutoWither
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoWither）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.item.Item;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoWither extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting autoDisable;

    private final mx.addon.setting.ColorSetting fillColor;

    private final mx.addon.math.CooldownTimer eY;

    private BlockPos xO;

    private final mx.addon.setting.BooleanSetting inventorySwap;

    private final mx.addon.setting.DoubleSetting range;

    private final mx.addon.setting.DoubleSetting minDistance;

    private final mx.addon.setting.DoubleSetting nameRange;

    private final mx.addon.setting.BooleanSetting placeWither = this.bA(new mx.addon.setting.BooleanSetting((String) "PlaceWither", true).D((String) "自动放置"));

    private final mx.addon.setting.BooleanSetting render;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting autoName = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoName", true).D((String) "自动签名"));

    private final mx.addon.setting.ColorSetting outlineColor;

    private Direction An;

    private final mx.addon.setting.DoubleSetting maxPerChunk;

    private final mx.addon.setting.DoubleSetting reDelay;

    private final mx.addon.math.CooldownTimer Aq;

    private final Map Ar;

    private final mx.addon.setting.BooleanSetting chunkLimit;

    private final mx.addon.math.CooldownTimer Ap;

    private AutoWitherStage Am;

    private int Ao;

    private final mx.addon.setting.DoubleSetting placeDelay;

    public static AutoWither Ad;

    public static boolean $skidonion$1719084164;

    private native boolean tU(BlockPos pos);

    private native BlockPos tP();

    private native boolean tM(Item item);

    @EventSubscribe
    public void or(mx.addon.event.WorldRenderEvent event) {
        if (this.render.u() && this.xO != null) {
            PoseStack var2 = event.b;
            Direction var3 = this.An;
            Direction var4 = var3.getOpposite();
            BlockPos[] var5 = new BlockPos[] { this.xO, this.xO.above(), this.xO.above().relative(var3), this.xO.above().relative(var4), this.xO.above(2), this.xO.above(2).relative(var3), this.xO.above(2).relative(var4) };
            for (BlockPos var9 : var5) {
                mx.addon.render.WorldRenderHelper.Dr(var2, new AABB(var9), this.fillColor.a(), this.outlineColor.a(), true, true);
            }
        }
    }

    private native void tK();

    private native boolean tN(Item item);

    static {
        NativeLoader.___(202, AutoWither.class);
        NativeRegistration.___202_90(AutoWither.class);
    }

    public AutoWither() {
        super((String) "AutoWither", mx.addon.module.Category.Misc);
        this.range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 6.0, 2.0, 10.0, 0.1).Z((String) "放置范围"));
        this.minDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "MinDistance", 2.0, 0.0, 8.0, 0.5).Z((String) "最小距离"));
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 1.0, 0.0, 20.0, 1.0).X((String) "t").Z((String) "放置间隔"));
        this.reDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "ReDelay", 5.0, 0.0, 60.0, 0.5).X((String) "s").Z((String) "重新制作间隔"));
        this.nameRange = this.bz(new mx.addon.setting.DoubleSetting((String) "NameRange", 5.0, 1.0, 16.0, 0.1).Z((String) "签名范围"));
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true).D((String) "旋转"));
        this.inventorySwap = this.bA(new mx.addon.setting.BooleanSetting((String) "InventorySwap", true).D((String) "背包交换"));
        this.chunkLimit = this.bA(new mx.addon.setting.BooleanSetting((String) "ChunkLimit", false).B()).D((String) "区块检测");
        this.maxPerChunk = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxPerChunk", 3.0, 1.0, 20.0, 1.0, this.chunkLimit::y)).Z((String) "每区块最大凋零数");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true).D((String) "完成后关闭"));
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true).D((String) "渲染"));
        this.fillColor = this.by(new mx.addon.setting.ColorSetting((String) "FillColor", new Color(255, 0, 255, 60), this.render::u)).h((String) "填充色");
        this.outlineColor = this.by(new mx.addon.setting.ColorSetting((String) "OutlineColor", new Color(255, 0, 255, 200), this.render::u)).h((String) "边框色");
        this.Am = AutoWitherStage.aC;
        this.xO = null;
        this.An = Direction.NORTH;
        this.Ao = -1;
        this.eY = new mx.addon.math.CooldownTimer();
        this.Ap = new mx.addon.math.CooldownTimer();
        this.Aq = new mx.addon.math.CooldownTimer();
        this.Ar = new HashMap();
        this.aU((String) "自动凋零");
        Ad = this;
    }

    private native boolean tR(BlockPos pos);

    private native void tO(int oldSlot);

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (Bh.player != null && Bh.level != null) {
            if (this.autoName.u() && this.tV()) {
                if (this.autoDisable.u() && !this.placeWither.u()) {
                    this.bl();
                }
            } else {
                this.tK();
            }
        }
    }

    private native void tT();

    private native boolean tS(BlockPos pos);

    private native boolean tV();

    @Override
    public void v() {
        this.Am = AutoWitherStage.aC;
        this.xO = null;
        this.An = Direction.NORTH;
    }

    private native boolean tQ(BlockPos base, Direction h);

    private native boolean tL(BlockPos support, Direction side, Item item, BlockPos target);

    private static native Object tZ(char var0);
}
