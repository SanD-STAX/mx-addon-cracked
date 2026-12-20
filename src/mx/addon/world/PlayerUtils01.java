/*
 * [去混淆] 原类: a.a.a.a.b.j.a
 * [去混淆] 新类: mx.addon.world.PlayerUtils01
 * [去混淆] 角色: PlayerUtils helper
 */
package mx.addon.world;

import mx.addon.math.MovementPredictor;
import com.mojang.authlib.GameProfile;
import mx.addon.accessor.LivingEntityAccessor;
import java.util.ArrayList;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;

public class PlayerUtils01 extends Player {

    private final boolean a;

    public boolean onGround() {
        return this.a;
    }

    public boolean isSpectator() {
        return false;
    }

    public PlayerUtils01(Player player) {
        this(player, false, 0.0, 0, 0, false, false, false, false);
    }

    public PlayerUtils01(Player player, boolean effect) {
        super(mx.addon.render.MinecraftHolder.Bh.level, player.blockPosition(), player.getYRot(), new GameProfile(player.getGameProfile().getId(), player.getGameProfile().getName()));
        this.copyPosition(player);
        this.xo = player.xo;
        this.zo = player.zo;
        this.yo = player.yo;
        this.yBodyRot = player.yBodyRot;
        this.yHeadRot = player.yHeadRot;
        this.attackAnim = player.attackAnim;
        this.swingTime = player.swingTime;
        this.walkAnimation.setSpeed(player.walkAnimation.speed());
        this.walkAnimation.position = player.walkAnimation.position();
        ((LivingEntityAccessor) this).setLeaningPitch(((LivingEntityAccessor) player).getLeaningPitch());
        ((LivingEntityAccessor) this).setLastLeaningPitch(((LivingEntityAccessor) player).getLeaningPitch());
        this.wasTouchingWater = player.isInWater();
        this.setShiftKeyDown(player.isShiftKeyDown());
        this.setPose(player.getPose());
        this.setSharedFlag(7, player.isFallFlying());
        this.a = player.onGround();
        this.setOnGround(this.a);
        this.setDeltaMovement(player.getDeltaMovement());
        this.getInventory().replaceWith(player.getInventory());
        if (effect) {
            for (MobEffectInstance var4 : (java.lang.Iterable<MobEffectInstance>) (new ArrayList(player.getActiveEffects()))) {
                this.addEffect(var4);
            }
        }
        this.internalSetAbsorptionAmount(player.getAbsorptionAmount());
        this.setHealth(player.getHealth());
        this.setBoundingBox(player.getBoundingBox());
    }

    public PlayerUtils01(Player player, boolean effect, double maxMotionY, int ticks, int simulation, boolean step, boolean doubleStep, boolean jump, boolean inBlockPause) {
        this(player, effect);
        if (ticks > 0) {
            this.setPos(MovementPredictor.ln(player, maxMotionY, ticks, simulation, step, doubleStep, jump, inBlockPause));
        }
    }

    public boolean isCreative() {
        return false;
    }
}
