/*
 * [去混淆] 原类: a.a.a.b.c.b.a.g
 * [去混淆] 新类: mx.addon.gui.setting.SettingSpacer
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.setting;

import mx.addon.module.ExpandIcon;

class SettingSpacer {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        try {
            a[ExpandIcon.fM.ordinal()] = 1;
        } catch (NoSuchFieldError var3) {
        }
        try {
            a[ExpandIcon.fN.ordinal()] = 2;
        } catch (NoSuchFieldError var2) {
        }
        try {
            a[ExpandIcon.fO.ordinal()] = 3;
        } catch (NoSuchFieldError var1) {
        }
    }
}
