/*
 * [去混淆] 原类: a.a.a.a.b.b.h
 * [去混淆] 新类: mx.addon.render.CustomBakedModel
 * [去混淆] 运行语义名: CustomBakedModel（render；依据: implements BakedModel with custom quad list and particle sprite）
 * [去混淆] 角色: RenderHelper helper
 */
package mx.addon.render;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.util.RandomSource;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import org.jetbrains.annotations.Nullable;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class CustomBakedModel implements BakedModel {

    private BakedModel a;

    private final List b = new ArrayList();

    public List getQuads(@Nullable BlockState state, @Nullable Direction face, RandomSource random) {
        if (face != null) {
            return (List) (this.b(face) ? this.a.getQuads(state, face, random) : ImmutableList.of());
        } else {
            this.b.clear();
            for (BakedQuad var6 : this.a.getQuads(state, null, random)) {
                if (this.b(var6.getDirection())) {
                    this.b.add(var6);
                }
            }
            return this.b;
        }
    }

    public TextureAtlasSprite getParticleIcon() {
        return this.a.getParticleIcon();
    }

    public ItemOverrides getOverrides() {
        return this.a.getOverrides();
    }

    public boolean useAmbientOcclusion() {
        return this.a.useAmbientOcclusion();
    }

    public boolean usesBlockLight() {
        return this.a.usesBlockLight();
    }

    static {
        NativeLoader.___(155, CustomBakedModel.class);
        NativeRegistration.___155_50(CustomBakedModel.class);
    }

    public ItemTransforms getTransforms() {
        return this.a.getTransforms();
    }

    public boolean isGui3d() {
        return this.a.isGui3d();
    }

    public boolean isCustomRenderer() {
        return this.a.isCustomRenderer();
    }

    public void a(BakedModel model) {
        this.a = model;
    }

    private boolean b(Direction direction) {
        return direction == Direction.SOUTH;
    }
}
