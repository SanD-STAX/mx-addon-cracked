/*
 * [去混淆] 原类: a.a.a.b.a.i
 * [去混淆] 新类: mx.addon.module.CategorySwitchMap
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.module;

import mx.addon.module.ClientSettingStyle;

class CategorySwitchMap {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        try {
            a[ClientSettingStyle.gl.ordinal()] = 1;
        } catch (NoSuchFieldError var9) {
        }
        try {
            a[ClientSettingStyle.gm.ordinal()] = 2;
        } catch (NoSuchFieldError var8) {
        }
        try {
            a[ClientSettingStyle.gn.ordinal()] = 3;
        } catch (NoSuchFieldError var7) {
        }
        try {
            a[ClientSettingStyle.gs.ordinal()] = 4;
        } catch (NoSuchFieldError var6) {
        }
        try {
            a[ClientSettingStyle.go.ordinal()] = 5;
        } catch (NoSuchFieldError var5) {
        }
        try {
            a[ClientSettingStyle.gp.ordinal()] = 6;
        } catch (NoSuchFieldError var4) {
        }
        try {
            a[ClientSettingStyle.gt.ordinal()] = 7;
        } catch (NoSuchFieldError var3) {
        }
        try {
            a[ClientSettingStyle.gr.ordinal()] = 8;
        } catch (NoSuchFieldError var2) {
        }
        try {
            a[ClientSettingStyle.gq.ordinal()] = 9;
        } catch (NoSuchFieldError var1) {
        }
    }
}
