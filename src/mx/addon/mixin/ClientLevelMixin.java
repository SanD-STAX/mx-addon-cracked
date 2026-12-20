/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.np
 * [去混淆] 新类: mx.addon.mixin.ClientLevelMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/multiplayer/ClientLevel
 */
package mx.addon.mixin;

import mx.addon.event.EntityTickEvent;
import mx.addon.event.EntityAddEvent;
import mx.addon.event.EntityRemoveEvent;
import mx.addon.event.EntityAddedEvent;
import mx.addon.module.NoRender;
import mx.addon.module.Ambience;
import mx.addon.MxAddon;
import java.awt.Color;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.storage.WritableLevelData;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.RegistryAccess;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity.RemovalReason;
import net.minecraft.client.renderer.DimensionSpecialEffects.OverworldEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ ClientLevel.class })
public abstract class ClientLevelMixin extends Level {

    @Unique
    private final DimensionSpecialEffects overworld = new OverworldEffects();

    protected ClientLevelMixin(WritableLevelData properties, ResourceKey registryRef, RegistryAccess registryManager, Holder dimensionEntry, Supplier profiler, boolean isClient, boolean debugWorld, long biomeAccess, int maxChainedNeighborUpdates) {
        super(properties, registryRef, registryManager, dimensionEntry, profiler, isClient, debugWorld, biomeAccess, maxChainedNeighborUpdates);
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;tickNonPassenger(Lnet/minecraft/world/entity/Entity;)V" }, at = { @At("HEAD") }, cancellable = true)
    public void onTickEntity(Entity entity, CallbackInfo ci) {
        EntityTickEvent var3 = EntityTickEvent.X(entity);
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;addEntity(Lnet/minecraft/world/entity/Entity;)V" }, at = { @At("HEAD") }, cancellable = true)
    public void onAddEntity(Entity entity, CallbackInfo ci) {
        EntityAddEvent var3 = EntityAddEvent.v(entity);
        MxAddon.e.b(var3);
        if (var3.q()) {
            ci.cancel();
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;removeEntity(ILnet/minecraft/world/entity/Entity$RemovalReason;)V" }, at = { @At("HEAD") })
    private void hookRemoveEntity(int entityId, RemovalReason removalReason, CallbackInfo ci) {
        Entity var4 = this.getEntity(entityId);
        if (var4 != null) {
            EntityRemoveEvent var5 = EntityRemoveEvent.a(var4, removalReason);
            MxAddon.e.b(var5);
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;addEntity(Lnet/minecraft/world/entity/Entity;)V" }, at = { @At("TAIL") })
    public void onAddEntityTail(Entity entity, CallbackInfo ci) {
        EntityAddedEvent var3 = EntityAddedEvent.a(entity);
        MxAddon.e.b(var3);
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;getSkyColor(Lnet/minecraft/world/phys/Vec3;F)Lnet/minecraft/world/phys/Vec3;" }, at = { @At("HEAD") }, cancellable = true)
    private void onGetSkyColor(Vec3 cameraPos, float tickDelta, CallbackInfoReturnable info) {
        if (Ambience.JC.bb() && Ambience.JC.skyColor.f) {
            Color var4 = Ambience.JC.skyColor.a();
            info.setReturnValue(new Vec3(var4.getRed() / 255.0, var4.getGreen() / 255.0, var4.getBlue() / 255.0));
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;getCloudColor(F)Lnet/minecraft/world/phys/Vec3;" }, at = { @At("HEAD") }, cancellable = true)
    private void hookGetCloudsColor(float tickDelta, CallbackInfoReturnable cir) {
        if (Ambience.JC.bb() && Ambience.JC.cloudColor.f) {
            Color var3 = Ambience.JC.cloudColor.a();
            cir.setReturnValue(new Vec3(var3.getRed() / 255.0, var3.getGreen() / 255.0, var3.getBlue() / 255.0));
        }
    }

    @Inject(method = { "Lnet/minecraft/client/multiplayer/ClientLevel;effects()Lnet/minecraft/client/renderer/DimensionSpecialEffects;" }, at = { @At("HEAD") }, cancellable = true)
    private void onGetSkyProperties(CallbackInfoReturnable info) {
        if (Ambience.JC.bb() && Ambience.JC.forceOverworld.u()) {
            info.setReturnValue(this.overworld);
        }
    }

    public float getRainLevel(float delta) {
        return NoRender.Nb.bb() && NoRender.Nb.weather.u() ? 0.0F : super.getRainLevel(delta);
    }

    public float getThunderLevel(float delta) {
        return NoRender.Nb.bb() && NoRender.Nb.weather.u() ? 0.0F : super.getThunderLevel(delta);
    }
}
