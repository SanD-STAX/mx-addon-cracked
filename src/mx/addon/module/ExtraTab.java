/*
 * [去混淆] 原类: a.a.a.b.a.a.b.N
 * [去混淆] 新类: mx.addon.module.ExtraTab
 * [去混淆] 真实模块名: ExtraTab
 * [去混淆] 角色: Misc 分类模块类（真实模块名: ExtraTab）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ExtraTab extends mx.addon.module.Module {

    public final mx.addon.setting.BooleanSetting pingMs;

    public final mx.addon.setting.DoubleSetting entryWidth;

    public final mx.addon.setting.DoubleSetting entryHeight;

    public final mx.addon.setting.DoubleSetting headScale;

    public static ExtraTab Tv;

    public final mx.addon.setting.DoubleSetting lh = this.bz(new mx.addon.setting.DoubleSetting((String) "Size", 200.0, 80.0, 1000.0, 1.0)).Z((String) "人数上限");

    public final mx.addon.setting.DoubleSetting columns = this.bz(new mx.addon.setting.DoubleSetting((String) "Columns", 20.0, 1.0, 100.0, 1.0)).Z((String) "最大列数");

    public final mx.addon.setting.BooleanSetting skinHead;

    public static boolean $skidonion$828438553;

    public ExtraTab() {
        super((String) "ExtraTab", mx.addon.module.Category.Misc);
        this.entryWidth = this.bz(new mx.addon.setting.DoubleSetting((String) "EntryWidth", 13.0, 4.0, 60.0, 1.0)).Z((String) "条目宽度");
        this.entryHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "EntryHeight", 9.0, 4.0, 40.0, 1.0)).Z((String) "条目高度");
        this.skinHead = this.bA(new mx.addon.setting.BooleanSetting((String) "SkinHead", true)).D((String) "皮肤头像");
        this.headScale = this.bz(new mx.addon.setting.DoubleSetting((String) "HeadScale", 1.0, 1.0, 3.0, 0.1, this.skinHead::u)).Z((String) "头像缩放");
        this.pingMs = this.bA(new mx.addon.setting.BooleanSetting((String) "PingMs", true)).D((String) "显示延迟ms");
        this.aU((String) "玩家列表");
        Tv = this;
    }

    static {
        NativeLoader.___(425, ExtraTab.class);
        NativeRegistration.___425_10(ExtraTab.class);
    }

    private static native Object a(char var0);
}
