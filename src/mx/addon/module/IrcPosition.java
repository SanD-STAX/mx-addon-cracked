/*
 * [去混淆] 原类: a.a.a.b.a.a.i.p
 * [去混淆] 新类: mx.addon.module.IrcPosition
 * [去混淆] 运行语义名: IrcPosition（module；依据: x/y/z JsonObject codec + Vec3 conversion）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import com.google.gson.JsonObject;
import net.minecraft.world.phys.Vec3;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class IrcPosition {

    public double b;

    public double c;

    public double a;

    public static boolean $skidonion$1543449862;

    public static IrcPosition b(JsonObject obj) {
        return new IrcPosition(obj.get((String) "x").getAsDouble(), obj.get((String) "y").getAsDouble(), obj.get((String) "z").getAsDouble());
    }

    public JsonObject c() {
        JsonObject var1 = new JsonObject();
        var1.addProperty((String) "x", this.a);
        var1.addProperty((String) "y", this.b);
        var1.addProperty((String) "z", this.c);
        return var1;
    }

    public Vec3 a() {
        return new Vec3(this.a, this.b, this.c);
    }

    public IrcPosition(double x, double y, double z) {
        this.a = x;
        this.b = y;
        this.c = z;
    }

    static {
        NativeLoader.___(158, IrcPosition.class);
        NativeRegistration.___158_40(IrcPosition.class);
    }

    private static native Object d(char var0);
}
