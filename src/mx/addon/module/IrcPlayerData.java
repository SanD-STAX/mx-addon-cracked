/*
 * [去混淆] 原类: a.a.a.b.a.a.i.s
 * [去混淆] 新类: mx.addon.module.IrcPlayerData
 * [去混淆] 运行语义名: IrcPlayerData（module；依据: IRC tracked player: name/uuid/worldId/pos/health/timers）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class IrcPlayerData {

    public final mx.addon.math.CooldownTimer i;

    public final mx.addon.math.CooldownTimer j;

    public boolean h;

    public String a;

    public boolean g = false;

    public String b;

    public int c;

    public Vec3 d;

    public float f;

    public Vec3 e;

    public IrcPlayerData(String name, String uuid, int worldId, Vec3 pos, Vec3 prevPos, float health) {
        this.h = false;
        this.i = new mx.addon.math.CooldownTimer();
        this.j = new mx.addon.math.CooldownTimer();
        this.a = name;
        this.b = uuid;
        this.c = worldId;
        this.e = pos;
        this.f = health;
        this.d = prevPos;
    }

    static {
        NativeLoader.___(183, IrcPlayerData.class);
        NativeRegistration.___183_10(IrcPlayerData.class);
    }
}
