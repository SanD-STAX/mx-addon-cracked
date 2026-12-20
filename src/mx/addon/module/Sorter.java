/*
 * [去混淆] 原类: a.a.a.b.a.a.c.f
 * [去混淆] 新类: mx.addon.module.Sorter
 * [去混淆] 真实模块名: Sorter
 * [去混淆] 角色: Player 分类模块类（真实模块名: Sorter）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ClientUpdateEvent;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Sorter extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting takeContainer;

    private final mx.addon.math.CooldownTimer gL;

    private final mx.addon.math.CooldownTimer gK;

    private final mx.addon.setting.DoubleSetting totemKeepAmount;

    private final mx.addon.setting.BooleanSetting dropExtras;

    private final mx.addon.setting.DoubleSetting takeSpeed;

    private final mx.addon.setting.DoubleSetting xCarryDelay;

    private final mx.addon.setting.DoubleSetting safeRange;

    private final mx.addon.setting.DoubleSetting turtleKeepAmount;

    private final mx.addon.setting.DoubleSetting crystalKeepStacks;

    private final mx.addon.setting.EnumSetting xCarryMode;

    public static Sorter gw;

    private final mx.addon.setting.BooleanSetting xCarry;

    private final mx.addon.setting.DoubleSetting armorKeepSets;

    private final mx.addon.setting.BooleanSetting ignoreElytra;

    private final Map gN;

    private final mx.addon.setting.BooleanSetting preferXCarry;

    private final Map gM;

    private final mx.addon.math.CooldownTimer O;

    private final mx.addon.setting.StringSetting kitName = this.bx(new mx.addon.setting.StringSetting("KitName", "default")).ah("配置名");

    private static String gO;

    private final mx.addon.setting.DoubleSetting delay = this.bz(new mx.addon.setting.DoubleSetting("Delay", 25, 0, 1000).X("ms")).Z("间隔");

    private native boolean hR(Item item);

    private native void ii(String name);

    public native mx.addon.setting.BooleanSetting hh();

    private native boolean hP(Item item);

    private native boolean hj();

    private native boolean hs();

    private native int hm(AbstractContainerMenu handler, int containerSlots, int selfSlot);

    private native int hF(Item item);

    private native int ie(Item targetItem, int ignoreSlot);

    private native void if_(int slot);

    @Override
    public void bu() {
        super.bu();
        this.hg();
    }

    private native int hn(Item item, int selfSlot);

    private native boolean ia(Item item);

    private native int hE();

    private native int hD();

    private native boolean hO(Item item);

    private native boolean hv(Item targetItem);

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (Bh.player != null && Bh.level != null) {
            if (Bh.player.containerMenu != Bh.player.inventoryMenu) {
                if (this.takeContainer.u() && this.hi() && this.gL.h(this.takeSpeed.Q()) && this.hj()) {
                    this.gL.a();
                }
            } else if (this.hK()) {
                if (this.xCarry.u() && this.gK.h(this.xCarryDelay.Q()) && this.hr()) {
                    this.gK.a();
                } else {
                    if (this.O.h(this.delay.Q())) {
                        if (this.hY()) {
                            this.O.a();
                        } else if (this.hs()) {
                            this.O.a();
                        } else if (this.hZ()) {
                            this.O.a();
                        } else if (this.ic()) {
                            this.O.a();
                        }
                    }
                }
            }
        }
    }

    private native int hH();

    private native boolean hJ(ItemStack stack);

    private native boolean hS(Item item);

    private native int hI();

    private native int hC(Item item);

    private native int hq(int inventoryIndex, int containerSlots);

    @Override
    public void bs() {
        if (this.bb() && Bh.player != null) {
            this.ii(this.kitName.ab());
        }
    }

    private native int hl(AbstractContainerMenu handler, Item item, int containerSlots);

    private native boolean hM(Item item);

    private native boolean hQ(Item item);

    @Override
    public void v() {
        if (Bh.player != null) {
            this.ii(this.kitName.ab());
        }
    }

    private native int hp(AbstractContainerMenu handler, ItemStack stack, int containerSlots);

    public static native boolean hL(ItemStack stack1, ItemStack stack2);

    private native void hy(int slot);

    private native void hz(int invSlot, int emptyCraftSlot);

    private native boolean hr();

    private native boolean hY();

    static {
        NativeLoader.___(69, Sorter.class);
        NativeRegistration.___69_390(Sorter.class);
    }

    private native boolean hK();

    private native int hB(Item item);

    private native boolean hw();

    private native boolean id(Item item);

    private native ItemStack ho(Item item);

    private native int hG(Item targetItem, int total, int targetCount);

    public Sorter() {
        super("Sorter", mx.addon.module.Category.Player);
        this.takeSpeed = this.bz(new mx.addon.setting.DoubleSetting("TakeSpeed", 10, 0, 300).X("ms")).Z("拿取速度");
        this.safeRange = this.bz(new mx.addon.setting.DoubleSetting("SafeRange", 10, 0, 64).X("m")).Z("安全距离");
        this.dropExtras = this.bA(new mx.addon.setting.BooleanSetting("DropExtras", true)).D("丢弃多余物品");
        this.ignoreElytra = this.bA(new mx.addon.setting.BooleanSetting("IgnoreElytra", false)).D("忽略鞘翅");
        this.takeContainer = this.bA(new mx.addon.setting.BooleanSetting("TakeContainer", true)).D("拿取容器");
        this.xCarry = this.bA(new mx.addon.setting.BooleanSetting("XCarry", false).B());
        this.preferXCarry = this.bA(new mx.addon.setting.BooleanSetting("PreferXCarry", false)).D("优先XCarry");
        this.xCarryMode = this.bB(new mx.addon.setting.EnumSetting("XCarryMode", XCarryMode.oA, this.xCarry::y)).ap("存储内容");
        this.xCarryDelay = this.bz(new mx.addon.setting.DoubleSetting("XCarryDelay", 50, 0, 500, this.xCarry::y).X("ms")).Z("存储间隔");
        this.armorKeepSets = this.bz(new mx.addon.setting.DoubleSetting("ArmorKeepSets", 1, 0, 5, () -> this.xCarry.y() && this.xCarryMode.aq(XCarryMode.oA))).Z("保留套数");
        this.crystalKeepStacks = this.bz(new mx.addon.setting.DoubleSetting("CrystalKeepStacks", 1, 0, 10, () -> this.xCarry.y() && this.xCarryMode.aq(XCarryMode.oB))).Z("保留组数");
        this.turtleKeepAmount = this.bz(new mx.addon.setting.DoubleSetting("TurtleKeepAmount", 1, 0, 10, () -> this.xCarry.y() && this.xCarryMode.aq(XCarryMode.oC)).Z("保留数"));
        this.totemKeepAmount = this.bz(new mx.addon.setting.DoubleSetting("TotemKeepAmount", 2, 0, 10, () -> this.xCarry.y() && this.xCarryMode.aq(XCarryMode.oD)).Z("保留数"));
        this.O = new mx.addon.math.CooldownTimer();
        this.gK = new mx.addon.math.CooldownTimer();
        this.gL = new mx.addon.math.CooldownTimer();
        this.gM = new HashMap();
        this.gN = new HashMap();
        this.aU("背包整理");
        gw = this;
    }

    private native boolean hZ();

    private native boolean ib(Item item);

    private native Item ij(String[] parts);

    private native boolean ic();

    private native boolean hW(Item item);

    private native boolean hi();

    private native boolean hV();

    private native boolean hN(Item item);

    private native boolean hX(Item item1, Item item2);

    private native void hg();

    private native boolean hx();

    private native int ih(int inventoryIndex);

    private native boolean hk(AbstractContainerMenu handler, int fromSlot, int toSlot);

    private native int ht(Item target, int need);

    private native void ig(int slotA, int slotB);

    private native boolean hU(int slot);

    private native void hA(int invSlot, int craftSlot);

    private native boolean hu();

    private native boolean hT(Item item);
}
