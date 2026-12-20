/*
 * [去混淆] 原类: a.a.a.b.a.a.b.c
 * [去混淆] 新类: mx.addon.module.FriendMisc
 * [去混淆] 真实模块名: Friend
 * [去混淆] 命名说明: duplicate module name "Friend" disambiguated by category Misc
 * [去混淆] 角色: Misc 分类模块类（真实模块名: Friend）
 */
package mx.addon.module;

import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.EntityHitResult;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class FriendMisc extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting privateMessage = this.bA(new mx.addon.setting.BooleanSetting((String) "PrivateMessage", false)).D((String) "发送私信");

    public static FriendMisc e;

    private final mx.addon.setting.StringSetting removedMessage;

    private final mx.addon.setting.StringSetting addedMessage = this.bx(new mx.addon.setting.StringSetting((String) "AddedMessage", (String) "我已将你添加为好友", this.privateMessage::u)).ah((String) "添加好友私信");

    public static boolean $skidonion$1492275616;

    static {
        NativeLoader.___(10, FriendMisc.class);
        NativeRegistration.___10_00(FriendMisc.class);
    }

    private native boolean w(String playerName);

    private native void x(String playerName, boolean added);

    @Override
    public void v() {
        if (bG()) {
            this.bl();
        } else {
            HitResult var1 = Bh.hitResult;
            Entity var2;
            if (var1 instanceof EntityHitResult && (var2 = ((EntityHitResult) var1).getEntity()) instanceof Player) {
                Player var3 = (Player) var2;
                String var4 = var3.getGameProfile().getName();
                boolean var5 = var4 != null && this.w(var4);
                MxAddon.p.av(var3);
                boolean var6 = var4 != null && this.w(var4);
                if (var5 != var6) {
                    this.x(var4, var6);
                }
            }
            this.bl();
        }
    }

    public FriendMisc() {
        super((String) "Friend", mx.addon.module.Category.Misc);
        this.removedMessage = this.bx(new mx.addon.setting.StringSetting((String) "RemovedMessage", (String) "我已将你移除好友", this.privateMessage::u)).ah((String) "移除好友私信");
        this.aU((String) "好友");
        e = this;
    }

    private static native Object z(char var0);
}
