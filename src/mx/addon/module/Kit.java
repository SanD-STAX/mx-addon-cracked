/*
 * [去混淆] 原类: a.a.a.b.a.a.i.j
 * [去混淆] 新类: mx.addon.module.Kit
 * [去混淆] 真实模块名: Kit
 * [去混淆] 角色: Client 分类模块类（真实模块名: Kit）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Kit extends mx.addon.module.Module {

    private final boolean lc;

    public final mx.addon.setting.BooleanSetting gA;

    private Map la;

    public static Kit kY;

    public final mx.addon.setting.StringSetting eP = this.bx(new mx.addon.setting.StringSetting((String) "Kit", (String) "default")).af((old, kit) -> this.lt(kit));

    public final mx.addon.setting.BooleanSetting kZ = this.bA(new mx.addon.setting.BooleanSetting((String) "Save", false)).C(this::lu);

    private final List lb;

    public static boolean $skidonion$312717951;

    private void lu() {
        try {
            this.kZ.w(false);
            MxAddon.i.Z(this.eP.ab());
        } catch (Exception var5) {
        } finally {
            this.lt(this.eP.ab());
        }
    }

    public boolean ly(Item item) {
        return this.gk().containsValue(item);
    }

    public Map gk() {
        return this.la;
    }

    public boolean lw(Inventory dummy, int fromId, ItemStack fromStack) {
        if (!fromStack.isEmpty() && this.gk().containsValue(fromStack.getItem())) {
            if (this.gA.u() && fromStack.getItem() == Items.ELYTRA) {
                return false;
            } else {
                for (Entry var5 : (java.lang.Iterable<Entry>) (this.gk().entrySet())) {
                    if (this.lz((Item) var5.getValue(), fromStack.getItem())) {
                        int var6 = (Integer) var5.getKey();
                        ItemStack var7 = dummy.getItem(var6);
                        int var8 = mx.addon.nativebridge.NativeBridge05.If(var6);
                        if (!this.lz(var7.getItem(), (Item) var5.getValue())) {
                            if (var7.isEmpty()) {
                                mx.addon.nativebridge.NativeBridge03.zV(fromId, var8);
                                dummy.setItem(var6, fromStack);
                                return true;
                            }
                            if (this.gA.u() && var7.getItem() == Items.ELYTRA) {
                                return false;
                            }
                            if (this.gk().containsValue(var7.getItem())) {
                                mx.addon.nativebridge.NativeBridge03.zV(fromId, var8);
                                dummy.setItem(var6, fromStack);
                            } else {
                                mx.addon.nativebridge.NativeBridge03.zY(var8);
                                dummy.removeItemNoUpdate(var6);
                            }
                            return true;
                        }
                        if (var7.getCount() < var7.getMaxStackSize()) {
                            mx.addon.nativebridge.NativeBridge03.zX(fromId);
                            dummy.addResource(fromStack);
                            return true;
                        }
                        if (var7.isDamageableItem() && var7.getDamageValue() > fromStack.getDamageValue()) {
                            if (!this.gA.u() || var7.getItem() != Items.ELYTRA && fromStack.getItem() != Items.ELYTRA) {
                                int var9;
                                if ((var9 = mx.addon.nativebridge.NativeBridge03.zZ()) == -1) {
                                    mx.addon.nativebridge.NativeBridge03.zV(var8, mx.addon.nativebridge.NativeBridge05.If(var9));
                                    mx.addon.nativebridge.NativeBridge03.zV(fromId, var8);
                                    dummy.setItem(var6, fromStack);
                                    dummy.setItem(var9, var7);
                                } else {
                                    mx.addon.nativebridge.NativeBridge03.zY(var8);
                                    mx.addon.nativebridge.NativeBridge03.zV(fromId, var8);
                                    dummy.setItem(var6, fromStack);
                                }
                                return true;
                            }
                            return false;
                        }
                    }
                }
                return false;
            }
        } else {
            return false;
        }
    }

    static {
        NativeLoader.___(101, Kit.class);
        NativeRegistration.___101_50(Kit.class);
    }

    public boolean lz(Item a, Item b) {
        a = a == null ? Items.AIR : a;
        b = b == null ? Items.AIR : b;
        return Objects.equals(a, b);
    }

    public List lv() {
        return this.lb;
    }

    public boolean lx(ItemStack check, int index) {
        return this.lz(check.getItem(), (Item) this.gk().get(index));
    }

    @Override
    public void bu() {
        super.bu();
        this.lt(this.eP.ab());
    }

    private void lt(String kit) {
        this.la = MxAddon.i.ab(kit);
        this.lb.clear();
        for (Entry var3 : (java.lang.Iterable<Entry>) (this.la.entrySet())) {
            this.lb.add(new mx.addon.math.Pair((Integer) var3.getKey(), (Item) var3.getValue()));
        }
    }

    public Kit() {
        super((String) "Kit", mx.addon.module.Category.Client);
        this.gA = this.bA(new mx.addon.setting.BooleanSetting((String) "IgnoreElytra", false)).D((String) "忽略鞘翅");
        this.la = new HashMap();
        this.lb = new ArrayList();
        this.lc = false;
        kY = this;
    }

    private static native Object lB(char var0);
}
