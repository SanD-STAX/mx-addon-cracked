/*
 * [去混淆] 原类: a.a.a.b.a.a.h.O
 * [去混淆] 新类: mx.addon.module.AutoPush
 * [去混淆] 真实模块名: AutoPush
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoPush）
 */
package mx.addon.module;

import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.level.block.state.BlockState;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoPush extends mx.addon.module.Module {

    private final mx.addon.setting.ColorSetting pistonColor;

    private final mx.addon.setting.EnumSetting rotateMode;

    private final mx.addon.setting.BooleanSetting containerPause;

    private final mx.addon.setting.BooleanSetting debug;

    private final mx.addon.setting.EnumSetting moveFix;

    public static AutoPush Cz;

    private BlockPos CN;

    private long CP;

    private final Map CT;

    private Player jc;

    private boolean CM;

    private final mx.addon.math.CooldownTimer CK;

    private final mx.addon.setting.DoubleSetting delay;

    private static long CQ;

    private final mx.addon.setting.DoubleSetting tryCount;

    private final mx.addon.math.CooldownTimer CL;

    private final mx.addon.setting.BooleanSetting render;

    private final mx.addon.setting.BooleanSetting rotate;

    private final mx.addon.setting.BooleanSetting forcePush;

    private final mx.addon.setting.DoubleSetting updateDelay;

    private final mx.addon.setting.BooleanSetting eatPause;

    private boolean CU;

    private final mx.addon.setting.BooleanSetting breakCrystal;

    private final mx.addon.setting.EnumSetting switchMode;

    private final mx.addon.setting.BooleanSetting pauseOnUse;

    private final mx.addon.setting.ColorSetting redstoneOutline;

    private final mx.addon.setting.DoubleSetting targetRange = this.bz(new mx.addon.setting.DoubleSetting((String) "TargetRange", 5.0, 2.0, 6.0, 0.1)).Z((String) "目标范围");

    private final mx.addon.setting.ColorSetting redstoneColor;

    private final Map CS;

    private final Map CR;

    private BlockPos CO;

    private final mx.addon.setting.DoubleSetting placeRange = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceRange", 5.0, 2.0, 6.0, 0.1)).Z((String) "放置范围");

    private static Direction[] CV;

    private final mx.addon.setting.BooleanSetting pauseOnMove;

    private final mx.addon.setting.ColorSetting pistonOutline;

    public static boolean $skidonion$2110495965;

    private native boolean vA(Player player, List spots);

    private native boolean V();

    @Override
    public void v() {
        this.jc = null;
        this.CM = false;
        this.CN = null;
        this.CO = null;
        this.CR.clear();
        this.CS.clear();
        this.CT.clear();
        this.CL.a();
    }

    private native List vh(List baseSpots);

    private native boolean vJ(BlockPos pos);

    private native boolean uZ();

    private native boolean vz(Player p);

    private native BlockPos vG(BlockPos cell, Direction pushDir, BlockPos basePos);

    private native boolean tM(Item item);

    private native boolean vn(BlockState state);

    private native boolean vg(BlockPos pos, Player target);

    private native Direction vt(BlockPos pos);

    private native int ve(BlockPos pos);

    private native boolean vr(BlockPos targetPos, Player target);

    private native int vp(BlockPos pos, Direction axis);

    private native void vM(BlockPos pos);

    private native boolean vq(BlockPos pos, Direction pushDir);

    public AutoPush() {
        super((String) "AutoPush", (String) "Violently kicks enemies out of holes using pistons.", mx.addon.module.Category.Combat);
        this.delay = this.bz(new mx.addon.setting.DoubleSetting((String) "Delay", 50.0, 0.0, 500.0, 1.0).X((String) "ms")).Z((String) "延迟");
        this.rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", true)).D((String) "旋转");
        this.rotateMode = this.bB(new mx.addon.setting.EnumSetting((String) "RotateMode", AutoPushRotateMode.kl)).ap((String) "旋转方式");
        this.switchMode = this.bB(new mx.addon.setting.EnumSetting((String) "SwitchMode", SwitchMode.gd)).ap((String) "切换模式");
        this.breakCrystal = this.bA(new mx.addon.setting.BooleanSetting((String) "BreakCrystal", true)).D((String) "破坏水晶");
        this.pauseOnMove = this.bA(new mx.addon.setting.BooleanSetting((String) "PauseOnMove", false)).D((String) "移动时暂停");
        this.pauseOnUse = this.bA(new mx.addon.setting.BooleanSetting((String) "PauseOnUse", true)).D((String) "使用时暂停");
        this.eatPause = this.bA(new mx.addon.setting.BooleanSetting((String) "EatPause", true)).D((String) "进食暂停");
        this.containerPause = this.bA(new mx.addon.setting.BooleanSetting((String) "ContainerPause", true)).D((String) "容器暂停");
        this.moveFix = this.bB(new mx.addon.setting.EnumSetting((String) "MoveFix", MoveFix.ls)).ap((String) "移动修正");
        this.tryCount = this.bz(new mx.addon.setting.DoubleSetting((String) "TryCount", 3.0, 1.0, 20.0, 1.0)).Z((String) "尝试次数");
        this.updateDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "UpdateDelay", 2000.0, 500.0, 10000.0, 100.0).X((String) "ms")).Z((String) "更新延迟");
        this.forcePush = this.bA(new mx.addon.setting.BooleanSetting((String) "ForcePush", true)).D((String) "强制推人");
        this.render = this.bA(new mx.addon.setting.BooleanSetting((String) "Render", true)).D((String) "渲染");
        this.debug = this.bA(new mx.addon.setting.BooleanSetting((String) "Debug", false)).D((String) "调试");
        this.pistonColor = this.by(new mx.addon.setting.ColorSetting((String) "PistonColor", new Color(0, 150, 255, 80), this.render::u)).h((String) "活塞颜色");
        this.pistonOutline = this.by(new mx.addon.setting.ColorSetting((String) "PistonOutline", new Color(0, 150, 255, 180), this.render::u)).h((String) "活塞边框");
        this.redstoneColor = this.by(new mx.addon.setting.ColorSetting((String) "RedstoneColor", new Color(255, 50, 50, 80), this.render::u)).h((String) "红石颜色");
        this.redstoneOutline = this.by(new mx.addon.setting.ColorSetting((String) "RedstoneOutline", new Color(255, 50, 50, 180), this.render::u)).h((String) "红石边框");
        this.CK = new mx.addon.math.CooldownTimer();
        this.CL = new mx.addon.math.CooldownTimer();
        this.jc = null;
        this.CM = false;
        this.CN = null;
        this.CO = null;
        this.CP = 0L;
        this.CR = new HashMap();
        this.CS = new HashMap();
        this.CT = new HashMap();
        this.CU = false;
        this.aU((String) "活塞推人");
        Cz = this;
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.render.u()) {
            if (this.CN != null) {
                mx.addon.render.WorldRenderHelper.Ds(matrixStack, new AABB(this.CN), this.pistonColor.a(), this.pistonOutline.a(), true, true, 1.5F);
            }
            if (this.CO != null) {
                mx.addon.render.WorldRenderHelper.Ds(matrixStack, new AABB(this.CO), this.redstoneColor.a(), this.redstoneOutline.a(), true, true, 1.5F);
            }
        }
    }

    private native boolean vI(BlockPos cell, Direction pushDir, BlockPos basePos);

    private native boolean vi(List baseSpots, Direction dir, BlockPos basePos);

    private native void vF(Direction pushDir, BlockPos cell, BlockPos basePos);

    @Override
    public void am() {
        if (!bG()) {
            if (this.CK.e(this.delay.O())) {
                if (!this.pauseOnMove.u() || !this.V()) {
                    if (!this.pauseOnUse.u() || !Bh.player.isUsingItem()) {
                        if (this.containerPause.u() && Bh.screen instanceof AbstractContainerScreen) {
                            this.CM = false;
                        } else {
                            if (this.uZ()) {
                                this.CM = false;
                            } else {
                                boolean var1 = this.switchMode.al() == SwitchMode.gf;
                                boolean var2 = var1 ? this.tM(Items.PISTON) || this.tM(Items.STICKY_PISTON) : this.vb(Items.PISTON) || this.vb(Items.STICKY_PISTON);
                                if (!var2) {
                                    this.CM = false;
                                    this.CN = null;
                                } else if (var1 ? this.tM(Items.REDSTONE_BLOCK) : this.vb(Items.REDSTONE_BLOCK)) {
                                    this.CK.a();
                                    this.jc = null;
                                    this.CM = false;
                                    List var3 = this.vc();
                                    if (this.debug.u()) {
                                        this.va("targets=" + var3.size());
                                    }
                                    if (var3.isEmpty()) {
                                        this.CN = null;
                                        this.CO = null;
                                        this.CR.clear();
                                    } else {
                                        long var4 = System.currentTimeMillis();
                                        this.CR.entrySet().removeIf(e -> var4 - ((AutoPushTarget) ((java.util.Map.Entry) e).getValue()).c > 2500L);
                                        for (Player var7 : (java.lang.Iterable<Player>) (var3)) {
                                            UUID var8 = var7.getUUID();
                                            AutoPushTarget var9 = (AutoPushTarget) this.CR.get(var8);
                                            if (!this.vd(var7.blockPosition()) || var9 != null && new AABB(var9.b).intersects(var7.getBoundingBox())) {
                                                List var10 = this.vf(var7);
                                                this.va(var7.getName().getString() + " baseSpots=" + var10.size());
                                                if (var10.isEmpty()) {
                                                    this.CR.remove(var8);
                                                } else {
                                                    List var11 = this.vu(var7, this.vh(var10));
                                                    this.va("spots=" + var11.size() + (var11.isEmpty() ? (String) "" : " top=" + ((AutoPushPlacement) var11.get(0)).f));
                                                    if (!var11.isEmpty() && !this.vw(var7) && !this.vz(var7)) {
                                                        this.CP = System.currentTimeMillis() + 400L;
                                                        if (this.vA(var7, var11)) {
                                                            this.jc = var7;
                                                            this.CM = true;
                                                            return;
                                                        }
                                                    }
                                                }
                                            } else {
                                                this.CR.remove(var8);
                                            }
                                        }
                                        if (!this.CM) {
                                            this.CN = null;
                                            this.CO = null;
                                        }
                                    }
                                } else {
                                    this.CM = false;
                                    this.CO = null;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private native void ci(int slot);

    private native float vK(Direction dir);

    private native boolean vk(BlockState state);

    private native int vv(BlockPos pos, Direction excludeDir);

    private native boolean vw(Player p);

    private native boolean vH(BlockPos cell, BlockPos basePos, Direction pushDir);

    private native boolean vd(BlockPos pos);

    public static native void uY(Direction i);

    @Override
    public void z() {
        this.v();
    }

    private native void vx(Player p);

    private native Direction vm(BlockPos pos, double range, boolean allowReplaceable);

    private native void ne(int slot);

    private native boolean vj(BlockPos pos);

    private native BlockPos vE(BlockPos pos);

    private native boolean vl(BlockPos pos, Direction side, double range);

    private native List vf(Player p);

    private native List vc();

    private native Direction vo(BlockPos pos, double range);

    static {
        NativeLoader.___(236, AutoPush.class);
        NativeRegistration.___236_450(AutoPush.class);
    }

    private native boolean vb(Item item);

    public native boolean uX();

    private native void vy(Player p);

    private native void va(String msg);

    private native boolean vD(BlockPos pos);

    private native void vC(Player player, Direction facing, BlockPos pos);

    private native boolean vs(BlockPos pistonPos, Direction pushDir);

    private native boolean vB(BlockPos pos, Player target);

    private native void vO();

    private native void vN();

    private native float vL(BlockPos pos);

    private native List vu(Player player, List spots);

    private static native Object vT(char var0);
}
