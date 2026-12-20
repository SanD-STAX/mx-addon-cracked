/*
 * [去混淆] 原类: a.a.a.b.a.a.h.i
 * [去混淆] 新类: mx.addon.module.AutoRegearLala
 * [去混淆] 真实模块名: AutoRegearLala
 * [去混淆] 角色: Combat 分类模块类（真实模块名: AutoRegearLala）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.ShulkerBoxBlock;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.phys.BlockHitResult;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoRegearLala extends mx.addon.module.Module {

    private final mx.addon.math.CooldownTimer fa;

    private final mx.addon.setting.BooleanSetting returnExtras;

    private final mx.addon.setting.BooleanSetting mine;

    private boolean fe;

    private AutoRegearLalaStage eR;

    private final mx.addon.setting.StringSetting kitName;

    private final mx.addon.setting.BooleanSetting take;

    public BlockPos eS;

    private final mx.addon.setting.BooleanSetting autoDisable;

    private BlockPos fd;

    private final mx.addon.setting.BooleanSetting enderChest;

    private final mx.addon.setting.DoubleSetting regearDelay;

    private final mx.addon.setting.EnumSetting swing;

    private final mx.addon.setting.BooleanSetting smartSearch;

    private final mx.addon.setting.BooleanSetting twoStep;

    public static AutoRegearLala ez;

    private final mx.addon.setting.DoubleSetting placeDelay;

    private int fh;

    private int eX;

    public boolean eQ;

    private final mx.addon.math.CooldownTimer eY;

    private final mx.addon.setting.BooleanSetting silentDisplay;

    private final mx.addon.setting.DoubleSetting disableTime;

    private double ff;

    private final mx.addon.math.CooldownTimer fc;

    private final mx.addon.math.CooldownTimer fi;

    private final mx.addon.setting.DoubleSetting enderChestDelay;

    private boolean eV;

    private boolean fg;

    private final mx.addon.math.CooldownTimer eZ;

    private final mx.addon.setting.EnumSetting switchMode;

    private final mx.addon.setting.DoubleSetting openDelay;

    private final mx.addon.setting.DoubleSetting perAction;

    private boolean eW;

    private final mx.addon.math.CooldownTimer fb;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 4.0, 1.0, 6.0, 0.1)).Z((String) "范围");

    private boolean eU;

    private BlockPos eT;

    public static boolean $skidonion$580121685;

    private int[] gf(ShulkerBoxMenu h) {
        for (int var2 = 0; var2 < 27; var2++) {
            ItemStack var3 = h.getSlot(var2).getItem();
            if (!var3.isEmpty()) {
                Item var4 = var3.getItem();
                if (var4 == Items.TOTEM_OF_UNDYING || var4 instanceof ArmorItem || var4 == Items.GOLDEN_APPLE || var4 == Items.ENCHANTED_GOLDEN_APPLE || var4 == Items.END_CRYSTAL || var4 == Items.OBSIDIAN || var4 == Items.EXPERIENCE_BOTTLE || var4 == Items.ENDER_PEARL) {
                    return new int[] { var2, -1 };
                }
            }
        }
        for (int var5 = 0; var5 < 27; var5++) {
            if (!h.getSlot(var5).getItem().isEmpty()) {
                return new int[] { var5, -1 };
            }
        }
        return null;
    }

    private void gc() {
        if (Bh.player.containerMenu instanceof ShulkerBoxMenu) {
            this.eV = this.take.u();
            this.eW = false;
            this.eT = this.eS;
            this.eR = AutoRegearLalaStage.jX;
        } else if (!this.eU && this.eZ.e(this.openDelay.O()) && this.eS != null) {
            this.eU = true;
            if (this.silentDisplay.u()) {
                this.eQ = true;
            }
            this.gw(this.eS);
            if (this.swing.al() == AutoRegearLalaSwing.kP) {
                Bh.player.swing(InteractionHand.MAIN_HAND);
            }
            this.eZ.a();
            this.fb.a();
        }
    }

    private Integer ge(ShulkerBoxMenu h) {
        int[] var2 = this.gi(h);
        return var2 == null ? null : var2[0];
    }

    private void fZ() {
        BlockPos var1 = this.gp();
        if (var1 != null) {
            this.eS = var1;
            this.eR = AutoRegearLalaStage.jW;
        } else if (this.gr() != -1) {
            this.eR = AutoRegearLalaStage.jV;
        } else {
            if (this.enderChest.u() && !this.fg && this.fh < 1) {
                BlockPos var2 = this.gq();
                if (var2 != null || this.gs() != -1) {
                    this.fh++;
                    this.eS = var2;
                    this.eR = var2 == null ? AutoRegearLalaStage.jY : AutoRegearLalaStage.jZ;
                    return;
                }
            }
            if (this.gq() == null && this.gs() == -1) {
                this.bm((String) "未找到末影箱和潜影盒");
                this.bl();
            } else {
                this.eR = AutoRegearLalaStage.jU;
            }
        }
    }

    private void gC(int handlerSlot, int old) {
        switch((AutoRegearLalaSwitchMode) this.switchMode.al()) {
            case je:
            default:
                break;
            case jf:
                if (handlerSlot >= 36 && handlerSlot <= 44) {
                    Bh.player.getInventory().selected = old;
                    Bh.player.connection.send(new ServerboundSetCarriedItemPacket(old));
                } else {
                    mx.addon.nativebridge.NativeBridge03.zS(handlerSlot, Bh.player.getInventory().selected);
                    mx.addon.nativebridge.NativeBridge02.zw();
                }
                break;
            case jd:
            case jc:
                mx.addon.nativebridge.NativeBridge03.zS(handlerSlot, Bh.player.getInventory().selected);
                mx.addon.nativebridge.NativeBridge02.zw();
        }
    }

    private void gb(BlockPos pos) {
        BlockPos var2 = pos.below();
        if (!Bh.level.getBlockState(var2).isAir() && !Bh.level.getBlockState(var2).canBeReplaced()) {
            BlockHitResult var5 = new BlockHitResult(var2.getCenter().add(0.0, 0.5, 0.0), Direction.UP, var2, false);
            mx.addon.module.Module.bI(id -> new ServerboundUseItemOnPacket(InteractionHand.MAIN_HAND, var5, id));
            if (this.swing.al() == AutoRegearLalaSwing.kP) {
                Bh.player.swing(InteractionHand.MAIN_HAND);
            }
        } else {
            Direction var3 = mx.addon.world.WorldUtils06.Jm(pos, this.range.O());
            if (var3 == null) {
                var3 = mx.addon.world.WorldUtils06.Jk(pos);
            }
            if (var3 != null) {
                BlockHitResult var4 = new BlockHitResult(pos.getCenter().relative(var3, 0.5), var3.getOpposite(), pos.relative(var3), false);
                mx.addon.module.Module.bI(id -> new ServerboundUseItemOnPacket(InteractionHand.MAIN_HAND, var4, id));
                if (this.swing.al() == AutoRegearLalaSwing.kP) {
                    Bh.player.swing(InteractionHand.MAIN_HAND);
                }
            }
        }
    }

    private BlockPos gp() {
        double var1 = this.range.O();
        BlockPos var3 = Bh.player.blockPosition();
        for (BlockPos var5 : BlockPos.withinManhattan(var3, (int) var1, (int) var1, (int) var1)) {
            if (Bh.level.getBlockState(var5).getBlock() instanceof ShulkerBoxBlock && Bh.player.getEyePosition().distanceToSqr(var5.getCenter()) <= var1 * var1) {
                return var5.immutable();
            }
        }
        return null;
    }

    public AutoRegearLala() {
        super((String) "AutoRegearLala", (String) "AutoRegear ported from LaLaHack.", mx.addon.module.Category.Combat);
        this.regearDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "RegearDelay", 50.0, 0.0, 1000.0, 1.0).X((String) "ms")).Z((String) "补给延迟");
        this.perAction = this.bz(new mx.addon.setting.DoubleSetting((String) "PerAction", 5.0, 1.0, 10.0, 1.0)).Z((String) "每tick操作数");
        this.openDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "OpenDelay", 100.0, 0.0, 500.0, 1.0).X((String) "ms")).Z((String) "开箱延迟");
        this.placeDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "PlaceDelay", 100.0, 0.0, 500.0, 1.0).X((String) "ms")).Z((String) "放置延迟");
        this.enderChestDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "EnderChestDelay", 100.0, 0.0, 500.0, 1.0).X((String) "ms")).Z((String) "末影箱延迟");
        this.take = this.bA(new mx.addon.setting.BooleanSetting((String) "Take", true)).D((String) "取出物品");
        this.returnExtras = this.bA(new mx.addon.setting.BooleanSetting((String) "ReturnExtras", true)).D((String) "归还多余");
        this.mine = this.bA(new mx.addon.setting.BooleanSetting((String) "Mine", true)).D((String) "挖掘盒子");
        this.autoDisable = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoDisable", true)).D((String) "自动关闭");
        this.disableTime = this.bz(new mx.addon.setting.DoubleSetting((String) "DisableTime", 500.0, 0.0, 2000.0, 1.0, () -> this.autoDisable.u()).X((String) "ms")).Z((String) "关闭等待");
        this.enderChest = this.bA(new mx.addon.setting.BooleanSetting((String) "EnderChest", true)).D((String) "末影箱");
        this.twoStep = this.bA(new mx.addon.setting.BooleanSetting((String) "TwoStep", false, () -> this.enderChest.u())).D((String) "两步");
        this.smartSearch = this.bA(new mx.addon.setting.BooleanSetting((String) "SmartSearch", true)).D((String) "智能搜索");
        this.swing = this.bB(new mx.addon.setting.EnumSetting((String) "Swing", AutoRegearLalaSwing.kR)).ap((String) "挥手");
        this.switchMode = this.bB(new mx.addon.setting.EnumSetting((String) "SwitchMode", AutoRegearLalaSwitchMode.jf)).ap((String) "切换模式");
        this.silentDisplay = this.bA(new mx.addon.setting.BooleanSetting((String) "SilentDisplay", true)).D((String) "静默显示");
        this.kitName = this.bx(new mx.addon.setting.StringSetting((String) "KitName", (String) "default")).ah((String) "工具包名");
        this.eQ = false;
        this.eR = AutoRegearLalaStage.jU;
        this.eX = 0;
        this.eY = new mx.addon.math.CooldownTimer();
        this.eZ = new mx.addon.math.CooldownTimer();
        this.fa = new mx.addon.math.CooldownTimer();
        this.fb = new mx.addon.math.CooldownTimer();
        this.fc = new mx.addon.math.CooldownTimer();
        this.fe = false;
        this.ff = 50.0;
        this.fg = false;
        this.fh = 0;
        this.fi = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动补给");
        ez = this;
    }

    private BlockPos gt() {
        double var1 = this.range.O();
        BlockPos var3 = Bh.player.blockPosition();
        if (this.gu(var3, var1)) {
            return var3;
        } else {
            ArrayList var4 = new ArrayList();
            for (BlockPos var6 : BlockPos.withinManhattan(var3, (int) var1, (int) var1, (int) var1)) {
                if (!var6.equals(var3) && !var6.equals(var3.above()) && !var6.equals(var3.above(2)) && this.gu(var6, var1)) {
                    var4.add(var6.immutable());
                }
            }
            if (var4.isEmpty()) {
                return null;
            } else {
                var4.sort(Comparator.comparingDouble((BlockPos p) -> this.gv(var3, p)));
                return (BlockPos) var4.get(0);
            }
        }
    }

    private void go() {
        if (Bh.screen != null) {
            this.eQ = false;
            Bh.setScreen(null);
        } else {
            this.eQ = false;
        }
        if (Bh.player.containerMenu != null && Bh.player.containerMenu != Bh.player.inventoryMenu) {
            Bh.player.connection.send(new ServerboundContainerClosePacket(Bh.player.containerMenu.containerId));
            Bh.player.containerMenu = Bh.player.inventoryMenu;
        }
        if (this.mine.u() && this.eT != null) {
            this.gx(this.eT);
        }
        this.eT = null;
        this.eS = null;
        this.eU = false;
        this.eR = this.autoDisable.u() ? AutoRegearLalaStage.kb : AutoRegearLalaStage.jU;
        if (this.eR == AutoRegearLalaStage.kb) {
            if (this.disableTime.O() <= 0.0) {
                this.bl();
            } else {
                this.fi.a();
                this.eR = AutoRegearLalaStage.kc;
            }
        }
    }

    private void gm() {
        if (this.returnExtras.u()) {
            AbstractContainerMenu var1 = Bh.player.containerMenu;
            if (var1 instanceof ShulkerBoxMenu) {
                Map var2 = this.gk();
                for (int var3 = 27; var3 < 36; var3++) {
                    ItemStack var4 = var1.getSlot(var3).getItem();
                    if (!var4.isEmpty() && (var2 == null || !var2.containsValue(var4.getItem())) && var4.getItem() != Items.TOTEM_OF_UNDYING) {
                        Bh.gameMode.handleInventoryMouseClick(var1.containerId, var3, 0, ClickType.QUICK_MOVE, Bh.player);
                        return;
                    }
                }
            }
        }
    }

    private void gy() {
        if (this.fe && this.fd != null) {
            if (Bh.level == null || Bh.level.isEmptyBlock(this.fd)) {
                this.fe = false;
                this.fd = null;
            } else if (this.fc.e(this.ff * 0.61)) {
                BlockPos var1 = this.fd;
                Direction var2 = this.gz(var1);
                Bh.gameMode.startDestroyBlock(var1, var2);
                Bh.gameMode.continueDestroyBlock(var1, var2);
                this.fe = false;
                this.fd = null;
            }
        }
    }

    private BlockPos gq() {
        double var1 = this.range.O();
        BlockPos var3 = Bh.player.blockPosition();
        for (BlockPos var5 : BlockPos.withinManhattan(var3, (int) var1, (int) var1, (int) var1)) {
            if (Bh.level.getBlockState(var5).is(Blocks.ENDER_CHEST) && Bh.player.getEyePosition().distanceToSqr(var5.getCenter()) <= var1 * var1) {
                return var5.immutable();
            }
        }
        return null;
    }

    @Override
    public void am() {
        if (!bG() && Bh.gameMode != null) {
            this.gy();
            switch(this.eR) {
                case kc:
                    this.fZ();
                    break;
                case kb:
                    this.ga();
                    break;
                case jU:
                    this.gc();
                    break;
                case ka:
                    this.gd();
                    break;
                case jV:
                case jW:
                case jX:
                    this.gg();
                case jZ:
                default:
                    break;
                case jY:
                    if (this.fi.e(this.disableTime.O())) {
                        this.bl();
                    }
            }
        }
    }

    private boolean gl() {
        Map var1 = this.gk();
        if (var1 != null && !var1.isEmpty()) {
            for (Entry var3 : (java.lang.Iterable<Entry>) (var1.entrySet())) {
                int var4 = (Integer) var3.getKey();
                if (var4 >= 0 && var4 <= 40) {
                    ItemStack var5 = var4 >= 36 ? Bh.player.getInventory().getItem(var4 - 36) : Bh.player.getInventory().getItem(var4);
                    if (!var5.is((Item) var3.getValue())) {
                        return false;
                    }
                }
            }
            return true;
        } else {
            return false;
        }
    }

    private int gr() {
        for (int var1 = 0; var1 < 36; var1++) {
            ItemStack var2 = Bh.player.getInventory().getItem(var1);
            if (var2.getItem() instanceof BlockItem && ((BlockItem) var2.getItem()).getBlock() instanceof ShulkerBoxBlock) {
                return var1 < 9 ? 36 + var1 : var1;
            }
        }
        return -1;
    }

    private Map gk() {
        String var1 = this.kitName.ab();
        if (var1 != null && !var1.isEmpty()) {
            try {
                return MxAddon.i.ab(var1);
            } catch (Exception var3) {
                return null;
            }
        } else {
            return null;
        }
    }

    static {
        NativeLoader.___(53, AutoRegearLala.class);
        NativeRegistration.___53_190(AutoRegearLala.class);
    }

    private int gj(ShulkerBoxMenu h) {
        Map var2 = this.gk();
        if (var2 != null && !var2.isEmpty()) {
            for (Entry var10 : (java.lang.Iterable<Entry>) (var2.entrySet())) {
                int var11 = (Integer) var10.getKey();
                if (var11 >= 0 && var11 <= 40) {
                    ItemStack var6 = var11 >= 36 ? Bh.player.getInventory().getItem(var11 - 36) : Bh.player.getInventory().getItem(var11);
                    if (var6.isEmpty() || !var6.is((Item) var10.getValue())) {
                        for (int var7 = 0; var7 < 27; var7++) {
                            ItemStack var8 = h.getSlot(var7).getItem();
                            if (var8.is((Item) var10.getValue())) {
                                return var7;
                            }
                        }
                    }
                }
            }
            return -1;
        } else {
            for (int var3 = 0; var3 < 27; var3++) {
                ItemStack var4 = h.getSlot(var3).getItem();
                if (!var4.isEmpty()) {
                    Item var5 = var4.getItem();
                    if (var5 == Items.TOTEM_OF_UNDYING || var5 instanceof ArmorItem || var5 == Items.GOLDEN_APPLE || var5 == Items.ENCHANTED_GOLDEN_APPLE || var5 == Items.OBSIDIAN || var5 == Items.END_CRYSTAL) {
                        return var3;
                    }
                }
            }
            return -1;
        }
    }

    private void gw(BlockPos pos) {
        BlockHitResult var2 = new BlockHitResult(pos.getCenter().add(0.0, 0.5, 0.0), Direction.UP, pos, false);
        mx.addon.module.Module.bI(id -> new ServerboundUseItemOnPacket(InteractionHand.MAIN_HAND, var2, id));
    }

    private int gh() {
        for (int var1 = 0; var1 < 36; var1++) {
            if (Bh.player.getInventory().getItem(var1).isEmpty()) {
                return var1;
            }
        }
        return -1;
    }

    private void gd() {
        if (!(Bh.player.containerMenu instanceof ShulkerBoxMenu)) {
            if (this.fb.e(1500.0)) {
                if (this.eS != null) {
                    if (this.silentDisplay.u()) {
                        this.eQ = true;
                    }
                    this.gw(this.eS);
                }
                this.fb.a();
                if (this.eS == null) {
                    this.go();
                }
            }
        } else if (!this.eV) {
            this.gm();
            this.go();
        } else if (this.fa.e(this.regearDelay.O())) {
            if (this.autoDisable.u() && !this.eW && this.gl()) {
                this.gm();
                this.go();
            } else {
                this.eW = true;
                ShulkerBoxMenu var1 = (ShulkerBoxMenu) Bh.player.containerMenu;
                int var2 = (int) this.perAction.O();
                int var3 = 0;
                for (int var4 = 0; var4 < var2; var4++) {
                    int[] var5 = this.gi(var1);
                    if (var5 == null) {
                        this.gm();
                        this.go();
                        return;
                    }
                    boolean var6 = false;
                    mx.addon.module.Kit var7 = mx.addon.module.Kit.kY;
                    if (var7 != null && !this.gk().isEmpty()) {
                        ItemStack var8 = var1.getSlot(var5[0]).getItem().copy();
                        var6 = var7.lw(Bh.player.getInventory(), var5[0], var8);
                    }
                    if (!var6) {
                        int var10 = var1.getSlot(0).getItem().getCount() + var1.getSlot(var5[0]).getItem().getCount();
                        Bh.gameMode.handleInventoryMouseClick(var1.containerId, var5[0], 0, ClickType.QUICK_MOVE, Bh.player);
                        int var9 = var1.getSlot(0).getItem().getCount() + var1.getSlot(var5[0]).getItem().getCount();
                        if (var9 != var10) {
                            var6 = true;
                        }
                    }
                    if (var6) {
                        var3++;
                    }
                }
                if (var3 == 0) {
                    this.eX++;
                    if (this.eX >= 3) {
                        this.gm();
                        this.go();
                        return;
                    }
                } else {
                    this.eX = 0;
                }
                this.fa.a();
            }
        }
    }

    private double gv(BlockPos a, BlockPos b) {
        double var3 = a.getX() - b.getX();
        double var5 = a.getZ() - b.getZ();
        return var3 * var3 + var5 * var5;
    }

    private void fY() {
        this.eR = AutoRegearLalaStage.jU;
        this.eS = null;
        this.eT = null;
        this.eU = false;
        this.eV = false;
        this.eW = false;
        this.eX = 0;
        this.fg = false;
        this.fh = 0;
        this.fe = false;
        this.fd = null;
        this.eY.a();
        this.eZ.a();
        this.fa.a();
        this.fb.a();
    }

    private int[] gi(ShulkerBoxMenu h) {
        Map var2 = this.gk();
        if (var2 != null && !var2.isEmpty()) {
            for (Entry var12 : (java.lang.Iterable<Entry>) (var2.entrySet())) {
                int var13 = (Integer) var12.getKey();
                if (var13 >= 0 && var13 <= 35) {
                    ItemStack var6 = Bh.player.getInventory().getItem(var13);
                    if (var6.isEmpty() || !var6.is((Item) var12.getValue()) || var6.getCount() < var6.getMaxStackSize()) {
                        for (int var7 = 0; var7 < 27; var7++) {
                            ItemStack var8 = h.getSlot(var7).getItem();
                            if (var8.is((Item) var12.getValue())) {
                                return new int[] { var7, var13 };
                            }
                        }
                    }
                }
            }
            return null;
        } else {
            for (int var3 = 0; var3 < 27; var3++) {
                ItemStack var4 = h.getSlot(var3).getItem();
                if (!var4.isEmpty()) {
                    Item var5 = var4.getItem();
                    if (var5 == Items.TOTEM_OF_UNDYING || var5 instanceof ArmorItem || var5 == Items.GOLDEN_APPLE || var5 == Items.ENCHANTED_GOLDEN_APPLE || var5 == Items.END_CRYSTAL || var5 == Items.OBSIDIAN || var5 == Items.EXPERIENCE_BOTTLE || var5 == Items.ENDER_PEARL) {
                        return new int[] { var3, -1 };
                    }
                }
            }
            for (int var9 = 0; var9 < 27; var9++) {
                ItemStack var11 = h.getSlot(var9).getItem();
                if (!var11.isEmpty()) {
                    return new int[] { var9, -1 };
                }
            }
            return null;
        }
    }

    private Direction gz(BlockPos pos) {
        try {
            Direction var2 = mx.addon.world.WorldUtils06.gz(pos);
            if (var2 != null) {
                return var2;
            }
        } catch (Exception var3) {
        }
        return Direction.UP;
    }

    private double gA(BlockPos pos) {
        try {
            return mx.addon.module.PacketMine.xv(pos);
        } catch (Exception var3) {
            return 50.0;
        }
    }

    private void ga() {
        if (this.eY.e(this.placeDelay.O())) {
            BlockPos var1 = this.gp();
            if (var1 != null) {
                this.eS = var1;
                this.eR = AutoRegearLalaStage.jW;
            } else {
                int var2 = this.gr();
                if (var2 == -1) {
                    this.eR = AutoRegearLalaStage.jU;
                } else {
                    BlockPos var3 = this.gt();
                    if (var3 != null) {
                        int var4 = Bh.player.getInventory().selected;
                        this.gB(var2);
                        this.gb(var3);
                        this.gC(var2, var4);
                        this.eY.a();
                        this.eS = var3;
                    }
                }
            }
        }
    }

    private int gs() {
        for (int var1 = 0; var1 < 36; var1++) {
            if (Bh.player.getInventory().getItem(var1).is(Items.ENDER_CHEST)) {
                return var1 < 9 ? 36 + var1 : var1;
            }
        }
        return -1;
    }

    private void gg() {
        switch(this.eR) {
            case jV:
                BlockPos var5 = this.gq();
                if (var5 != null) {
                    this.eS = var5;
                    this.eR = AutoRegearLalaStage.jZ;
                    return;
                }
                if (!this.eY.e(this.placeDelay.O())) {
                    return;
                }
                int var6 = this.gs();
                if (var6 == -1) {
                    this.eR = AutoRegearLalaStage.jU;
                    return;
                }
                BlockPos var8 = this.gt();
                if (var8 == null) {
                    return;
                }
                int var9 = Bh.player.getInventory().selected;
                this.gB(var6);
                this.gb(var8);
                this.gC(var6, var9);
                this.eY.a();
                this.eS = var8;
                this.eR = AutoRegearLalaStage.jZ;
                break;
            case jW:
                if (Bh.player.containerMenu instanceof ChestMenu) {
                    this.eV = this.take.u();
                    this.eW = false;
                    this.eR = AutoRegearLalaStage.ka;
                    return;
                }
                if (this.eU || !this.eZ.e(this.enderChestDelay.O()) || this.eS == null) {
                    return;
                }
                this.eU = true;
                if (this.silentDisplay.u()) {
                    this.eQ = true;
                }
                this.gw(this.eS);
                if (this.swing.al() == AutoRegearLalaSwing.kP) {
                    Bh.player.swing(InteractionHand.MAIN_HAND);
                }
                this.eZ.a();
                this.fb.a();
                break;
            case jX:
                if (!(Bh.player.containerMenu instanceof ChestMenu)) {
                    if (!this.fb.e(3000.0)) {
                        return;
                    }
                    this.go();
                    return;
                }
                if (!this.fa.e(this.regearDelay.O())) {
                    return;
                }
                AbstractContainerMenu var1 = Bh.player.containerMenu;
                int var2 = -1;
                for (int var3 = 0; var3 < 27; var3++) {
                    ItemStack var4 = var1.getSlot(var3).getItem();
                    if (var4.getItem() instanceof BlockItem && ((BlockItem) var4.getItem()).getBlock() instanceof ShulkerBoxBlock) {
                        var2 = var3;
                        break;
                    }
                }
                if (var2 == -1) {
                    this.go();
                    return;
                }
                int var7 = this.gh();
                if (var7 == -1) {
                    this.go();
                    this.bl();
                    return;
                }
                Bh.gameMode.handleInventoryMouseClick(var1.containerId, var2, 0, ClickType.QUICK_MOVE, Bh.player);
                this.fg = true;
                if (this.twoStep.u()) {
                    this.gn();
                    this.eR = AutoRegearLalaStage.jU;
                    this.eT = null;
                    this.eS = null;
                    this.eU = false;
                    return;
                }
                this.go();
        }
    }

    private void gB(int handlerSlot) {
        switch((AutoRegearLalaSwitchMode) this.switchMode.al()) {
            case je:
            default:
                break;
            case jf:
                if (handlerSlot >= 36 && handlerSlot <= 44) {
                    int var2 = handlerSlot - 36;
                    Bh.player.getInventory().selected = var2;
                    Bh.player.connection.send(new ServerboundSetCarriedItemPacket(var2));
                } else {
                    mx.addon.nativebridge.NativeBridge03.zS(handlerSlot, Bh.player.getInventory().selected);
                }
                break;
            case jd:
            case jc:
                mx.addon.nativebridge.NativeBridge03.zS(handlerSlot, Bh.player.getInventory().selected);
        }
    }

    private void gx(BlockPos pos) {
        if (pos != null && Bh.level != null && !Bh.level.isEmptyBlock(pos)) {
            this.fe = true;
            this.fd = pos.immutable();
            this.fc.a();
            this.ff = this.gA(pos);
        }
    }

    @Override
    public void v() {
        this.fY();
        this.fZ();
    }

    @Override
    public String ak() {
        return this.eR.name();
    }

    private void gn() {
        if (Bh.screen != null) {
            this.eQ = false;
            Bh.setScreen(null);
        } else {
            this.eQ = false;
        }
        if (Bh.player.containerMenu != null && Bh.player.containerMenu != Bh.player.inventoryMenu) {
            Bh.player.connection.send(new ServerboundContainerClosePacket(Bh.player.containerMenu.containerId));
            Bh.player.containerMenu = Bh.player.inventoryMenu;
        }
    }

    @Override
    public void z() {
        this.eQ = false;
        this.fY();
    }

    private boolean gu(BlockPos pos, double range) {
        if (!mx.addon.world.WorldUtils06.IQ(pos, range)) {
            return false;
        } else if (!Bh.level.getBlockState(pos.above()).isAir()) {
            return false;
        } else if (!Bh.level.getBlockState(pos.above(2)).isAir()) {
            return false;
        } else {
            int var4 = 0;
            for (Direction var8 : new Direction[] { Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST }) {
                if (Bh.level.getBlockState(pos.relative(var8)).isAir() && Bh.level.getBlockState(pos.relative(var8).above()).isAir()) {
                    var4++;
                }
            }
            return var4 >= 1;
        }
    }

    private static native Object gH(char var0);
}
