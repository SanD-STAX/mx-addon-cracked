/*
 * [去混淆] 原类: a.a.a.b.a.a.f.c
 * [去混淆] 新类: mx.addon.module.BreedTips
 * [去混淆] 真实模块名: BreedTips
 * [去混淆] 角色: Render 分类模块类（真实模块名: BreedTips）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.awt.Color;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.animal.horse.Donkey;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.core.component.DataComponents;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class BreedTips extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting ew = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 50.0, 0.0, 1000.0, 1.0));

    public static BreedTips ev;

    private Donkey ey;

    private final Map ex = new HashMap();

    public static boolean $skidonion$1615891572;

    static {
        NativeLoader.___(52, BreedTips.class);
        NativeRegistration.___52_10(BreedTips.class);
    }

    public BreedTips() {
        super((String) "BreedTips", mx.addon.module.Category.Render);
        this.aU((String) "繁殖指示");
        ev = this;
    }

    @Override
    public void z() {
        this.ey = null;
        this.ex.clear();
    }

    @EventSubscribe
    private void fS(mx.addon.event.PacketSendEvent event) {
        if (event.o() instanceof ServerboundInteractPacket var3 && var3.action != ServerboundInteractPacket.ATTACK_ACTION && Bh.player.getMainHandItem().get(DataComponents.FOOD) != null) {
            Entity var6;
            try {
                var6 = Bh.level.getEntity(var3.entityId);
            } catch (Exception var5) {
                return;
            }
            if (var6 == null) {
                return;
            }
            if (var6 instanceof Donkey var4 && !var4.isBaby() && var4.isTamed() && var4.isAlive() && this.ex.containsKey(var4.getUUID())) {
                if (this.ex.entrySet().stream().anyMatch(x -> ((UUID) ((java.util.Map.Entry) x).getKey()).equals(var6.getUUID()) && ((java.util.Map.Entry) x).getValue() != null)) {
                    return;
                }
                if (this.ey != null && !this.ex.containsKey(this.ey.getUUID())) {
                    this.ey = null;
                }
                if (this.ey == var4) {
                    return;
                }
                if (this.ey == null) {
                    this.ey = var4;
                } else {
                    this.ex.put(var4.getUUID(), new mx.addon.math.CooldownTimer());
                    this.ex.put(this.ey.getUUID(), new mx.addon.math.CooldownTimer());
                    this.ey = null;
                }
            }
        }
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (!bG()) {
            List var2 = Bh.level.getEntities(EntityType.DONKEY, Bh.player.getBoundingBox().inflate(this.ew.O() / 2.0), e -> !e.isBaby() && e.isAlive() && e.isTamed());
            for (Donkey var4 : (java.lang.Iterable<Donkey>) (var2)) {
                if (!this.ex.containsKey(var4.getUUID())) {
                    this.ex.put(var4.getUUID(), null);
                }
            }
            this.ex.keySet().removeIf(x -> var2.stream().noneMatch(y -> ((Player) y).getUUID().equals(x)));
            for (Donkey var10 : (java.lang.Iterable<Donkey>) (var2)) {
                mx.addon.math.CooldownTimer var5 = (mx.addon.math.CooldownTimer) this.ex.get(var10.getUUID());
                short var6 = 305;
                String var7;
                Color var8;
                if (var5 != null && !var5.d(305.0)) {
                    var7 = 305L - var5.b() / 1000L + "s";
                    var8 = Color.WHITE;
                } else {
                    this.ex.put(var10.getUUID(), null);
                    var7 = (String) "ready";
                    var8 = Color.green;
                }
                mx.addon.render.WorldRenderHelper.Di(var7, var10.position().add(0.0, 1.5, 0.0), var8);
            }
        }
    }

    public boolean fT(Donkey entity) {
        return !this.ex.containsKey(entity.getUUID()) ? false : this.ex.get(entity.getUUID()) != null && !((mx.addon.math.CooldownTimer) this.ex.get(entity.getUUID())).d(305.0);
    }

    private static native Object fY(char var0);
}
