/*
 * [去混淆] 原类: a.a.a.b.a.a.f.n
 * [去混淆] 新类: mx.addon.module.ModelSwap
 * [去混淆] 真实模块名: ModelSwap
 * [去混淆] 角色: Render 分类模块类（真实模块名: ModelSwap）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ModelSwap extends mx.addon.module.Module {

    public final mx.addon.setting.StringSetting uq = this.bx(new mx.addon.setting.StringSetting((String) "FriendModel", (String) "pig").ah((String) "朋友模型"));

    public static ModelSwap up;

    public final mx.addon.setting.StringSetting normalModel;

    public final mx.addon.setting.StringSetting ur = this.bx(new mx.addon.setting.StringSetting((String) "EnemyModel", (String) "wolf").ah((String) "敌人模型"));

    public static boolean $skidonion$1395132932;

    public ModelSwap() {
        super((String) "ModelSwap", (String) "Swap player models. Friend/enemy based on friend list.", mx.addon.module.Category.Render);
        this.normalModel = this.bx(new mx.addon.setting.StringSetting((String) "NormalModel", (String) "player").ah((String) "普通模型"));
        this.aU((String) "模型替换");
        up = this;
    }

    static {
        NativeLoader.___(165, ModelSwap.class);
        NativeRegistration.___165_10(ModelSwap.class);
    }

    private static native Object a(char var0);
}
