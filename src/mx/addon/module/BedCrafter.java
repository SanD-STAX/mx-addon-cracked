/*
 * [去混淆] 原类: a.a.a.b.a.a.b.H
 * [去混淆] 新类: mx.addon.module.BedCrafter
 * [去混淆] 真实模块名: BedCrafter
 * [去混淆] 角色: Misc 分类模块类（真实模块名: BedCrafter）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import net.minecraft.world.inventory.ClickType;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.item.BedItem;
import net.minecraft.client.gui.screens.recipebook.RecipeCollection;
import net.minecraft.world.item.crafting.RecipeHolder;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BedCrafter extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting rotate = this.bA(new mx.addon.setting.BooleanSetting((String) "Rotate", false));

    public static BedCrafter Pr;

    private final mx.addon.setting.BooleanSetting disable;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 5, 0, 8));

    public static boolean $skidonion$1368353522;

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (EK() == 0) {
            if (Bh.player.containerMenu instanceof CraftingMenu) {
                Bh.player.closeContainer();
            }
            if (this.disable.u()) {
                this.bl();
            }
        } else {
            if (Bh.player.containerMenu instanceof CraftingMenu) {
                boolean var2 = false;
                for (RecipeCollection var4 : Bh.player.getRecipeBook().getCollections()) {
                    for (RecipeHolder var6 : var4.getDisplayRecipes(true)) {
                        if (var6.value().getResultItem(Bh.level.registryAccess()).getItem() instanceof BedItem) {
                            for (int var7 = 0; var7 < EK(); var7++) {
                                var2 = true;
                                Bh.gameMode.handlePlaceRecipe(Bh.player.containerMenu.containerId, var6, false);
                                Bh.gameMode.handleInventoryMouseClick(Bh.player.containerMenu.containerId, 0, 1, ClickType.QUICK_MOVE, Bh.player);
                            }
                            break;
                        }
                    }
                }
                if (!var2) {
                    if (Bh.player.containerMenu instanceof CraftingMenu) {
                        Bh.player.closeContainer();
                    }
                    if (this.disable.u()) {
                        this.bl();
                    }
                }
            } else {
                this.EL();
            }
        }
    }

    private native void EL();

    public static native int EK();

    public BedCrafter() {
        super((String) "BedCrafter", mx.addon.module.Category.Misc);
        this.disable = this.bA(new mx.addon.setting.BooleanSetting((String) "Disable", true));
        this.aU((String) "自动制作床");
        Pr = this;
    }

    static {
        NativeLoader.___(378, BedCrafter.class);
        NativeRegistration.___378_40(BedCrafter.class);
    }

    private static native Object EM(char var0);
}
