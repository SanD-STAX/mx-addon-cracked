/*
 * [去混淆] 原类: a.a.a.b.a.a.b.P
 * [去混淆] 新类: mx.addon.module.FakePlayerEntity
 * [去混淆] 运行语义名: FakePlayerEntity（module；依据: extends RemotePlayer; constructed by FakePlayer module with custom GameProfile）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.render.MinecraftHolder;
import com.mojang.authlib.GameProfile;
import mx.addon.accessor.LivingEntityAccessor;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.player.RemotePlayer;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FakePlayerEntity extends RemotePlayer {

   private final boolean a;
   public static boolean $skidonion$1169871045;

   public native boolean isSpectator();

   public native boolean isCreative();

   public native boolean onGround();

   public FakePlayerEntity(Player player, String name) {
      super(MinecraftHolder.Bh.level, new GameProfile(UUID.fromString((String)"66666666-6666-6666-6666-666666666666"), name));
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
      ((LivingEntityAccessor)this).setLeaningPitch(((LivingEntityAccessor)player).getLeaningPitch());
      ((LivingEntityAccessor)this).setLastLeaningPitch(((LivingEntityAccessor)player).getLeaningPitch());
      this.wasTouchingWater = player.isInWater();
      this.setShiftKeyDown(player.isShiftKeyDown());
      this.setPose(player.getPose());
      this.setSharedFlag(7, player.isFallFlying());
      this.a = player.onGround();
      this.setOnGround(this.a);
      this.getInventory().replaceWith(player.getInventory());
      this.internalSetAbsorptionAmount(player.getAbsorptionAmount());
      this.setHealth(player.getHealth());
      this.setBoundingBox(player.getBoundingBox());
   }

   static {
      NativeLoader.___(439, FakePlayerEntity.class);
      NativeRegistration.___439_40(FakePlayerEntity.class);
   }

   private static native Object a(char var0);
}
