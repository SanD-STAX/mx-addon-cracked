/*
 * [去混淆] 原类: dev.mx.addon.Addon
 * [去混淆] 新类: mx.addon.MxAddon
 * [去混淆] 角色: Addon - Fabric ModInitializer 入口，初始化管理器并向事件总线注册对象
 */
package mx.addon;

import mx.addon.eventbus.EventBus;
import mx.addon.module.ClientSetting;
import mx.addon.manager.FriendManager;
import mx.addon.manager.CommandManager;
import mx.addon.manager.ServerTpsManager;
import mx.addon.manager.BlurShaderConfig;
import mx.addon.manager.ConfigStore;
import mx.addon.manager.RateCounter;
import mx.addon.manager.BlockInteractionUtils;
import mx.addon.manager.EntityTracker;
import mx.addon.manager.CombatEventManager;
import mx.addon.manager.BlockPlacementManager;
import mx.addon.manager.ItemTradeManager;
import mx.addon.manager.PlayerStatsManager;
import mx.addon.manager.ShaderManager;
import mx.addon.manager.TimerManager;
import mx.addon.manager.EnemyManager;
import mx.addon.manager.TaskScheduler;
import mx.addon.manager.LanguageManager;
import mx.addon.manager.KitManager;
import mx.addon.manager.ModuleManager;
import mx.addon.manager.RotationMathManager;
import mx.addon.manager.HudThemeColors;
import mx.addon.manager.ConfigManager;
import java.io.File;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.logging.Logger;
import net.fabricmc.api.ModInitializer;
import net.minecraft.client.Minecraft;

public class MxAddon implements ModInitializer {

    public static String a;

    public static String b;

    public static String c;

    public static Logger d;

    public static EventBus e;

    public static BlockInteractionUtils f;

    public static CombatEventManager g;

    public static ItemTradeManager h;

    public static KitManager i;

    public static ModuleManager j;

    public static CommandManager k;

    public static ConfigManager l;

    public static RotationMathManager m;

    public static BlockPlacementManager n;

    public static PlayerStatsManager o;

    public static FriendManager p;

    public static EnemyManager q;

    public static ConfigStore r;

    public static TimerManager s;

    public static ShaderManager t;

    public static BlurShaderConfig u;

    public static RateCounter v;

    public static ServerTpsManager w;

    public static TaskScheduler x;

    public static LanguageManager y;

    public static EntityTracker z;

    public static HudThemeColors A;

    public static boolean B;

    public static long C;

    static Object D;

    public static String a() {
        return ClientSetting.Xp.prefix.ab();
    }

    public static void b() {
        l.K();
        i.K();
        p.K();
        q.K();
        h.K();
        System.out.println("[MXTOP] Saved");
    }

    private void c() {
        e.a((lookupInMethod, klass) -> (Lookup) lookupInMethod.invoke(null, klass, MethodHandles.lookup()));
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (B) {
                b();
            }
        }));
    }

    public void onInitialize() {
        this.c();
        x = new TaskScheduler();
        j = new ModuleManager();
        l = new ConfigManager();
        f = new BlockInteractionUtils();
        k = new CommandManager();
        p = new FriendManager();
        q = new EnemyManager();
        r = new ConfigStore();
        i = new KitManager();
        h = new ItemTradeManager();
        m = new RotationMathManager();
        n = new BlockPlacementManager();
        g = new CombatEventManager();
        o = new PlayerStatsManager();
        s = new TimerManager();
        t = new ShaderManager();
        u = new BlurShaderConfig();
        v = new RateCounter();
        w = new ServerTpsManager();
        A = new HudThemeColors();
        e.d(A);
        mx.addon.render.RenderUtils.ek();
        l.U();
        y = new LanguageManager();
        y.U();
        y.V();
        z = new EntityTracker();
        C = System.currentTimeMillis();
        B = true;
        e.b(new mx.addon.event.EventMarker());
        File var1 = new File(Minecraft.getInstance().gameDirectory.getPath() + File.separator + "mx-top" + File.separator + "cfg");
        if (!var1.exists()) {
            var1.mkdirs();
        }
    }

    static {
        // [deobfuscated] recovered string pool (4 entries)
      D = new Object[] { "[MXTOP] Saved", "mx-top", "2.1.4", "MXTOP" };

        c = "mx-top";
        b = "2.1.4";
        a = "MXTOP";
        d = Logger.getLogger("MXTOP");
        e = new EventBus();
        B = false;
    }

    private static Object f(char var0) {
        return ((Object[]) D)[var0];
    }
}
