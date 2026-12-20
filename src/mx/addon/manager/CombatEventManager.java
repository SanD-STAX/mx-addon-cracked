/*
 * [去混淆] 原类: a.a.a.c.a.f
 * [去混淆] 新类: mx.addon.manager.CombatEventManager
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.BlockStateEvent;
import mx.addon.event.ScreenChangeEvent;
import mx.addon.event.WorldChangeEvent;
import mx.addon.MxAddon;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EnderChestBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.world.phys.AABB;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class CombatEventManager implements mx.addon.render.MinecraftHolder {

    public final Map ht;

    public boolean hy;

    private int hA;

    public final Map hu;

    public boolean hw;

    private int hB;

    private final mx.addon.math.CooldownTimer hz;

    public final CopyOnWriteArrayList hv;

    private int hx;

    public static Screen hr;

    public final NonNullList hs = NonNullList.withSize(27, ItemStack.EMPTY);

    public static final int hq = 400;

    @EventSubscribe
    private void iw(mx.addon.event.PlayerKillEvent event) {
        this.iC(event.b(), x -> ((RenderStateHolder) x).a = 0L);
    }

    @EventSubscribe
    private void iv(mx.addon.event.EntityRemoveEvent event) {
        if (!mx.addon.module.Module.bG() && event.b() instanceof ThrownPotion var3) {
            AABB var12 = var3.getBoundingBox().inflate(4.0, 2.0, 4.0);
            List var4 = Bh.level.getEntitiesOfClass(Player.class, var12);
            if (var4.isEmpty()) {
                return;
            }
            for (Player var6 : (java.lang.Iterable<Player>) (var4)) {
                double var7 = var3.distanceToSqr(var6);
                if (!(var7 >= 16.0)) {
                    double var9 = 1.0 - Math.sqrt(var7) / 4.0;
                    int var11 = (int) (var9 * 400.0 + 0.5);
                    this.iC(var6, x -> ((RenderStateHolder) x).a = Bh.level.getGameTime() + var11);
                }
            }
        }
    }

    public long iy(Player player) {
        RenderStateHolder var2 = (RenderStateHolder) this.hu.get(player);
        return var2 == null ? 0L : Math.max(0L, var2.a - Bh.level.getGameTime());
    }

    @EventSubscribe
    private void it(BlockStateEvent event) {
        if (event.b.getBlock() instanceof EnderChestBlock && this.hx == 0) {
            this.hx = 1;
        }
    }

    public CombatEventManager() {
        this.ht = new ConcurrentHashMap();
        this.hu = new ConcurrentHashMap();
        this.hv = new CopyOnWriteArrayList();
        this.hw = false;
        this.hz = new mx.addon.math.CooldownTimer();
        this.hA = 0;
        this.hB = 0;
        MxAddon.e.d(this);
    }

    private void iB(Player player) {
        for (float var5 : new float[] { 0.0F, 0.3F, -0.3F }) {
            for (float var9 : new float[] { 0.0F, 0.3F, -0.3F }) {
                for (int var13 : new int[] { -1, 0, 1, 2 }) {
                    BlockPos var14 = new mx.addon.world.WorldUtils02(player.getX() + var5, player.getY(), player.getZ() + var9).above(var13);
                    if (new AABB(var14).intersects(player.getBoundingBox()) && Bh.level.getBlockState(var14).getBlock() == Blocks.COBWEB) {
                        this.hv.add(player);
                        return;
                    }
                }
            }
        }
    }

    private void iC(Player key, Consumer consumer) {
        RenderStateHolder var3 = (RenderStateHolder) this.hu.computeIfAbsent(key, k -> new RenderStateHolder());
        consumer.accept(var3);
    }

    @EventSubscribe
    private void ix(ScreenChangeEvent event) {
        if (this.hx == 1 && event.X instanceof ContainerScreen) {
            this.hx = 2;
        } else if (this.hx != 0) {
            if (Bh.screen instanceof ContainerScreen) {
                ChestMenu var2 = (ChestMenu) ((ContainerScreen) Bh.screen).getMenu();
                if (var2 != null) {
                    Container var3 = var2.getContainer();
                    for (int var4 = 0; var4 < 27; var4++) {
                        this.hs.set(var4, var3.getItem(var4));
                    }
                    this.hw = true;
                    this.hx = 0;
                }
            }
        }
    }

    public void am() {
        if (hr != null && Bh.screen == null) {
            Bh.setScreen(hr);
            hr = null;
        }
        this.hv.clear();
        for (Player var2 : (java.lang.Iterable<Player>) (MxAddon.x.tm())) {
            this.ht.put(var2, new HudAnchor(var2.getArmorValue(), var2.getAttributeValue(Attributes.ARMOR_TOUGHNESS)));
            this.iB(var2);
        }
        if (this.hz.d(1.0)) {
            this.hz.a();
            this.hA = Math.max(this.hB - mx.addon.nativebridge.NativeBridge03.yV(Items.END_CRYSTAL), 0);
            this.hB = mx.addon.nativebridge.NativeBridge03.yV(Items.END_CRYSTAL);
        }
    }

    public int iz() {
        return this.hA;
    }

    @EventSubscribe
    public void is(WorldChangeEvent event) {
        this.hv.clear();
        this.ht.clear();
        this.hu.clear();
        this.hs.clear();
        this.hw = false;
    }

    @EventSubscribe
    private void iu(mx.addon.event.PacketReceiveEvent event) {
        if (event.o() instanceof ClientboundPlayerPositionPacket) {
            this.hy = false;
        }
    }

    public boolean iA(Player player) {
        return this.hv.contains(player);
    }
}
