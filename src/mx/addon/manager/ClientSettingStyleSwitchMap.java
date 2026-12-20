/*
 * [去混淆] 原类: a.a.a.c.a.m
 * [去混淆] 新类: mx.addon.manager.ClientSettingStyleSwitchMap
 * [去混淆] 运行语义名: ClientSettingStyleSwitchMap（manager；依据: synthetic enum switch map referencing ClientSettingStyle）
 * [去混淆] 角色: ManagerSupport helper
 */
package mx.addon.manager;

class ClientSettingStyleSwitchMap {
    // [field-restore] restored from original class
    static int[] a = new int[256];


    static {
        try {
            a[mx.addon.module.ClientSettingStyle.gq.ordinal()] = 1;
        } catch (NoSuchFieldError var2) {
        }
        try {
            a[mx.addon.module.ClientSettingStyle.gr.ordinal()] = 2;
        } catch (NoSuchFieldError var1) {
        }
    }
}
