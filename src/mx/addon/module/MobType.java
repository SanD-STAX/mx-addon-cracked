/*
 * [去混淆] 原类: a.a.a.b.a.a.f.g
 * [去混淆] 新类: mx.addon.module.MobType
 * [去混淆] 运行语义名: MobType（module；依据: 84-entry mob registry enum with string ids (pig/cow/zombie/...)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum MobType {
    pig("pig"),
    cow("cow"),
    sheep("sheep"),
    chicken("chicken"),
    rabbit("rabbit"),
    horse("horse"),
    donkey("donkey"),
    mule("mule"),
    skeleton_horse("skeleton_horse"),
    zombie_horse("zombie_horse"),
    llama("llama"),
    trader_llama("trader_llama"),
    cat("cat"),
    ocelot("ocelot"),
    wolf("wolf"),
    fox("fox"),
    parrot("parrot"),
    panda("panda"),
    polar_bear("polar_bear"),
    turtle("turtle"),
    dolphin("dolphin"),
    axolotl("axolotl"),
    goat("goat"),
    camel("camel"),
    frog("frog"),
    tadpole("tadpole"),
    sniffer("sniffer"),
    armadillo("armadillo"),
    bee("bee"),
    bat("bat"),
    allay("allay"),
    mooshroom("mooshroom"),
    squid("squid"),
    glow_squid("glow_squid"),
    cod("cod"),
    salmon("salmon"),
    tropical_fish("tropical_fish"),
    pufferfish("pufferfish"),
    villager("villager"),
    wandering_trader("wandering_trader"),
    iron_golem("iron_golem"),
    snow_golem("snow_golem"),
    ender_dragon("ender_dragon"),
    wither("wither"),
    giant("giant"),
    illusioner("illusioner"),
    strider("strider"),
    piglin("piglin"),
    piglin_brute("piglin_brute"),
    zombified_piglin("zombified_piglin"),
    hoglin("hoglin"),
    zoglin("zoglin"),
    ghast("ghast"),
    blaze("blaze"),
    wither_skeleton("wither_skeleton"),
    magma_cube("magma_cube"),
    zombie("zombie"),
    zombie_villager("zombie_villager"),
    husk("husk"),
    drowned("drowned"),
    skeleton("skeleton"),
    stray("stray"),
    bogged("bogged"),
    creeper("creeper"),
    spider("spider"),
    cave_spider("cave_spider"),
    enderman("enderman"),
    endermite("endermite"),
    slime("slime"),
    silverfish("silverfish"),
    witch("witch"),
    phantom("phantom"),
    warden("warden"),
    breeze("breeze"),
    guardian("guardian"),
    elder_guardian("elder_guardian"),
    pillager("pillager"),
    vindicator("vindicator"),
    evoker("evoker"),
    ravager("ravager"),
    vex("vex"),
    shulker("shulker"),
    sniff("sniffer"),
    snif("sniffer")
;

    public final String cZ;

    private static MobType[] da;

    public static boolean $skidonion$1559947213;

    static {
        NativeLoader.___(84, MobType.class);
        NativeRegistration.___84_00(MobType.class);
    }

    private MobType(String id) {
        this.cZ = id;
    }

    public static MobType F(String id) {
        for (MobType var4 : values()) {
            if (var4.cZ.equalsIgnoreCase(id)) {
                return var4;
            }
        }
        return pig;
    }

    private static native Object H(char var0);
}
