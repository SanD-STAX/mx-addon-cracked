/*
 * [去混淆] 原类: a.a.a.a.b.d.c
 * [去混淆] 新类: mx.addon.nativebridge.NativeBridge03
 * [去混淆] 角色: NativeBridge helper
 */
package mx.addon.nativebridge;

import mx.addon.module.XCarry;
import mx.addon.module.AntiCheat;
import mx.addon.MxAddon;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeBridge03 implements mx.addon.render.MinecraftHolder {

    static int Km;

    public static boolean Kn;

    static int kN;

    public static int Al(Block block) {
        return xO(block.asItem());
    }

    public static native int yV(Item item);

    public static native void zY(int id);

    public static native void zX(int fromId);

    public static native int Ar(Predicate predicate);

    public static native boolean Am(Item item, Class clazz);

    public static native int Aj();

    public static int pw(Block blockIn) {
        return Ad(x -> x.getItem() instanceof BlockItem && ((BlockItem) x.getItem()).getBlock() == blockIn);
    }

    private static native void zT(int slot, int selectedSlot);

    public static native int Ah(MobEffect targetEffect);

    public static native Map Ao();

    public static native void zR(int slot, int selectedSlot);

    public static int Ap(Predicate<ItemStack> predicate) {
        if (AntiCheat.Vv.priorHotbar.u()) {
            return Aq(predicate);
        } else {
            if (XCarry.Kz.AF() && MxAddon.j.Bf() != null && MxAddon.j.Bf().hh().u()) {
                for (int var1 = 1; var1 <= 4; var1++) {
                    if (predicate.test(XCarry.Kz.AH(var1))) {
                        return var1;
                    }
                }
            }
            for (int var3 = 35; var3 >= 0; var3--) {
                ItemStack var2 = Aa(var3);
                if (predicate.test(var2)) {
                    return var3 < 9 ? var3 + 36 : var3;
                }
            }
            if (XCarry.Kz.AF() && (MxAddon.j.Bf() == null || !MxAddon.j.Bf().hh().u())) {
                for (int var4 = 1; var4 <= 4; var4++) {
                    if (predicate.test(XCarry.Kz.AH(var4))) {
                        return var4;
                    }
                }
            }
            return -1;
        }
    }

    public static int Aq(Predicate<ItemStack> predicate) {
        if (XCarry.Kz.AF() && MxAddon.j.Bf() != null && MxAddon.j.Bf().hh().u()) {
            for (int var1 = 1; var1 <= 4; var1++) {
                if (predicate.test(XCarry.Kz.AH(var1))) {
                    return var1;
                }
            }
        }
        for (int var3 = 0; var3 < 36; var3++) {
            ItemStack var2 = Aa(var3);
            if (predicate.test(var2)) {
                return var3 < 9 ? var3 + 36 : var3;
            }
        }
        if (XCarry.Kz.AF() && (MxAddon.j.Bf() == null || !MxAddon.j.Bf().hh().u())) {
            for (int var4 = 1; var4 <= 4; var4++) {
                if (predicate.test(XCarry.Kz.AH(var4))) {
                    return var4;
                }
            }
        }
        return -1;
    }

    public static native int Af();

    public static native void zU(int slot);

    public static Item Ac(int i) {
        return Aa(i).getItem();
    }

    public static native int Ag(Class clazz);

    public static native int zZ();

    public static int Ak() {
        return Ad(x -> x.getItem() instanceof BlockItem && !mx.addon.world.WorldUtils06.JD(Block.byItem(x.getItem())) && x.getItem() != Items.COBWEB);
    }

    public static native int px(Class clazz);

    public static ItemStack Ab(int id) {
        if (Bh.player == null) {
            return ItemStack.EMPTY;
        } else {
            AbstractContainerMenu var1 = Bh.player.containerMenu;
            if (var1 == null) {
                return ItemStack.EMPTY;
            } else {
                for (int var2 = 0; var2 < var1.slots.size(); var2++) {
                    Slot var3 = (Slot) var1.slots.get(var2);
                    if (var3.index == id) {
                        return var3.getItem();
                    }
                }
                return ItemStack.EMPTY;
            }
        }
    }

    public static int An(Item item) {
        return Aq(x -> x.getItem() == item);
    }

    public static int Ad(Predicate<ItemStack> predicate) {
        for (int var1 = 0; var1 < 9; var1++) {
            if (predicate.test(Aa(var1))) {
                return var1;
            }
        }
        return -1;
    }

    static {
        NativeLoader.___(313, NativeBridge03.class);
        NativeRegistration.___313_340(NativeBridge03.class);
    }

    public static native void zV(int fromId, int toId);

    public static native void zW(int id);

    public static ItemStack Aa(int i) {
        return Bh.player.getInventory().getItem(i);
    }

    public static native int Ae();

    public static native int Ai(Class clazz);

    public static int pv(Item input) {
        return Ad(x -> x.getItem() == input);
    }

    private static native boolean zQ(boolean isHighPriority);

    public static int xO(Item item) {
        return Aq(x -> x.getItem() == item);
    }

    public static native void zS(int slot, int selectedSlot);
}
