/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.sd
 * [去混淆] 新类: mx.addon.mixin.PlayerRendererMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/renderer/entity/player/PlayerRenderer
 */
package mx.addon.mixin;

import mx.addon.render.ElytraRenderHelper;
import mx.addon.module.ModelSwap;
import mx.addon.module.IRC;
import mx.addon.MxAddon;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.client.renderer.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ PlayerRenderer.class })
public abstract class PlayerRendererMixin {

    @Unique
    private final Map modelSwapEntities = new HashMap();

    @Unique
    private Level modelSwapWorld;

    @Redirect(method = { "Lnet/minecraft/client/renderer/entity/player/PlayerRenderer;setupRotations(Lnet/minecraft/client/player/AbstractClientPlayer;Lcom/mojang/blaze3d/vertex/PoseStack;FFFF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;getSwimAmount(F)F"), require = 1)
    private float addon$jiafeiUprightLeaningPitch(AbstractClientPlayer player, float tickDelta) {
        return ElytraRenderHelper.b(player) ? 0.0F : player.getSwimAmount(tickDelta);
    }

    @Redirect(method = { "Lnet/minecraft/client/renderer/entity/player/PlayerRenderer;setupRotations(Lnet/minecraft/client/player/AbstractClientPlayer;Lcom/mojang/blaze3d/vertex/PoseStack;FFFF)V" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/AbstractClientPlayer;isFallFlying()Z"), require = 1)
    private boolean addon$jiafeiUprightTransforms(AbstractClientPlayer player) {
        return !ElytraRenderHelper.b(player) && player.isFallFlying();
    }

    @Inject(method = { "Lnet/minecraft/client/renderer/entity/player/PlayerRenderer;render(Lnet/minecraft/client/player/AbstractClientPlayer;FFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V" }, at = { @At("HEAD") }, cancellable = true)
    private void renderModelSwap(AbstractClientPlayer player, float yaw, float tickDelta, PoseStack matrices, MultiBufferSource vertexConsumers, int light, CallbackInfo ci) {
        Minecraft var8 = Minecraft.getInstance();
        if (ModelSwap.up != null && ModelSwap.up.bb() && player != var8.player && MxAddon.p != null && MxAddon.q != null) {
            Level var9 = player.level();
            if (this.modelSwapWorld != var9) {
                this.modelSwapWorld = var9;
                this.modelSwapEntities.clear();
            }
            String var10 = player.getGameProfile().getName();
            String var11;
            if (MxAddon.p.at(var10)) {
                var11 = ModelSwap.up.uq.ab();
            } else if (MxAddon.q.L(var10)) {
                var11 = ModelSwap.up.ur.ab();
            } else {
                var11 = ModelSwap.up.normalModel.ab();
            }
            if (var11 != null && !var11.trim().isEmpty() && !var11.trim().equalsIgnoreCase("player")) {
                Entity var12 = this.getReplacement(var9, var11);
                if (var12 != null) {
                    copyPlayerPose(player, var12);
                    renderReplacement(var8, var12, yaw, tickDelta, matrices, vertexConsumers, light);
                    ci.cancel();
                }
            }
        }
    }

    @ModifyVariable(method = { "Lnet/minecraft/client/renderer/entity/player/PlayerRenderer;renderNameTag(Lnet/minecraft/client/player/AbstractClientPlayer;Lnet/minecraft/network/chat/Component;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;IF)V" }, at = @At("HEAD"), argsOnly = true, index = 2, require = 0)
    private Component mxUserLabel(Component text, AbstractClientPlayer player) {
        if (text == null || player == null) {
            return text;
        } else if (IRC.Rv == null) {
            return text;
        } else {
            String var3 = IRC.Rv.Gk(player.getName().getString());
            return (Component) (var3.isEmpty() ? text : Component.literal(var3).append(text));
        }
    }

    @Unique
    private Entity getReplacement(Level world, String modelId) {
        String var3 = modelId == null ? "pig" : modelId.trim().toLowerCase();
        if (var3.isEmpty()) {
            var3 = "pig";
        }
        if (var3.startsWith("minecraft:")) {
            var3 = var3.substring("minecraft:".length());
        }
        if ("sniff".equals(var3)) {
            var3 = "sniffer";
        }
        return (Entity) this.modelSwapEntities.computeIfAbsent(var3, key -> {
            try {
                EntityType var2 = (EntityType) BuiltInRegistries.ENTITY_TYPE.get(ResourceLocation.withDefaultNamespace((String) key));
                return var2 == null ? null : var2.create(world);
            } catch (Exception var3x) {
                return null;
            }
        });
    }

    @Unique
    private static void renderReplacement(Minecraft client, Entity entity, float yaw, float tickDelta, PoseStack matrices, MultiBufferSource vertexConsumers, int light) {
        EntityRenderer var7 = client.getEntityRenderDispatcher().getRenderer(entity);
        var7.render(entity, yaw, tickDelta, matrices, vertexConsumers, light);
    }

    @Unique
    private static void copyPlayerPose(AbstractClientPlayer player, Entity replacement) {
        replacement.xo = replacement.getX();
        replacement.yo = replacement.getY();
        replacement.zo = replacement.getZ();
        replacement.setPosRaw(player.getX(), player.getY(), player.getZ());
        replacement.tickCount = player.tickCount;
        replacement.setOnGround(player.onGround());
        replacement.setDeltaMovement(player.getDeltaMovement());
        if (replacement instanceof LivingEntity var2) {
            var2.yRotO = var2.getYRot();
            var2.xRotO = var2.getXRot();
            var2.yBodyRotO = var2.yBodyRot;
            var2.yHeadRotO = var2.yHeadRot;
            var2.setYRot(player.getYRot());
            var2.setXRot(player.getXRot());
            var2.yBodyRot = player.yBodyRot;
            var2.yHeadRot = player.yHeadRot;
            var2.setShiftKeyDown(player.isShiftKeyDown());
            var2.setSprinting(player.isSprinting());
            var2.fallDistance = player.fallDistance;
            var2.hurtTime = player.hurtTime;
            var2.deathTime = player.deathTime;
            var2.walkAnimation.setSpeed(player.walkAnimation.speed());
            var2.walkAnimation.position = player.walkAnimation.position();
            var2.swinging = player.swinging;
            var2.attackAnim = player.attackAnim;
            var2.swingTime = player.swingTime;
        }
    }
}
