/*
 * [去混淆] 原类: a.a.a.b.a.a.f.w
 * [去混淆] 新类: mx.addon.module.Shader
 * [去混淆] 真实模块名: Shader
 * [去混淆] 角色: Render 分类模块类（真实模块名: Shader）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import mx.addon.accessor.GameRendererAccessor;
import java.awt.Color;
import java.util.Objects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.util.Mth;
import com.mojang.blaze3d.vertex.PoseStack;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Shader extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting lY;

    private final mx.addon.setting.BooleanSetting ambients;

    private final mx.addon.setting.BooleanSetting self;

    private final mx.addon.setting.EnumSetting page = this.bB(new mx.addon.setting.EnumSetting((String) "Page", ShaderPage.aQ));

    public final mx.addon.setting.DoubleSetting HU;

    private final mx.addon.setting.BooleanSetting items;

    public final mx.addon.setting.ColorSetting iq;

    public final mx.addon.setting.DoubleSetting HZ;

    public static Shader HT;

    private final mx.addon.setting.BooleanSetting monsters;

    public final mx.addon.setting.DoubleSetting HV;

    public final mx.addon.setting.ColorSetting Ia;

    public final mx.addon.setting.ColorSetting Ic;

    public final mx.addon.setting.DoubleSetting maxRange;

    public final mx.addon.setting.DoubleSetting HW;

    private final mx.addon.setting.BooleanSetting crystals;

    public final mx.addon.setting.ColorSetting Ib;

    private final mx.addon.setting.BooleanSetting creatures;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", mx.addon.manager.ShaderStyle.aU, () -> this.page.al() == ShaderPage.aQ));

    public final mx.addon.setting.ColorSetting Id;

    private final mx.addon.setting.BooleanSetting others;

    public final mx.addon.setting.DoubleSetting ad = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 4.0, 0.0, 20.0, 0.1, () -> this.page.al() == ShaderPage.aQ));

    private final mx.addon.setting.BooleanSetting hands;

    private final mx.addon.setting.BooleanSetting players;

    public final mx.addon.setting.DoubleSetting HY;

    private final mx.addon.setting.BooleanSetting friends;

    public final mx.addon.setting.DoubleSetting lF;

    public static boolean $skidonion$184761335;

    static {
        NativeLoader.___(283, Shader.class);
        NativeRegistration.___283_00(Shader.class);
    }

    @Override
    public String ak() {
        return ((mx.addon.manager.ShaderStyle) this.j.al()).name();
    }

    public boolean yL(Entity entity) {
        if (entity == null) {
            return false;
        } else if (Bh.player == null) {
            return false;
        } else if (Mth.sqrt((float) Bh.player.distanceToSqr(entity.position())) > this.maxRange.O()) {
            return false;
        } else {
            Objects.requireNonNull(entity);
            switch(entity) {
                case Player var4:
                    if (entity == Bh.player) {
                        return this.self.u();
                    } else {
                        if (MxAddon.p.au(var4)) {
                            return this.friends.u();
                        }
                        return this.players.u();
                    }
                case EndCrystal var5:
                    return this.crystals.u();
                case ItemEntity var6:
                    return this.items.u();
                default:
                    return switch(mx.addon.module.EntityCategorySwitchMap.a[entity.getType().getCategory().ordinal()]) {
                        case 1, 2 ->
                            this.creatures.u();
                        case 3 ->
                            this.monsters.u();
                        case 4, 5 ->
                            this.ambients.u();
                        default ->
                            this.others.u();
                    };
            }
        }
    }

    @Override
    public void v() {
        MxAddon.t.pQ();
    }

    @Override
    public void M(PoseStack matrixStack) {
        if (this.hands.u()) {
            MxAddon.t.pJ(() -> ((GameRendererAccessor) Bh.gameRenderer).IRenderHand(Bh.gameRenderer.getMainCamera(), Bh.getTimer().getGameTimeDeltaPartialTick(true), matrixStack.last().pose()), (mx.addon.manager.ShaderStyle) this.j.al());
        }
    }

    @Override
    public void bs() {
        MxAddon.t.pQ();
    }

    public Shader() {
        super((String) "Shader", mx.addon.module.Category.Render);
        this.iq = this.by(new mx.addon.setting.ColorSetting((String) "Color", () -> this.page.al() == ShaderPage.aQ));
        this.HU = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxSample", 10.0, 0.0, 20.0, () -> this.page.al() == ShaderPage.aQ));
        this.HV = this.bz(new mx.addon.setting.DoubleSetting((String) "Divider", 150.0, 0.0, 300.0, () -> this.page.al() == ShaderPage.aQ));
        this.lY = this.bz(new mx.addon.setting.DoubleSetting((String) "Radius", 2.0, 0.0, 6.0, () -> this.page.al() == ShaderPage.aQ));
        this.HW = this.bz(new mx.addon.setting.DoubleSetting((String) "Smoothness", 1.0, 0.0, 1.0, 0.01, () -> this.page.al() == ShaderPage.aQ));
        this.lF = this.bz(new mx.addon.setting.DoubleSetting((String) "GlowAlpha", 255, 0, 255, () -> this.page.al() == ShaderPage.aQ));
        this.maxRange = this.bz(new mx.addon.setting.DoubleSetting((String) "MaxRange", 64, 16, 512, () -> this.page.al() == ShaderPage.aR));
        this.HY = this.bz(new mx.addon.setting.DoubleSetting((String) "Step", 0.5, 0.0, 4.0, 0.01F, () -> this.page.al() == ShaderPage.aS));
        this.HZ = this.bz(new mx.addon.setting.DoubleSetting((String) "Octaves", 10, 5, 30, () -> this.page.al() == ShaderPage.aS));
        this.Ia = this.by(new mx.addon.setting.ColorSetting((String) "Color1", new Color(255, 255, 255), () -> this.page.al() == ShaderPage.aS));
        this.Ib = this.by(new mx.addon.setting.ColorSetting((String) "Color2", new Color(255, 255, 255), () -> this.page.al() == ShaderPage.aS));
        this.Ic = this.by(new mx.addon.setting.ColorSetting((String) "Color3", new Color(255, 255, 255), () -> this.page.al() == ShaderPage.aS));
        this.Id = this.by(new mx.addon.setting.ColorSetting((String) "Color4", new Color(255, 255, 255), () -> this.page.al() == ShaderPage.aS));
        this.hands = this.bA(new mx.addon.setting.BooleanSetting((String) "Hands", true, () -> this.page.al() == ShaderPage.aR));
        this.self = this.bA(new mx.addon.setting.BooleanSetting((String) "Self", true, () -> this.page.al() == ShaderPage.aR));
        this.players = this.bA(new mx.addon.setting.BooleanSetting((String) "Players", true, () -> this.page.al() == ShaderPage.aR));
        this.friends = this.bA(new mx.addon.setting.BooleanSetting((String) "Friends", true, () -> this.page.al() == ShaderPage.aR));
        this.crystals = this.bA(new mx.addon.setting.BooleanSetting((String) "Crystals", true, () -> this.page.al() == ShaderPage.aR));
        this.creatures = this.bA(new mx.addon.setting.BooleanSetting((String) "Creatures", false, () -> this.page.al() == ShaderPage.aR));
        this.monsters = this.bA(new mx.addon.setting.BooleanSetting((String) "Monsters", false, () -> this.page.al() == ShaderPage.aR));
        this.ambients = this.bA(new mx.addon.setting.BooleanSetting((String) "Ambients", false, () -> this.page.al() == ShaderPage.aR));
        this.items = this.bA(new mx.addon.setting.BooleanSetting((String) "Items", true, () -> this.page.al() == ShaderPage.aR));
        this.others = this.bA(new mx.addon.setting.BooleanSetting((String) "Others", false, () -> this.page.al() == ShaderPage.aR));
        this.aU((String) "着色器");
        HT = this;
    }

    private static native Object yN(char var0);
}
