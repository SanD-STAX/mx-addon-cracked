/*
 * [去混淆] 原类: a.a.a.a.b.d.e
 * [去混淆] 新类: mx.addon.nativebridge.NativeBridge05
 * [去混淆] 角色: NativeBridge helper
 */
package mx.addon.nativebridge;

import mx.addon.accessor.CreativeModeInventoryScreenAccessor;
import mx.addon.accessor.HorseInventoryMenuAccessor;
import net.minecraft.world.entity.animal.horse.AbstractChestedHorse;
import net.minecraft.world.entity.animal.horse.AbstractHorse;
import net.minecraft.world.entity.animal.horse.Horse;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.BeaconMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.BrewingStandMenu;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.HorseInventoryMenu;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.BlastFurnaceMenu;
import net.minecraft.world.inventory.SmokerMenu;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.inventory.FurnaceMenu;
import net.minecraft.world.inventory.CartographyTableMenu;
import net.minecraft.world.inventory.LecternMenu;
import net.minecraft.world.inventory.StonecutterMenu;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen.ItemPickerMenu;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeBridge05 implements mx.addon.render.MinecraftHolder {

    public static int UF;

    public static int UC;

    public static int UD;

    public static int Uz;

    public static int UA;

    public static int UB;

    public static int UE;

    private static int Iq(int i) {
        if (Iy(i)) {
            return 30 + i;
        } else {
            return Iz(i) ? 3 + (i - 9) : -1;
        }
    }

    private static int Is(AbstractContainerMenu handler, int i) {
        AbstractHorse var2 = ((HorseInventoryMenuAccessor) handler).getEntity();
        if (var2 instanceof Llama var3) {
            int var4 = var3.getStrength();
            if (Iy(i)) {
                return 2 + 3 * var4 + 28 + i;
            }
            if (Iz(i)) {
                return 2 + 3 * var4 + 1 + (i - 9);
            }
        } else if (!(var2 instanceof Horse) && !(var2 instanceof SkeletonHorse) && !(var2 instanceof ZombieHorse)) {
            if (var2 instanceof AbstractChestedHorse var5) {
                boolean var6 = var5.hasChest();
                if (Iy(i)) {
                    return (var6 ? 44 : 29) + i;
                }
                if (Iz(i)) {
                    return (var6 ? 17 : 2) + (i - 9);
                }
            }
        } else {
            if (Iy(i)) {
                return 29 + i;
            }
            if (Iz(i)) {
                return 2 + (i - 9);
            }
        }
        return -1;
    }

    public static boolean Iy(int i) {
        return i >= 0 && i <= 8;
    }

    private static int Iv() {
        return -1;
    }

    private static int In(int i) {
        if (Iy(i)) {
            return 32 + i;
        } else {
            return Iz(i) ? 5 + (i - 9) : -1;
        }
    }

    private static int Ih(int i) {
        return Bh.screen instanceof CreativeModeInventoryScreen && CreativeModeInventoryScreenAccessor.getSelectedTab() == BuiltInRegistries.CREATIVE_MODE_TAB.get(CreativeModeTabs.INVENTORY) ? Ig(i) : -1;
    }

    private static int Ii(int i, int rows) {
        if (Iy(i)) {
            return (rows + 3) * 9 + i;
        } else {
            return Iz(i) ? rows * 9 + (i - 9) : -1;
        }
    }

    private static int Il(int i) {
        if (Iy(i)) {
            return 36 + i;
        } else {
            return Iz(i) ? i : -1;
        }
    }

    public static int If(int i) {
        if (Bh.player == null) {
            return -1;
        } else {
            AbstractContainerMenu var1 = Bh.player.containerMenu;
            if (var1 instanceof InventoryMenu) {
                return Ig(i);
            } else if (var1 instanceof ItemPickerMenu) {
                return Ih(i);
            } else if (var1 instanceof ChestMenu var2) {
                return Ii(i, var2.getRowCount());
            } else if (var1 instanceof CraftingMenu) {
                return Ij(i);
            } else if (var1 instanceof FurnaceMenu) {
                return Ik(i);
            } else if (var1 instanceof BlastFurnaceMenu) {
                return Ik(i);
            } else if (var1 instanceof SmokerMenu) {
                return Ik(i);
            } else if (var1 instanceof DispenserMenu) {
                return Il(i);
            } else if (var1 instanceof EnchantmentMenu) {
                return Im(i);
            } else if (var1 instanceof BrewingStandMenu) {
                return In(i);
            } else if (var1 instanceof MerchantMenu) {
                return Io(i);
            } else if (var1 instanceof BeaconMenu) {
                return Ip(i);
            } else if (var1 instanceof AnvilMenu) {
                return Iq(i);
            } else if (var1 instanceof HopperMenu) {
                return Ir(i);
            } else if (var1 instanceof ShulkerBoxMenu) {
                return Ii(i, 3);
            } else if (var1 instanceof HorseInventoryMenu) {
                return Is(var1, i);
            } else if (var1 instanceof CartographyTableMenu) {
                return It(i);
            } else if (var1 instanceof GrindstoneMenu) {
                return Iu(i);
            } else if (var1 instanceof LecternMenu) {
                return Iv();
            } else if (var1 instanceof LoomMenu) {
                return Iw(i);
            } else {
                return var1 instanceof StonecutterMenu ? Ix(i) : -1;
            }
        }
    }

    private static int Ir(int i) {
        if (Iy(i)) {
            return 32 + i;
        } else {
            return Iz(i) ? 5 + (i - 9) : -1;
        }
    }

    private static int Im(int i) {
        if (Iy(i)) {
            return 29 + i;
        } else {
            return Iz(i) ? 2 + (i - 9) : -1;
        }
    }

    public static int Ig(int i) {
        if (Iy(i)) {
            return 36 + i;
        } else {
            return IA(i) ? 5 + (i - 36) : i;
        }
    }

    private static int It(int i) {
        if (Iy(i)) {
            return 30 + i;
        } else {
            return Iz(i) ? 3 + (i - 9) : -1;
        }
    }

    private static int Iw(int i) {
        if (Iy(i)) {
            return 31 + i;
        } else {
            return Iz(i) ? 4 + (i - 9) : -1;
        }
    }

    private static int Ip(int i) {
        if (Iy(i)) {
            return 28 + i;
        } else {
            return Iz(i) ? 1 + (i - 9) : -1;
        }
    }

    private static int Ik(int i) {
        if (Iy(i)) {
            return 30 + i;
        } else {
            return Iz(i) ? 3 + (i - 9) : -1;
        }
    }

    public static boolean IA(int i) {
        return i >= 36 && i <= 39;
    }

    static {
        NativeLoader.___(431, NativeBridge05.class);
        NativeRegistration.___431_170(NativeBridge05.class);
    }

    private static int Io(int i) {
        if (Iy(i)) {
            return 30 + i;
        } else {
            return Iz(i) ? 3 + (i - 9) : -1;
        }
    }

    public static boolean Iz(int i) {
        return i >= 9 && i <= 35;
    }

    private static int Iu(int i) {
        if (Iy(i)) {
            return 30 + i;
        } else {
            return Iz(i) ? 3 + (i - 9) : -1;
        }
    }

    private static int Ix(int i) {
        if (Iy(i)) {
            return 29 + i;
        } else {
            return Iz(i) ? 2 + (i - 9) : -1;
        }
    }

    private static int Ij(int i) {
        if (Iy(i)) {
            return 37 + i;
        } else {
            return Iz(i) ? i + 1 : -1;
        }
    }
}
