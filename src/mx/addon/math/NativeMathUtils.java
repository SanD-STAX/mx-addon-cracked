/*
 * [去混淆] 原类: a.a.a.a.b.a.f
 * [去混淆] 新类: mx.addon.math.NativeMathUtils
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.math;

import mx.addon.module.CriticalsMode;
import mx.addon.module.Criticals;
import mx.addon.module.AntiCheat;
import mx.addon.module.ClientSetting;
import mx.addon.MxAddon;
import it.unimi.dsi.fastutil.objects.Object2IntArrayMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import net.minecraft.world.damagesource.CombatRules;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.resources.ResourceKey;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.Holder;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.phys.HitResult.Type;
import net.minecraft.world.level.levelgen.Heightmap.Types;
import net.minecraft.world.level.ClipContext.Fluid;
import net.minecraft.world.level.ClipContext.Block;
import org.apache.commons.lang3.mutable.MutableInt;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeMathUtils {

    public static RaycastFactory a;

    private static float k(LivingEntity attacker, LivingEntity target, ItemStack weapon, DamageSource damageSource, float damage) {
        Object2IntOpenHashMap var5 = new Object2IntOpenHashMap();
        G(weapon, var5);
        float var6 = 0.0F;
        int var7 = z(var5, Enchantments.SHARPNESS);
        if (var7 > 0) {
            var6 += 1.0F + 0.5F * (var7 - 1);
        }
        int var8;
        if ((var8 = z(var5, Enchantments.BANE_OF_ARTHROPODS)) > 0 && target.getType().is(EntityTypeTags.SENSITIVE_TO_BANE_OF_ARTHROPODS)) {
            var6 += 2.5F * var8;
        }
        int var9;
        if ((var9 = z(var5, Enchantments.IMPALING)) > 0 && target.getType().is(EntityTypeTags.SENSITIVE_TO_IMPALING)) {
            var6 += 2.5F * var9;
        }
        int var10;
        if ((var10 = z(var5, Enchantments.SMITE)) > 0 && target.getType().is(EntityTypeTags.SENSITIVE_TO_SMITE)) {
            var6 += 2.5F * var10;
        }
        if (attacker instanceof Player var11) {
            float var12 = var11.getAttackStrengthScale(0.5F);
            damage *= 0.2F + var12 * var12 * 0.8F;
            var6 *= var12;
            Item var13 = weapon.getItem();
            float var14;
            if (var13 instanceof MaceItem && (var14 = var13.getAttackDamageBonus(target, damage, damageSource)) > 0.0F) {
                int var15 = y(weapon, Enchantments.DENSITY);
                if (var15 > 0) {
                    var14 += 0.5F * attacker.fallDistance;
                }
                damage += var14;
            }
            if (var12 > 0.9F && (attacker.fallDistance > 0.0F || attacker == mx.addon.render.MinecraftHolder.Bh.player && Criticals.Mt.bb() && !Criticals.Mt.j.aq(CriticalsMode.oL) && (mx.addon.render.MinecraftHolder.Bh.player.onGround() || !Criticals.Mt.bI.u())) && (!attacker.onGround() || attacker == mx.addon.render.MinecraftHolder.Bh.player && Criticals.Mt.bb() && !Criticals.Mt.j.aq(CriticalsMode.oL)) && !attacker.onClimbable() && !attacker.isInWater() && !attacker.hasEffect(MobEffects.BLINDNESS) && !attacker.isPassenger()) {
                damage *= 1.5F;
            }
        }
        return damage + var6;
    }

    public static RaycastFactory h(BlockPos overridePos, BlockState overrideState) {
        return (context, blockPos) -> {
            BlockPos pos = (BlockPos) blockPos;
            LineSegment segment = (LineSegment) context;
            BlockState var4;
            if (pos.equals(overridePos)) {
                var4 = overrideState;
            } else {
                var4 = mx.addon.render.MinecraftHolder.Bh.level.getBlockState(pos);
                if (var4.getBlock().getExplosionResistance() < 600.0F) {
                    return null;
                }
            }
            return var4.getCollisionShape(mx.addon.render.MinecraftHolder.Bh.level, pos).clip(segment.X(), segment.Y(), pos);
        };
    }

    public static float j(LivingEntity attacker, LivingEntity target, ItemStack weapon) {
        AttributeInstance var3 = attacker.getAttribute(Attributes.ATTACK_DAMAGE);
        AttributeInstance var4 = new AttributeInstance(Attributes.ATTACK_DAMAGE, o -> {
        });
        var4.setBaseValue(var3.getBaseValue());
        for (AttributeModifier var6 : var3.getModifiers()) {
            var4.addTransientModifier(var6);
        }
        var4.removeModifier(Item.BASE_ATTACK_DAMAGE_ID);
        ItemAttributeModifiers var10 = (ItemAttributeModifiers) weapon.get(DataComponents.ATTRIBUTE_MODIFIERS);
        if (var10 != null) {
            var10.forEach(EquipmentSlot.MAINHAND, (entry, modifier) -> {
                if (entry == Attributes.ATTACK_DAMAGE) {
                    var4.addOrUpdateTransientModifier(modifier);
                }
            });
        }
        float var11 = (float) var4.getValue();
        DamageSource var8;
        if (attacker instanceof Player var7) {
            var8 = mx.addon.render.MinecraftHolder.Bh.level.damageSources().playerAttack(var7);
        } else {
            var8 = mx.addon.render.MinecraftHolder.Bh.level.damageSources().mobAttack(attacker);
        }
        float var9 = k(attacker, target, weapon, var8, var11);
        return o(var9, target, var8);
    }

    public static float d(LivingEntity target, LivingEntity predict, Vec3 anchor) {
        return e(target, predict, anchor, 10.0F, BlockPos.containing(anchor), Blocks.AIR.defaultBlockState());
    }

    public static native float g(LivingEntity target, LivingEntity predict, Vec3 explosionPos, float power);

    private static float u(LivingEntity player, float damage) {
        MobEffectInstance var2 = player.getEffect(MobEffects.DAMAGE_RESISTANCE);
        if (var2 != null) {
            int var3 = var2.getAmplifier() + 1;
            damage *= 1.0F - var3 * 0.2F;
        } else if (player instanceof Player var4 && MxAddon.g.iy(var4) > 0L) {
            damage *= 0.2F;
        }
        return Math.max(damage, 0.0F);
    }

    public static int y(ItemStack itemStack, ResourceKey enchantment) {
        if (itemStack.isEmpty()) {
            return 0;
        } else {
            Object2IntArrayMap var2 = new Object2IntArrayMap();
            G(itemStack, var2);
            return z(var2, enchantment);
        }
    }

    public static int t(ItemStack stack) {
        int var1 = EnchantmentHelper.getItemEnchantmentLevel((Holder) mx.addon.render.MinecraftHolder.Bh.level.registryAccess().registryOrThrow(Enchantments.BLAST_PROTECTION.registryKey()).getHolder(Enchantments.BLAST_PROTECTION).get(), stack);
        int var2 = EnchantmentHelper.getItemEnchantmentLevel((Holder) mx.addon.render.MinecraftHolder.Bh.level.registryAccess().registryOrThrow(Enchantments.PROTECTION.registryKey()).getHolder(Enchantments.PROTECTION).get(), stack);
        return var1 * 2 + var2;
    }

    private static float r(LivingEntity player, float damage, DamageSource source) {
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) {
            return damage;
        } else {
            int var3 = 0;
            for (ItemStack var5 : player.getArmorAndBodyArmorSlots()) {
                Object2IntOpenHashMap var6 = new Object2IntOpenHashMap();
                G(var5, var6);
                int var7 = z(var6, Enchantments.PROTECTION);
                if (var7 > 0) {
                    var3 += var7;
                }
                int var8;
                if ((var8 = z(var6, Enchantments.FIRE_PROTECTION)) > 0 && source.is(DamageTypeTags.IS_FIRE)) {
                    var3 += 2 * var8;
                }
                int var9;
                if ((var9 = z(var6, Enchantments.BLAST_PROTECTION)) > 0 && source.is(DamageTypeTags.IS_EXPLOSION)) {
                    var3 += 2 * var9;
                }
                int var10;
                if ((var10 = z(var6, Enchantments.PROJECTILE_PROTECTION)) > 0 && source.is(DamageTypeTags.IS_PROJECTILE)) {
                    var3 += 2 * var10;
                }
                int var11;
                if ((var11 = z(var6, Enchantments.FEATHER_FALLING)) > 0 && source.is(DamageTypeTags.IS_FALL)) {
                    var3 += 3 * var11;
                }
            }
            return CombatRules.getDamageAfterMagicAbsorb(damage, var3);
        }
    }

    public static double D(BlockPos blockPos) {
        return E(blockPos.getX(), blockPos.getY(), blockPos.getZ());
    }

    private static float v(Vec3 source, AABB box, RaycastFactory raycastFactory) {
        if (ClientSetting.Xp.optimizedCalc.u()) {
            int var3 = 0;
            int var4 = 0;
            for (int var5 = 0; var5 <= 1; var5++) {
                for (int var6 = 0; var6 <= 1; var6++) {
                    for (int var7 = 0; var7 <= 1; var7++) {
                        double var8 = Mth.lerp(var5, box.minX, box.maxX);
                        Vec3 var10 = new Vec3(var8, Mth.lerp(var6, box.minY, box.maxY), Mth.lerp(var7, box.minZ, box.maxZ));
                        if (w(var10, source, mx.addon.support.CombatTargetUtils.Ot) == Type.MISS) {
                            var3++;
                        }
                        var4++;
                    }
                }
            }
            return (float) var3 / var4;
        } else {
            double var11 = box.maxX - box.minX;
            double var13 = box.maxY - box.minY;
            double var15 = box.maxZ - box.minZ;
            double var17 = 1.0 / (var11 * 2.0 + 1.0);
            double var19 = 1.0 / (var13 * 2.0 + 1.0);
            double var21 = 1.0 / (var15 * 2.0 + 1.0);
            if (var17 > 0.0 && var19 > 0.0 && var21 > 0.0) {
                int var23 = 0;
                int var24 = 0;
                double var25 = (1.0 - Math.floor(1.0 / var17) * var17) * 0.5;
                double var27 = (1.0 - Math.floor(1.0 / var21) * var21) * 0.5;
                var17 *= var11;
                var19 *= var13;
                var21 *= var15;
                double var29 = box.minX + var25;
                double var31 = box.minY;
                double var33 = box.minZ + var27;
                double var35 = box.maxX + var25;
                double var37 = box.maxY;
                double var39 = box.maxZ + var27;
                for (double var41 = var29; var41 <= var35; var41 += var17) {
                    for (double var43 = var31; var43 <= var37; var43 += var19) {
                        for (double var45 = var33; var45 <= var39; var45 += var21) {
                            Vec3 var47 = new Vec3(var41, var43, var45);
                            if (x(new LineSegment(var47, source), raycastFactory) == null) {
                                var23++;
                            }
                            var24++;
                        }
                    }
                }
                return (float) var23 / var24;
            } else {
                return 0.0F;
            }
        }
    }

    public static float e(LivingEntity target, LivingEntity predict, Vec3 explosionPos, float power, BlockPos overridePos, BlockState overrideState) {
        return f(target, predict, explosionPos, power, h(overridePos, overrideState));
    }

    private static float q(LivingEntity entity) {
        mx.addon.manager.HudAnchor var1;
        return entity instanceof Player && (var1 = (mx.addon.manager.HudAnchor) MxAddon.g.ht.get((Player) entity)) != null ? var1.U() : (float) Math.floor(entity.getAttributeValue(Attributes.ARMOR));
    }

    public static Type w(Vec3 start, Vec3 end, boolean ignoreTerrain) {
        return (Type) BlockGetter.traverseBlocks(start, end, null, (innerContext, blockPos) -> {
            BlockState var5 = mx.addon.render.MinecraftHolder.Bh.level.getBlockState(blockPos);
            if (var5.getBlock().getExplosionResistance() < 600.0F && ignoreTerrain) {
                return null;
            } else {
                BlockHitResult var6 = var5.getCollisionShape(mx.addon.render.MinecraftHolder.Bh.level, blockPos).clip(start, end, blockPos);
                return var6 == null ? null : var6.getType();
            }
        }, innerContext -> Type.MISS);
    }

    public static double p(LivingEntity entity) {
        mx.addon.manager.HudAnchor var1;
        return entity instanceof Player && (var1 = (mx.addon.manager.HudAnchor) MxAddon.g.ht.get((Player) entity)) != null ? var1.V() : entity.getAttributeValue(Attributes.ARMOR_TOUGHNESS);
    }

    static {
        NativeLoader.___(45, NativeMathUtils.class);
        NativeRegistration.___45_190(NativeMathUtils.class);
    }

    public static float o(float damage, LivingEntity entity, DamageSource damageSource) {
        if (damageSource.scalesWithDifficulty()) {
            switch(DifficultySwitchMap.a[mx.addon.render.MinecraftHolder.Bh.level.getDifficulty().ordinal()]) {
                case 1:
                    damage = Math.min(damage / 2.0F + 1.0F, damage);
                    break;
                case 2:
                    damage *= 1.5F;
            }
        }
        damage = CombatRules.getDamageAfterAbsorb(entity, damage, damageSource, q(entity), (float) p(entity));
        if (AntiCheat.Vv.resistanceReduction.u()) {
            damage = u(entity, damage);
        }
        damage = r(entity, damage, damageSource);
        return Math.max(damage, 0.0F);
    }

    public static GameType B(Player player) {
        if (player == null) {
            return null;
        } else {
            PlayerInfo var1 = mx.addon.render.MinecraftHolder.Bh.getConnection().getPlayerInfo(player.getUUID());
            return var1 == null ? null : var1.getGameMode();
        }
    }

    private static float m(LivingEntity entity, int surface) {
        int var2 = (int) (entity.getY() - surface + entity.fallDistance - 3.0);
        MobEffectInstance var3 = entity.getEffect(MobEffects.JUMP);
        if (var3 != null) {
            var2 -= var3.getAmplifier() + 1;
        }
        return o(var2, entity, mx.addon.render.MinecraftHolder.Bh.level.damageSources().fall());
    }

    public static float i(LivingEntity attacker, LivingEntity target) {
        float var2 = (float) attacker.getAttributeValue(Attributes.ATTACK_DAMAGE);
        DamageSource var4;
        if (attacker instanceof Player var3) {
            var4 = mx.addon.render.MinecraftHolder.Bh.level.damageSources().playerAttack(var3);
        } else {
            var4 = mx.addon.render.MinecraftHolder.Bh.level.damageSources().mobAttack(attacker);
        }
        MobEffectInstance var5 = attacker.getEffect(MobEffects.DAMAGE_BOOST);
        if (var5 != null) {
            var2 += 3.0F * (var5.getAmplifier() + 1);
        }
        float var6 = k(attacker, target, attacker.getWeaponItem(), var4, var2);
        return o(var6, target, var4);
    }

    public static double A(double x1, double y1, double z1, double x2, double y2, double z2) {
        return Math.sqrt(F(x1, y1, z1, x2, y2, z2));
    }

    public static native float c(LivingEntity target, Vec3 targetPos, AABB targetBox, Vec3 explosionPos, float power, RaycastFactory raycastFactory);

    public static float n(float damage, LivingEntity entity, DamageSource damageSource) {
        if (damageSource.scalesWithDifficulty()) {
            switch(DifficultySwitchMap.a[mx.addon.render.MinecraftHolder.Bh.level.getDifficulty().ordinal()]) {
                case 1:
                    damage = Math.min(damage / 2.0F + 1.0F, damage);
                    break;
                case 2:
                    damage *= 1.5F;
            }
        }
        damage = CombatRules.getDamageAfterAbsorb(entity, damage, damageSource, q(entity), (float) p(entity));
        if (AntiCheat.Vv.resistanceReduction.u() || entity == mx.addon.render.MinecraftHolder.Bh.player) {
            damage = u(entity, damage);
        }
        damage = CombatRules.getDamageAfterMagicAbsorb(damage, s(entity.getArmorSlots()));
        return Math.max(damage, 0.0F);
    }

    public static double E(double x, double y, double z) {
        return F(mx.addon.render.MinecraftHolder.Bh.player.getX(), mx.addon.render.MinecraftHolder.Bh.player.getY(), mx.addon.render.MinecraftHolder.Bh.player.getZ(), x, y, z);
    }

    public static double F(double x1, double y1, double z1, double x2, double y2, double z2) {
        double var12 = x1 - x2;
        double var14 = y1 - y2;
        double var16 = z1 - z2;
        return org.joml.Math.fma(var12, var12, org.joml.Math.fma(var14, var14, var16 * var16));
    }

    private static BlockHitResult O(LineSegment context, BlockPos blockPos) {
        BlockState var2 = mx.addon.render.MinecraftHolder.Bh.level.getBlockState(blockPos);
        if (var2.getBlock().getExplosionResistance() < 600.0F) {
            return null;
        }
        return var2.getCollisionShape(mx.addon.render.MinecraftHolder.Bh.level, blockPos).clip(context.X(), context.Y(), blockPos);
    }

    private static native float f(LivingEntity target, LivingEntity predict, Vec3 explosionPos, float power, RaycastFactory raycastFactory);

    public static BlockHitResult x(LineSegment context, RaycastFactory raycastFactory) {
        return (BlockHitResult) BlockGetter.traverseBlocks(context.X(), context.Y(), context, raycastFactory, ctx -> null);
    }

    public static float l(LivingEntity entity) {
        if (entity instanceof Player var1 && var1.getAbilities().flying) {
            return 0.0F;
        } else if (!entity.hasEffect(MobEffects.SLOW_FALLING) && !entity.hasEffect(MobEffects.LEVITATION)) {
            int var3 = mx.addon.render.MinecraftHolder.Bh.level.getChunkAt(entity.blockPosition()).getOrCreateHeightmapUnprimed(Types.MOTION_BLOCKING).getFirstAvailable(entity.getBlockX() & 15, entity.getBlockZ() & 15);
            if (entity.getBlockY() >= var3) {
                return m(entity, var3);
            } else {
                BlockHitResult var2 = mx.addon.render.MinecraftHolder.Bh.level.clip(new ClipContext(entity.position(), new Vec3(entity.getX(), mx.addon.render.MinecraftHolder.Bh.level.getMinBuildHeight(), entity.getZ()), Block.COLLIDER, Fluid.WATER, entity));
                return var2.getType() == Type.MISS ? 0.0F : m(entity, var2.getBlockPos().getY());
            }
        } else {
            return 0.0F;
        }
    }

    public static void G(ItemStack itemStack, Object2IntMap enchantments) {
        enchantments.clear();
        if (!itemStack.isEmpty()) {
            for (Entry var4 : itemStack.getItem() == Items.ENCHANTED_BOOK ? ((ItemEnchantments) itemStack.get(DataComponents.STORED_ENCHANTMENTS)).entrySet() : itemStack.getEnchantments().entrySet()) {
                enchantments.put((Holder) var4.getKey(), var4.getIntValue());
            }
        }
    }

    public static double C(Entity entity) {
        return E(entity.getX(), entity.getY(), entity.getZ());
    }

    public static native float a(BlockPos pos, LivingEntity entity);

    public static int s(Iterable equipment) {
        MutableInt var1 = new MutableInt();
        equipment.forEach(i -> var1.add(t((ItemStack) i)));
        return var1.intValue();
    }

    public static native float b(Vec3 pos, LivingEntity entity);

    public static int z(Object2IntMap itemEnchantments, ResourceKey enchantment) {
        ObjectIterator var2 = Object2IntMaps.fastIterable(itemEnchantments).iterator();
        while (var2.hasNext()) {
            Entry var3 = (Entry) var2.next();
            if (((Holder) var3.getKey()).is(enchantment)) {
                return var3.getIntValue();
            }
        }
        return 0;
    }
}
