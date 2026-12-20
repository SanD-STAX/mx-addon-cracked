/*
 * [去混淆] 原类: a.a.a.b.a.a.i.m
 * [去混淆] 新类: mx.addon.module.Baritone
 * [去混淆] 真实模块名: Baritone
 * [去混淆] 角色: Client 分类模块类（真实模块名: Baritone）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import baritone.api.BaritoneAPI;
import baritone.api.IBaritone;
import baritone.api.pathing.calc.IPathingControlManager;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.pathing.goals.GoalXZ;
import baritone.api.process.IBaritoneProcess;
import baritone.api.process.ICustomGoalProcess;
import mx.addon.MxAddon;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Baritone extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting diagonalAscend;

    private final mx.addon.setting.BooleanSetting mineDownward;

    private final mx.addon.setting.BooleanSetting censorCoords;

    private final mx.addon.setting.BooleanSetting freeLook;

    private final mx.addon.setting.BooleanSetting parkour;

    private final mx.addon.setting.BooleanSetting breakSetting;

    private final mx.addon.setting.BooleanSetting sprint;

    private final mx.addon.setting.BooleanSetting jumpAt256;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 4.0, 1.0, 5.0));

    private final mx.addon.setting.BooleanSetting diagonalDescend;

    private final mx.addon.setting.BooleanSetting waterBucketFall;

    private final mx.addon.setting.BooleanSetting place = this.bA(new mx.addon.setting.BooleanSetting((String) "Place", true));

    private final mx.addon.setting.BooleanSetting legitMine;

    private final mx.addon.setting.BooleanSetting antiCheat;

    private final mx.addon.setting.BooleanSetting parkourAscend;

    private final mx.addon.setting.BooleanSetting vines;

    private final mx.addon.setting.BooleanSetting chatControl;

    private final mx.addon.setting.BooleanSetting debug;

    private final mx.addon.setting.BooleanSetting parkourPlace;

    private final mx.addon.setting.BooleanSetting censorCommands;

    private final mx.addon.setting.BooleanSetting logOnArrival;

    private final mx.addon.setting.BooleanSetting strictLiquid;

    private final mx.addon.setting.BooleanSetting useInventory;

    public static Baritone nc;

    public static boolean $skidonion$1066547767;

    public static void mC(BlockPos pos) {
        IBaritone var1 = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (var1 != null) {
            ICustomGoalProcess var2 = var1.getCustomGoalProcess();
            if (var2 == null) {
                return;
            }
            var2.setGoalAndPath(new GoalBlock(pos.getX(), pos.getY(), pos.getZ()));
        }
    }

    @Override
    public void bk() {
        this.bu = this.bb();
    }

    @Override
    public boolean bb() {
        return mx.addon.compat.BaritoneBridge.yH();
    }

    public static void mD(Block block) {
        IBaritone var1 = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (var1 != null) {
            var1.getMineProcess().mine(new Block[] { block });
        }
    }

    public static boolean mF() {
        IBaritone var0 = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (var0 != null) {
            ICustomGoalProcess var1 = var0.getCustomGoalProcess();
            if (var1 != null && var1.isActive()) {
                return true;
            }
            IPathingControlManager var2 = var0.getPathingControlManager();
            if (var2 != null && var2.mostRecentInControl().isPresent()) {
                return ((IBaritoneProcess) var2.mostRecentInControl().get()).isActive();
            }
        }
        return false;
    }

    static {
        NativeLoader.___(110, Baritone.class);
        NativeRegistration.___110_50(Baritone.class);
    }

    @Override
    public void bl() {
        this.bu = this.bb();
    }

    public static void mE() {
        IBaritone var0 = BaritoneAPI.getProvider().getPrimaryBaritone();
        if (var0 != null && var0.getPathingBehavior() != null) {
            var0.getPathingBehavior().cancelEverything();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (!this.bc()) {
            BaritoneAPI.getSettings().blockReachDistance.value = this.range.P();
            BaritoneAPI.getSettings().allowPlace.value = this.place.u();
            BaritoneAPI.getSettings().allowBreak.value = this.breakSetting.u();
            BaritoneAPI.getSettings().allowSprint.value = this.sprint.u();
            BaritoneAPI.getSettings().allowInventory.value = this.useInventory.u();
            BaritoneAPI.getSettings().allowVines.value = this.vines.u();
            BaritoneAPI.getSettings().allowJumpAt256.value = this.jumpAt256.u();
            BaritoneAPI.getSettings().allowWaterBucketFall.value = this.waterBucketFall.u();
            BaritoneAPI.getSettings().allowParkour.value = this.parkour.u();
            BaritoneAPI.getSettings().allowParkourAscend.value = this.parkourAscend.u();
            BaritoneAPI.getSettings().allowParkourPlace.value = this.parkourPlace.u();
            BaritoneAPI.getSettings().allowDiagonalAscend.value = this.diagonalAscend.u();
            BaritoneAPI.getSettings().allowDiagonalDescend.value = this.diagonalDescend.u();
            BaritoneAPI.getSettings().allowDownward.value = this.mineDownward.u();
            BaritoneAPI.getSettings().legitMine.value = this.legitMine.u();
            BaritoneAPI.getSettings().disconnectOnArrival.value = this.logOnArrival.u();
            BaritoneAPI.getSettings().freeLook.value = this.freeLook.u();
            BaritoneAPI.getSettings().antiCheatCompatibility.value = this.antiCheat.u();
            BaritoneAPI.getSettings().strictLiquidCheck.value = this.strictLiquid.u();
            BaritoneAPI.getSettings().censorCoordinates.value = this.censorCoords.u();
            BaritoneAPI.getSettings().censorRanCommands.value = this.censorCommands.u();
            BaritoneAPI.getSettings().chatControl.value = this.chatControl.u();
            BaritoneAPI.getSettings().chatDebug.value = this.debug.u();
        }
    }

    public static void mA() {
        Direction var0 = Bh.player.getDirection();
        int var1 = Bh.player.getBlockX() + var0.getNormal().getX() * 30000000;
        int var2 = Bh.player.getBlockZ() + var0.getNormal().getZ() * 30000000;
        mE();
        IBaritone var3 = BaritoneAPI.getProvider().getPrimaryBaritone();
        ICustomGoalProcess var4;
        if (var3 != null && (var4 = var3.getCustomGoalProcess()) != null) {
            var4.setGoalAndPath(new GoalXZ(var1, var2));
        }
    }

    public static boolean mB() {
        IBaritone var0 = BaritoneAPI.getProvider().getPrimaryBaritone();
        return var0 != null && var0.getPathingBehavior() != null && var0.getPathingBehavior().isPathing();
    }

    public Baritone() {
        super((String) "Baritone", mx.addon.module.Category.Client);
        this.breakSetting = this.bA(new mx.addon.setting.BooleanSetting((String) "Break", true));
        this.sprint = this.bA(new mx.addon.setting.BooleanSetting((String) "Sprint", true));
        this.useInventory = this.bA(new mx.addon.setting.BooleanSetting((String) "UseInventory", false));
        this.vines = this.bA(new mx.addon.setting.BooleanSetting((String) "Vines", true));
        this.jumpAt256 = this.bA(new mx.addon.setting.BooleanSetting((String) "JumpAt256", false));
        this.waterBucketFall = this.bA(new mx.addon.setting.BooleanSetting((String) "WaterBucketFall", false));
        this.parkour = this.bA(new mx.addon.setting.BooleanSetting((String) "Parkour", true));
        this.parkourPlace = this.bA(new mx.addon.setting.BooleanSetting((String) "ParkourPlace", false));
        this.parkourAscend = this.bA(new mx.addon.setting.BooleanSetting((String) "ParkourAscend", true));
        this.diagonalAscend = this.bA(new mx.addon.setting.BooleanSetting((String) "DiagonalAscend", false));
        this.diagonalDescend = this.bA(new mx.addon.setting.BooleanSetting((String) "DiagonalDescend", false));
        this.mineDownward = this.bA(new mx.addon.setting.BooleanSetting((String) "MineDownward", true));
        this.legitMine = this.bA(new mx.addon.setting.BooleanSetting((String) "LegitMine", false));
        this.logOnArrival = this.bA(new mx.addon.setting.BooleanSetting((String) "LogOnArrival", false));
        this.freeLook = this.bA(new mx.addon.setting.BooleanSetting((String) "FreeLook", true));
        this.antiCheat = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiCheat", true));
        this.strictLiquid = this.bA(new mx.addon.setting.BooleanSetting((String) "Strict-Liquid", false));
        this.censorCoords = this.bA(new mx.addon.setting.BooleanSetting((String) "CensorCoords", false));
        this.censorCommands = this.bA(new mx.addon.setting.BooleanSetting((String) "CensorCommands", false));
        this.chatControl = this.bA(new mx.addon.setting.BooleanSetting((String) "ChatControl", false));
        this.debug = this.bA(new mx.addon.setting.BooleanSetting((String) "Debug", false));
        MxAddon.e.d(this);
        nc = this;
        this.aU((String) "寻路设置");
    }

    private static native Object mG(char var0);
}
