/*
 * [去混淆] 原类: a.a.a.b.a.h
 * [去混淆] 新类: mx.addon.module.Category
 * [去混淆] 角色: Category - 模块分类枚举基类
 * [重构] 常量顺序 = 实测 ordinal/values() 顺序：Combat..HUD
 * [重构] 各常量委托给原 ProGuard 抽出的兄弟实现类 *Category
 */
package mx.addon.module;

public enum Category {

    Combat { @Override public String j() { return new CombatCategory().j(); } },
    Misc { @Override public String j() { return new MiscCategory().j(); } },
    Render { @Override public String j() { return new RenderCategory().j(); } },
    Movement { @Override public String j() { return new MovementCategory().j(); } },
    Player { @Override public String j() { return new PlayerCategory().j(); } },
    Exploit { @Override public String j() { return new ExploitCategory().j(); } },
    Mace { @Override public String j() { return new MaceCategory().j(); } },
    Client { @Override public String j() { return new ClientCategory().j(); } },
    HUD { @Override public String j() { return new HudCategory().j(); } };

    private static Category[] eO;

    static Object eP;

    static {
        // [deobfuscated] recovered string pool (9 entries)
      eP = new Object[] { "Combat", "Misc", "Render", "Movement", "Player", "Exploit", "Mace", "Client", "HUD" };

    }

    public abstract String j();

    private static Object aa(char var0) {
        return ((Object[]) eP)[var0];
    }
}
