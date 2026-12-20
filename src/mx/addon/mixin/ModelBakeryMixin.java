/*
 * [去混淆] 原类: dev.mx.addon.asm.mixins.oi
 * [去混淆] 新类: mx.addon.mixin.ModelBakeryMixin
 * [去混淆] 角色: Mixin；目标 net/minecraft/client/resources/model/ModelBakery
 */
package mx.addon.mixin;

import java.util.Map;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ ModelBakery.class })
public abstract class ModelBakeryMixin {

    @Final
    @Shadow
    private Map topLevelModels;

    @Shadow
    abstract UnbakedModel getModel(ResourceLocation var1);

    @Inject(method = { "Lnet/minecraft/client/resources/model/ModelBakery;<init>(Lnet/minecraft/client/color/block/BlockColors;Lnet/minecraft/util/profiling/ProfilerFiller;Ljava/util/Map;Ljava/util/Map;)V" }, at = { @At("TAIL") })
    private void addModels(CallbackInfo ci) {
        String[] var2 = new String[] { "wooden", "stone", "copper", "iron", "golden", "diamond", "netherite" };
        for (String var6 : var2) {
            this.register(var6 + "_spear");
            this.register(var6 + "_spear_in_hand");
        }
    }

    @Unique
    private void register(String name) {
        ModelResourceLocation var2 = new ModelResourceLocation(ResourceLocation.withDefaultNamespace(name), "inventory");
        ResourceLocation var3 = ResourceLocation.withDefaultNamespace("item/" + name);
        UnbakedModel var4 = this.getModel(var3);
        var4.resolveParents(this::getModel);
        this.topLevelModels.put(var2, var4);
    }
}
