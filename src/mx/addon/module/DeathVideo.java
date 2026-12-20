/*
 * [去混淆] 原类: a.a.a.b.a.a.b.h
 * [去混淆] 新类: mx.addon.module.DeathVideo
 * [去混淆] 真实模块名: DeathVideo
 * [去混淆] 角色: Misc 分类模块类（真实模块名: DeathVideo）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import java.io.File;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class DeathVideo extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting crash;

    private static String[] mQ;

    public static DeathVideo mO;

    private final mx.addon.setting.BooleanSetting checkProxy = this.bA(new mx.addon.setting.BooleanSetting((String) "CheckProxy", true).D((String) "检查代理(环境无代理不触发)"));

    private volatile boolean nb;

    private static String[] mS;

    private final mx.addon.setting.StringSetting url;

    private volatile boolean mZ;

    private static String[] mR;

    private final mx.addon.setting.BooleanSetting openBrowser;

    private final mx.addon.setting.BooleanSetting autoStartProxy = this.bA(new mx.addon.setting.BooleanSetting((String) "AutoStartProxy", true).D((String) "无代理时自动启动"));

    private static int[] mP;

    private final mx.addon.setting.DoubleSetting waitMs = this.bz(new mx.addon.setting.DoubleSetting((String) "WaitMs", 5000.0, 1000.0, 30000.0, 500.0, this.autoStartProxy::u).Z((String) "启动后等待(ms)"));

    private volatile String na;

    public static boolean $skidonion$1841754217;

    private native String mv(String name, String suffix);

    @Override
    public void z() {
        this.nb = false;
    }

    public DeathVideo() {
        super((String) "DeathVideo", (String) "Open browser and halt the client when you die (proxy-gated)", mx.addon.module.Category.Misc);
        this.crash = this.bA(new mx.addon.setting.BooleanSetting((String) "Crash", true).D((String) "死亡崩端"));
        this.openBrowser = this.bA(new mx.addon.setting.BooleanSetting((String) "OpenBrowser", true).D((String) "死亡开浏览器"));
        this.url = this.bx(new mx.addon.setting.StringSetting((String) "Url", (String) "https://www.pornhub.com").ah((String) "跳转链接"));
        this.mZ = false;
        this.na = null;
        this.nb = false;
        this.aU((String) "死亡看片");
        mO = this;
    }

    private native String ms(String key, String... args);

    static {
        NativeLoader.___(109, DeathVideo.class);
        NativeRegistration.___109_40(DeathVideo.class);
    }

    private native boolean mr();

    private native void mx(String link);

    @EventSubscribe
    public void fH(mx.addon.event.PlayerDeathEvent event) {
        if (!bG()) {
            if (event.b() == Bh.player) {
                if (!this.nb) {
                    if (!this.checkProxy.u() || this.mZ) {
                        this.nb = true;
                        if (this.checkProxy.u() && !this.mt() && this.autoStartProxy.u()) {
                            String var2 = this.na;
                            if (var2 == null) {
                                var2 = this.mu();
                            }
                            if (var2 != null) {
                                try {
                                    Runtime.getRuntime().exec(new String[] { var2 });
                                } catch (Throwable var5) {
                                }
                                try {
                                    Thread.sleep((long) this.waitMs.O());
                                } catch (InterruptedException var4) {
                                }
                            }
                        }
                        if (this.openBrowser.u()) {
                            this.mx(this.url.ab());
                        }
                        if (this.crash.u()) {
                            Thread var6 = new Thread(() -> {
                                try {
                                    Thread.sleep(400L);
                                } catch (InterruptedException var1) {
                                }
                                Runtime.getRuntime().halt(1);
                            }, (String) "deathvideo-crash");
                            var6.setDaemon(true);
                            var6.start();
                        }
                    }
                }
            }
        }
    }

    private native String mw(File dir, int depth, int maxDepth);

    private native boolean mt();

    @Override
    public void v() {
        this.nb = false;
        this.mZ = this.mr();
        Thread var1 = new Thread(() -> this.na = this.mu(), (String) "deathvideo-scan");
        var1.setDaemon(true);
        var1.start();
    }

    private native String mu();

    private static native Object mA(char var0);
}
