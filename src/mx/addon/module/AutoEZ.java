/*
 * [去混淆] 原类: a.a.a.b.a.a.b.w
 * [去混淆] 新类: mx.addon.module.AutoEZ
 * [去混淆] 真实模块名: AutoEZ
 * [去混淆] 角色: Misc 分类模块类（真实模块名: AutoEZ）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import java.util.List;
import java.util.Random;
import net.minecraft.world.entity.player.Player;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class AutoEZ extends mx.addon.module.Module {

    private final Random lp;

    public final List Iy;

    private final mx.addon.math.CooldownTimer IA;

    private static String AB;

    private final mx.addon.setting.BooleanSetting whenTotem;

    private final mx.addon.setting.DoubleSetting messageDelay;

    private final mx.addon.setting.StringSetting totemMessage;

    private final mx.addon.setting.StringSetting mockFriendPopMessage;

    private final mx.addon.setting.EnumSetting type = this.bB(new mx.addon.setting.EnumSetting((String) "Type", AutoEZType.g));

    public final List Iz;

    private final mx.addon.setting.StringSetting message = this.bx(new mx.addon.setting.StringSetting((String) "Message", (String) "EZ %player%", () -> this.type.al() == AutoEZType.h));

    private final mx.addon.setting.BooleanSetting mockFriend;

    private final mx.addon.setting.DoubleSetting random;

    private final mx.addon.setting.DoubleSetting range = this.bz(new mx.addon.setting.DoubleSetting((String) "Range", 10.0, 0.0, 20.0, 0.1));

    private final mx.addon.setting.StringSetting mockFriendDeathMessage;

    public static boolean $skidonion$1352236454;

    static {
        NativeLoader.___(286, AutoEZ.class);
        NativeRegistration.___286_00(AutoEZ.class);
    }

    private native void yU(Player player, boolean popped);

    private native String ud(int length);

    public AutoEZ() {
        super((String) "AutoEZ", mx.addon.module.Category.Misc);
        this.random = this.bz(new mx.addon.setting.DoubleSetting((String) "Random", 3.0, 0.0, 20.0, 1.0));
        this.whenTotem = this.bA(new mx.addon.setting.BooleanSetting((String) "WhenTotem", true)).B().D((String) "图腾时");
        this.totemMessage = this.bx(new mx.addon.setting.StringSetting((String) "TotemMessage", (String) "%player% has popped %count% totem%s%", this.whenTotem::y)).ah((String) "图腾消息");
        this.messageDelay = this.bz(new mx.addon.setting.DoubleSetting((String) "MessageDelay", 1000.0, 0.0, 5000.0, 100.0).X((String) "ms")).Z((String) "消息延迟");
        this.mockFriend = this.bA(new mx.addon.setting.BooleanSetting((String) "MockFriend", false)).D((String) "嘲讽队友");
        this.mockFriendPopMessage = this.bx(new mx.addon.setting.StringSetting((String) "MockFriendPopMessage", (String) "哎♡~ %player% 这就被敲出图腾了嘛♡~", this.mockFriend::y)).ah((String) "队友pop消息");
        this.mockFriendDeathMessage = this.bx(new mx.addon.setting.StringSetting((String) "MockFriendDeathMessage", (String) "哎♡~ %player% 这波死得真漂亮呢♡~", this.mockFriend::y)).ah((String) "队友死亡消息");
        this.Iy = List.of((String) "呐呐~杂鱼哥哥不会这样就被捉弄的不会说话了吧♡", (String) "嘻嘻~杂鱼哥哥不会以为竖个大拇哥就能欺负我了吧~不会吧♡不会吧♡", (String) "杂鱼哥哥怎么可能欺负得了别人呢~只能欺负自己哦♡~", (String) "哥哥真是好欺负啊♡嘻嘻~", (String) "哎♡~杂鱼说话就是无趣唉~", (String) "呐呐~杂鱼哥哥发这个是想教育我吗~嘻嘻~怎么可能啊♡", (String) "什么嘛~废柴哥哥会想这种事情啊~唔呃", (String) "把你肮脏的目光拿开啦~很恶心哦♡", (String) "咱的期待就是被你这样的笨蛋破坏了~♡");
        this.Iz = List.of((String) "鼠标明天到，触摸板打的", (String) "转人工", (String) "收徒", (String) "不收徒", (String) "有真人吗", (String) "墨镜上车", (String) "素材局", (String) "不接单", (String) "接单", (String) "征婚", (String) "4399?", (String) "暂时不考虑打职业", (String) "bot?", (String) "叫你家大人来打", (String) "假肢上门安装", (String) "浪费我的网费", (String) "不收残疾人", (String) "下课", (String) "自己找差距", (String) "不接代", (String) "代+", (String) "这样的治好了也流口水", (String) "人机", (String) "人机怎么调难度啊", (String) "只收不被0封的", (String) "Bot吗这是", (String) "领养", (String) "纳亲", (String) "正视差距", (String) "近亲繁殖?", (String) "我玩的是新手教程?", (String) "来调灵敏度的", (String) "来调参数的", (String) "小号", (String) "不是本人别加", (String) "下次记得晚点玩", (String) "随便玩玩,不带妹", (String) "扣1上车");
        this.lp = new Random();
        this.IA = new mx.addon.math.CooldownTimer();
        this.aU((String) "自动嘲讽");
    }

    @EventSubscribe
    public void mG(mx.addon.event.PlayerDeathEvent event) {
        Player var2 = event.b();
        if (var2 != null && var2 != Bh.player) {
            if (this.mockFriend.u() && MxAddon.p.au(var2)) {
                if (!(this.range.O() > 0.0) || !(Bh.player.distanceTo(var2) > this.range.O())) {
                    if (this.IA.e(this.messageDelay.O())) {
                        this.IA.a();
                        this.yU(var2, false);
                    }
                }
            } else {
                if (!MxAddon.p.au(var2)) {
                    if (this.range.O() > 0.0 && Bh.player.distanceTo(var2) > this.range.O()) {
                        return;
                    }
                    if (!this.IA.e(this.messageDelay.O())) {
                        return;
                    }
                    this.IA.a();
                    String var3 = this.ud(this.random.Q());
                    if (!var3.isEmpty()) {
                        var3 = " " + var3;
                    }
                    switch((AutoEZType) this.type.al()) {
                        case h:
                            Bh.getConnection().sendChat((String) this.Iz.get(this.lp.nextInt(this.Iz.size() - 1)) + " " + var2.getName().getString() + var3);
                            break;
                        case g:
                            Bh.getConnection().sendChat(this.message.ab().replaceAll((String) "%player%", var2.getName().getString()) + var3);
                            break;
                        case i:
                            Bh.getConnection().sendChat((String) this.Iy.get(this.lp.nextInt(this.Iy.size() - 1)) + " " + var2.getName().getString() + var3);
                    }
                }
            }
        }
    }

    @EventSubscribe
    public void fI(mx.addon.event.PlayerKillEvent event) {
        if (event.b() != null && event.b() != Bh.player) {
            if (this.mockFriend.u() && MxAddon.p.au(event.b())) {
                if (!(event.b().distanceToSqr(Bh.player) > this.range.O() * this.range.O())) {
                    if (this.IA.e(this.messageDelay.O())) {
                        this.IA.a();
                        this.yU(event.b(), true);
                    }
                }
            } else if (this.whenTotem.u()) {
                if (!MxAddon.p.au(event.b())) {
                    if (!(event.b().distanceToSqr(Bh.player) > this.range.O() * this.range.O())) {
                        if (this.IA.e(this.messageDelay.O())) {
                            this.IA.a();
                            String var2 = event.b().getName().getString();
                            int var3 = MxAddon.o.pd(var2);
                            String var4 = this.totemMessage.ab().replace((String) "%player%", var2).replace((String) "%count%", String.valueOf(var3)).replace((String) "%s%", var3 == 1 ? (String) "" : (String) "s");
                            Bh.getConnection().sendChat(var4);
                        }
                    }
                }
            }
        }
    }

    private static native Object yV(char var0);
}
