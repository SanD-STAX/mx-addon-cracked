/*
 * [去混淆] 原类: a.a.a.b.a.a.i.B
 * [去混淆] 新类: mx.addon.module.Items
 * [去混淆] 真实模块名: Items
 * [去混淆] 角色: Client 分类模块类（真实模块名: Items）
 */
package mx.addon.module;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.piston.PistonBaseBlock;
import net.minecraft.client.gui.GuiGraphics;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Items extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting obsidian;

    private final ItemStack IV;

    private final ItemStack IM;

    private final mx.addon.setting.DoubleSetting x;

    private final ItemStack IL;

    GuiGraphics IY;

    private final ItemStack IX;

    private final mx.addon.setting.DoubleSetting offset;

    private final mx.addon.setting.DoubleSetting y;

    private final mx.addon.setting.BooleanSetting eGApple;

    private final mx.addon.setting.BooleanSetting crystal;

    private final mx.addon.setting.BooleanSetting glowstone;

    private final mx.addon.setting.BooleanSetting redStone;

    private final mx.addon.setting.BooleanSetting hideEmpty = this.bA(new mx.addon.setting.BooleanSetting((String) "HideEmpty", true));

    private final mx.addon.setting.BooleanSetting firework;

    private final ItemStack IK;

    private final ItemStack IU;

    int yL;

    private final ItemStack IS;

    int yK;

    private final mx.addon.setting.BooleanSetting gApple;

    private final mx.addon.setting.BooleanSetting piston;

    private final mx.addon.setting.BooleanSetting pearl;

    private final ItemStack IQ;

    private final ItemStack IO;

    private final mx.addon.setting.BooleanSetting enderChest;

    private final mx.addon.setting.BooleanSetting totem;

    private final ItemStack IR;

    private final mx.addon.setting.BooleanSetting anchor;

    private final ItemStack IP;

    private final ItemStack IW;

    private final ItemStack IN;

    private final ItemStack IT;

    private final mx.addon.setting.BooleanSetting xp;

    private final mx.addon.setting.BooleanSetting web;

    public static Items IC;

    public static boolean $skidonion$1785729887;

    private int yV(Item item) {
        int var2 = mx.addon.nativebridge.NativeBridge03.yV(item);
        if (this.hideEmpty.u() && var2 == 0) {
            return 0;
        } else {
            this.yK = this.yK + this.offset.Q();
            return Math.max(var2, 1);
        }
    }

    private void yW(ItemStack itemStack) {
        this.IY.renderItem(itemStack, this.yK, this.yL);
        this.IY.renderItemDecorations(Bh.font, itemStack, this.yK, this.yL);
    }

    @Override
    public void D(GuiGraphics drawContext, float tickDelta) {
        this.IY = drawContext;
        this.yK = this.x.Q() - this.offset.Q();
        this.yL = this.y.Q();
        if (this.crystal.u()) {
            this.IK.setCount(this.yV(net.minecraft.world.item.Items.END_CRYSTAL));
            this.yW(this.IK);
        }
        if (this.xp.u()) {
            this.IL.setCount(this.yV(net.minecraft.world.item.Items.EXPERIENCE_BOTTLE));
            this.yW(this.IL);
        }
        if (this.pearl.u()) {
            this.IM.setCount(this.yV(net.minecraft.world.item.Items.ENDER_PEARL));
            this.yW(this.IM);
        }
        if (this.obsidian.u()) {
            this.IN.setCount(this.yV(net.minecraft.world.item.Items.OBSIDIAN));
            this.yW(this.IN);
        }
        if (this.eGApple.u()) {
            this.IO.setCount(this.yV(net.minecraft.world.item.Items.ENCHANTED_GOLDEN_APPLE));
            this.yW(this.IO);
        }
        if (this.gApple.u()) {
            this.IP.setCount(this.yV(net.minecraft.world.item.Items.GOLDEN_APPLE));
            this.yW(this.IP);
        }
        if (this.totem.u()) {
            this.IQ.setCount(this.yV(net.minecraft.world.item.Items.TOTEM_OF_UNDYING));
            this.yW(this.IQ);
        }
        if (this.web.u()) {
            this.IR.setCount(this.yV(net.minecraft.world.item.Items.COBWEB));
            this.yW(this.IR);
        }
        if (this.anchor.u()) {
            this.IS.setCount(this.yV(net.minecraft.world.item.Items.RESPAWN_ANCHOR));
            this.yW(this.IS);
        }
        if (this.glowstone.u()) {
            this.IT.setCount(this.yV(net.minecraft.world.item.Items.GLOWSTONE));
            this.yW(this.IT);
        }
        int var3;
        if (this.piston.u() && ((var3 = mx.addon.nativebridge.NativeBridge03.Ag(PistonBaseBlock.class)) > 0 || !this.hideEmpty.u())) {
            this.yK = this.yK + this.offset.Q();
            this.IU.setCount(Math.max(1, var3));
            this.yW(this.IU);
        }
        if (this.redStone.u()) {
            this.IV.setCount(this.yV(net.minecraft.world.item.Items.REDSTONE_BLOCK));
            this.yW(this.IV);
        }
        if (this.enderChest.u()) {
            this.IW.setCount(this.yV(net.minecraft.world.item.Items.ENDER_CHEST));
            this.yW(this.IW);
        }
        if (this.firework.u()) {
            this.IX.setCount(this.yV(net.minecraft.world.item.Items.FIREWORK_ROCKET));
            this.yW(this.IX);
        }
    }

    public Items() {
        super((String) "Items", mx.addon.module.Category.Client);
        this.crystal = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystal", true));
        this.xp = this.bA(new mx.addon.setting.BooleanSetting((String) "XP", true));
        this.pearl = this.bA(new mx.addon.setting.BooleanSetting((String) "Pearl", true));
        this.obsidian = this.bA(new mx.addon.setting.BooleanSetting((String) "Obsidian", true));
        this.eGApple = this.bA(new mx.addon.setting.BooleanSetting((String) "E-GApple", true));
        this.gApple = this.bA(new mx.addon.setting.BooleanSetting((String) "GApple", true));
        this.totem = this.bA(new mx.addon.setting.BooleanSetting((String) "Totem", true));
        this.web = this.bA(new mx.addon.setting.BooleanSetting((String) "Web", true));
        this.anchor = this.bA(new mx.addon.setting.BooleanSetting((String) "Anchor", true));
        this.glowstone = this.bA(new mx.addon.setting.BooleanSetting((String) "Glowstone", true));
        this.piston = this.bA(new mx.addon.setting.BooleanSetting((String) "Piston", true));
        this.redStone = this.bA(new mx.addon.setting.BooleanSetting((String) "RedStone", true));
        this.enderChest = this.bA(new mx.addon.setting.BooleanSetting((String) "EnderChest", true));
        this.firework = this.bA(new mx.addon.setting.BooleanSetting((String) "Firework", true));
        this.x = this.bz(new mx.addon.setting.DoubleSetting((String) "X", 100, 0, 1500));
        this.y = this.bz(new mx.addon.setting.DoubleSetting((String) "Y", 100, 0, 1000));
        this.offset = this.bz(new mx.addon.setting.DoubleSetting((String) "Offset", 18, 0, 30));
        this.IK = new ItemStack(net.minecraft.world.item.Items.END_CRYSTAL);
        this.IL = new ItemStack(net.minecraft.world.item.Items.EXPERIENCE_BOTTLE);
        this.IM = new ItemStack(net.minecraft.world.item.Items.ENDER_PEARL);
        this.IN = new ItemStack(net.minecraft.world.item.Items.OBSIDIAN);
        this.IO = new ItemStack(net.minecraft.world.item.Items.ENCHANTED_GOLDEN_APPLE);
        this.IP = new ItemStack(net.minecraft.world.item.Items.GOLDEN_APPLE);
        this.IQ = new ItemStack(net.minecraft.world.item.Items.TOTEM_OF_UNDYING);
        this.IR = new ItemStack(net.minecraft.world.item.Items.COBWEB);
        this.IS = new ItemStack(net.minecraft.world.item.Items.RESPAWN_ANCHOR);
        this.IT = new ItemStack(net.minecraft.world.item.Items.GLOWSTONE);
        this.IU = new ItemStack(net.minecraft.world.item.Items.PISTON);
        this.IV = new ItemStack(net.minecraft.world.item.Items.REDSTONE_BLOCK);
        this.IW = new ItemStack(net.minecraft.world.item.Items.ENDER_CHEST);
        this.IX = new ItemStack(net.minecraft.world.item.Items.FIREWORK_ROCKET);
        this.aU((String) "物品数量");
        IC = this;
    }

    static {
        NativeLoader.___(290, Items.class);
        NativeRegistration.___290_40(Items.class);
    }

    private static native Object yX(char var0);
}
