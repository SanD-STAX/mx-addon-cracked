/*
 * [去混淆] 原类: a.a.a.b.a.a.e.p
 * [去混淆] 新类: mx.addon.module.NotificationEntry
 * [去混淆] 运行语义名: NotificationEntry（module；依据: notification/ toast data: type,title,text,icon,totalTime,reversed,id; used by DynamicIsland/Module）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NotificationEntry {

    public String d;

    public String c;

    public int g;

    public int f = 55;

    public final String e;

    public int h;

    public boolean i = false;

    public String b;

    public final NotificationType a;

    static {
        NativeLoader.___(379, NotificationEntry.class);
        NativeRegistration.___379_00(NotificationEntry.class);
    }

    public NotificationEntry(String icon, String text, boolean isIcon, String id) {
        this(mx.addon.module.NotificationType.bl, null, text, icon, 0, null, id);
    }

    public NotificationEntry(String text) {
        this(mx.addon.module.NotificationType.bm, null, text, null, 0, null, null);
    }

    public NotificationEntry(String title, String text) {
        this(mx.addon.module.NotificationType.bk, title, text, null, 0, null, null);
    }

    public NotificationEntry(String icon, String text, int totalTime, Boolean reversed, String id) {
        this(mx.addon.module.NotificationType.bn, null, text, icon, totalTime, reversed, id);
    }

    public NotificationEntry(NotificationType type, String title, String text, String icon, int totalTime, Boolean reversed, String id) {
        this.a = type;
        this.e = id;
        this.b = title;
        this.c = text;
        this.d = icon;
        this.g = totalTime;
        this.h = type == mx.addon.module.NotificationType.bn ? totalTime : Integer.MAX_VALUE;
        this.i = reversed != null ? reversed : false;
    }
}
