/*
 * [去混淆] 原类: a.a.a.b.a.a.i.K
 * [去混淆] 新类: mx.addon.module.IRC
 * [去混淆] 真实模块名: IRC
 * [去混淆] 角色: Client 分类模块类（真实模块名: IRC）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.WorldChangeEvent;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionBuilder;
import com.microsoft.signalr.HubConnectionState;
import mx.addon.MxAddon;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.network.chat.MutableComponent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class IRC extends mx.addon.module.Module {

    public ConcurrentHashMap<String, IrcPlayerData> RM;

    public HubConnection RJ;

    public static int Rw;

    public final mx.addon.math.CooldownTimer RH;

    public final mx.addon.math.CooldownTimer RG;

    public final mx.addon.setting.BooleanSetting mxUserTag;

    public final mx.addon.setting.StringSetting server = this.bx(new mx.addon.setting.StringSetting((String) "Server", (String) "http://zzp3.wch1.top:40394")).ah((String) "服务器");

    public static String Rx;

    public final mx.addon.setting.BooleanSetting adminTag;

    public boolean RL;

    public final Map RI;

    public String RK;

    public final mx.addon.setting.StringSetting token = this.bx(new mx.addon.setting.StringSetting((String) "Token", (String) "MXTOP-CLIENT-dnYGNf6Q")).ah((String) "令牌");

    public static String Ry;

    public final mx.addon.math.CooldownTimer RF;

    public final mx.addon.setting.BooleanSetting onlyEnemy = this.bA(new mx.addon.setting.BooleanSetting((String) "OnlyEnemy", false)).D((String) "仅敌人");

    public final mx.addon.setting.StringSetting mxUserPrefix;

    public static IRC Rv;

    public static boolean $skidonion$100321207;

    public void Gw(String newServer, String newToken) {
        if (newServer != null) {
            this.server.ad(newServer.trim());
        }
        if (newToken != null) {
            this.token.ad(newToken.trim());
        }
        MxAddon.l.K();
        this.FZ();
    }

    public String Gn() {
        String var1 = this.mxUserPrefix.ab();
        if (var1 == null || var1.isEmpty()) {
            var1 = (String) "§9[MX user] §r";
        }
        return var1;
    }

    public String Gk(String name) {
        if (name != null && !name.isEmpty()) {
            if (this.adminTag != null && this.adminTag.u() && MxAddon.r != null) {
                String var2 = MxAddon.r.g(name);
                if (!var2.isEmpty()) {
                    return var2;
                }
            }
            return this.Gy() && this.Gl(name) && this.Gn() != null ? this.Gn() : (String) "";
        } else {
            return (String) "";
        }
    }

    public boolean FY(String name) {
        IrcPlayerData var2 = (IrcPlayerData) this.RM.get(name);
        return var2 != null && var2.h && !var2.i.d(30.0);
    }

    public void FV(String player) {
        if (this.RJ != null && this.RJ.getConnectionState() == HubConnectionState.CONNECTED) {
            this.RJ.send((String) "RemovePlayerC2S", new Object[] { player });
        }
    }

    @Override
    public void am() {
        this.FR();
        if (!bG()) {
            if (this.RJ != null && this.RJ.getConnectionState() != HubConnectionState.DISCONNECTED) {
                if (this.RJ.getConnectionState() == HubConnectionState.CONNECTED) {
                    if (this.RH.d(1.0)) {
                        this.RH.a();
                        this.Gh();
                    }
                    this.RM.values().removeIf(x -> {
                        if (!x.j.d(30.0)) {
                            return false;
                        } else {
                            if (MxAddon.r != null) {
                                MxAddon.r.j(x.a);
                            }
                            return true;
                        }
                    });
                    if (this.RF.e(500.0)) {
                        this.RF.a();
                        JsonArray var1 = new JsonArray();
                        var1.add(new IrcUserData(Bh.player).d());
                        this.RJ.send((String) "UpdatePlayerBatchC2S", new Object[] { var1 });
                    }
                }
            } else {
                if (this.RG.d(5.0)) {
                    this.FZ();
                    this.RG.a();
                }
            }
        }
    }

    public static Component Gp(Component name) {
        return (Component) (Rv != null && Rv.bb() && Rv.mxUserTag.u() ? Component.literal(Rv.Gn()).append(name) : name);
    }

    public HubConnection Gx(String hubUrl) {
        return HubConnectionBuilder.create(this.Gr() + "/" + hubUrl + "?access_token=" + this.Gs() + "&hwid=" + mx.addon.hardware.HardwareIdProvider.a()).build();
    }

    public boolean Gm(Player player) {
        return player != null && this.Gl(player.getName().getString());
    }

    public boolean Gz(String name) {
        IrcPlayerData var2 = (IrcPlayerData) this.RM.get(name);
        return var2 == null ? false : var2.c == GA();
    }

    void Ga(JsonArray batch) {
        for (JsonElement var3 : batch) {
            IrcUserData var4 = IrcUserData.e(var3.getAsJsonObject());
            this.Gb(var4.g, var4.h, var4.i, var4.j.c(), var4.k.c(), var4.l, var4.m, var4.q, var4.p, var4.n, var4.o);
            if (MxAddon.r != null && var4.m && var4.n && var4.o && var4.r != null) {
                for (Entry var6 : (java.lang.Iterable<Entry>) (var4.r.entrySet())) {
                    boolean var7 = var4.s != null && Boolean.TRUE.equals(var4.s.get(var6.getKey()));
                    if (var7) {
                        MxAddon.r.t((String) var6.getKey(), (String) var6.getValue(), true);
                    } else {
                        MxAddon.r.s((String) var6.getKey(), (String) var6.getValue());
                    }
                }
            }
        }
    }

    public String Gt() {
        String var1 = this.Gs();
        if (var1.isEmpty()) {
            return (String) "(none)";
        } else {
            return var1.length() <= 4 ? (String) "****" : var1.substring(0, 4) + "****";
        }
    }

    @Override
    public void v() {
        this.RM.clear();
        this.FZ();
    }

    @Override
    public void bl() {
    }

    public void FR() {
        if (!this.RL) {
            this.RL = true;
            boolean var1 = false;
            if (this.server.ab() == null || this.server.ab().trim().isEmpty()) {
                this.server.ac((String) "http://zzp3.wch1.top:40394");
                var1 = true;
            }
            if (this.token.ab() == null || this.token.ab().trim().isEmpty()) {
                this.token.ac((String) "MXTOP-CLIENT-dnYGNf6Q");
                var1 = true;
            }
            if (var1) {
                MxAddon.d.info("[MXTOP] IRC 地址/令牌为空，已恢复内置默认: " + this.Gr());
                if (MxAddon.l != null) {
                    MxAddon.l.K();
                }
            }
        }
    }

    @Override
    public boolean aT() {
        return true;
    }

    public static int GA() {
        if (Bh.level == null) {
            return 0;
        } else if (Bh.level.dimension() == Level.NETHER) {
            return -1;
        } else {
            return Bh.level.dimension() == Level.END ? 1 : 0;
        }
    }

    public void Gh() {
    }

    void Gf(String name, String title) {
        if (MxAddon.r != null) {
            if (name != null && !name.isEmpty()) {
                if (title != null && !title.isEmpty()) {
                    this.RI.put(name, title);
                } else {
                    this.RI.remove(name);
                }
            }
            MxAddon.r.p(name, title);
        }
    }

    void Ge(String name) {
        IrcPlayerData var2 = (IrcPlayerData) this.RM.get(name);
        if (var2 != null) {
            var2.h = true;
            var2.i.a();
        }
    }

    public void Gj() {
        if (this.RJ != null && this.RJ.getConnectionState() == HubConnectionState.CONNECTED && !bG() && Bh.player != null) {
            JsonArray var1 = new JsonArray();
            var1.add(new IrcUserData(Bh.player).d());
            this.RJ.send((String) "UpdatePlayerBatchC2S", new Object[] { var1 });
        }
    }

    public String Gr() {
        String var1 = this.server.ab();
        if (var1 == null || var1.trim().isEmpty()) {
            var1 = (String) "http://zzp3.wch1.top:40394";
        }
        var1 = var1.trim();
        while (var1.endsWith((String) "/")) {
            var1 = var1.substring(0, var1.length() - 1);
        }
        return var1;
    }

    public String Go(String name) {
        return this.Gn() + name;
    }

    public boolean FX(Player player) {
        return this.FY(player.getName().getString());
    }

    public String Gu() {
        return this.RJ == null ? (String) "DISCONNECTED" : this.RJ.getConnectionState().name();
    }

    static {
        NativeLoader.___(391, IRC.class);
        NativeRegistration.___391_260(IRC.class);
    }

    void Gc(String name, String uuid, int worldId, JsonObject posJson, JsonObject prevPosJson, float health) {
        this.Gb(name, uuid, worldId, posJson, prevPosJson, health, false, false, null, false, false);
    }

    public String Gs() {
        String var1 = this.token.ab();
        if (var1 == null || var1.trim().isEmpty()) {
            var1 = (String) "MXTOP-CLIENT-dnYGNf6Q";
        }
        return var1.trim();
    }

    @Override
    public void z() {
        if (this.RJ != null) {
            this.RJ.stop();
            this.RJ = null;
        }
        this.RK = null;
        this.RM.clear();
    }

    public IRC() {
        super((String) "IRC", mx.addon.module.Category.Client);
        this.mxUserTag = this.bA(new mx.addon.setting.BooleanSetting((String) "MxUserTag", true)).D((String) "mx用户标记");
        this.mxUserPrefix = this.bx(new mx.addon.setting.StringSetting((String) "MxUserPrefix", (String) "§9[MX user] §r")).ah((String) "mx用户前缀");
        this.adminTag = this.bA(new mx.addon.setting.BooleanSetting((String) "AdminTag", true)).D((String) "管理员头衔替换mx标记");
        this.RF = new mx.addon.math.CooldownTimer();
        this.RG = new mx.addon.math.CooldownTimer();
        this.RH = new mx.addon.math.CooldownTimer();
        this.RI = new ConcurrentHashMap();
        this.RJ = null;
        this.RK = null;
        this.RL = false;
        this.RM = new ConcurrentHashMap<>();
        Rv = this;
    }

    void Gg(JsonObject titles) {
        if (MxAddon.r != null && titles != null) {
            for (Entry var3 : titles.entrySet()) {
                JsonElement var4 = (JsonElement) var3.getValue();
                if (var4 != null && var4.isJsonPrimitive()) {
                    String var5 = var4.getAsString();
                    if (var5 != null && !var5.isEmpty()) {
                        this.RI.put((String) var3.getKey(), var5);
                    } else {
                        this.RI.remove(var3.getKey());
                    }
                    MxAddon.r.p((String) var3.getKey(), var4.getAsString());
                }
            }
        }
    }

    public static Component Gq(Component message) {
        try {
            if (message != null && Rv != null && Rv.bb() && Rv.mxUserTag.u()) {
                if (message.getContents() instanceof TranslatableContents var2) {
                    if (!((String) "chat.type.text").equals(var2.getKey())) {
                        return message;
                    } else {
                        Object[] var9 = var2.getArgs();
                        if (!(var9 != null && var9.length >= 1 && var9[0] instanceof Component var4)) {
                            return message;
                        } else if (!Rv.Gl(var4.getString())) {
                            return message;
                        } else {
                            Object[] var10 = (Object[]) var9.clone();
                            var10[0] = Component.literal(Rv.Gk(var4.getString())).append(var4);
                            MutableComponent var5 = Component.translatable(var2.getKey(), var10);
                            for (Component var7 : message.getSiblings()) {
                                var5.append(var7);
                            }
                            return var5;
                        }
                    }
                } else {
                    return message;
                }
            } else {
                return message;
            }
        } catch (Throwable var8) {
            return message;
        }
    }

    @EventSubscribe
    public void FS(mx.addon.event.EntityRemoveEvent event) {
        if (Bh.player != null && event.b() == Bh.player) {
            this.FV(Bh.player.getName().getString());
        }
    }

    public void Gi(String name, String title) {
    }

    void Gb(String name, String uuid, int worldId, JsonObject posJson, JsonObject prevPosJson, float health, boolean mxUser, boolean hasTitleField, String title, boolean hasAdminField, boolean adminPlayer) {
        if (MxAddon.r != null && name != null && !name.isEmpty()) {
            if (hasAdminField) {
                MxAddon.r.i(name, adminPlayer);
            }
            if (hasTitleField) {
                MxAddon.r.u(name, title, false, false);
            }
        }
        IrcPosition var12 = IrcPosition.b(posJson);
        IrcPosition var13 = IrcPosition.b(prevPosJson);
        IrcPlayerData var14 = (IrcPlayerData) this.RM.get(name);
        if (var14 == null) {
            IrcPlayerData var15 = new IrcPlayerData(name, uuid, worldId, var12.a(), var13.a(), health);
            var15.g = mxUser;
            this.RM.put(name, var15);
        } else {
            var14.b = uuid;
            var14.e = var12.a();
            var14.c = worldId;
            var14.d = var13.a();
            var14.f = health;
            if (mxUser) {
                var14.g = true;
            }
            var14.j.a();
        }
    }

    void Gd(String name) {
        this.RM.remove(name);
        if (MxAddon.r != null) {
            MxAddon.r.j(name);
        }
    }

    public void FU(Player player) {
        if (this.RJ != null && this.RJ.getConnectionState() == HubConnectionState.CONNECTED && player != null && player == Bh.player) {
            this.RJ.send((String) "UpdatePlayerC2S", new Object[] { player.getName().getString(), player.getUUID().toString(), GA(), new IrcPosition(player.getX(), player.getY(), player.getZ()).c(), new IrcPosition(player.xo, player.yo, player.zo).c(), player.getHealth() + player.getAbsorptionAmount() });
        }
    }

    public void FW(Player player) {
        if (player != null && this.RJ != null && this.RJ.getConnectionState() == HubConnectionState.CONNECTED) {
            IrcPlayerData var2 = (IrcPlayerData) this.RM.get(player.getName().getString());
            if (var2 != null) {
                if (!var2.h || var2.i.d(29.95)) {
                    this.RJ.send((String) "SetEnemyC2S", new Object[] { player.getName().getString() });
                    var2.i.a();
                }
                var2.h = true;
            }
        }
    }

    public boolean Gy() {
        return this.bb() && this.mxUserTag.u();
    }

    public boolean Gl(String name) {
        if (name == null || name.isEmpty()) {
            return false;
        } else if (!this.bb() || !this.mxUserTag.u()) {
            return false;
        } else if (Bh.player != null && name.equals(Bh.player.getName().getString())) {
            return true;
        } else {
            IrcPlayerData var2 = (IrcPlayerData) this.RM.get(name);
            return var2 != null && var2.g;
        }
    }

    public int Gv() {
        return this.RM.size();
    }

    void FZ() {
    }

    @Override
    public void bo(boolean state) {
        super.bo(true);
    }

    @EventSubscribe
    public void FT(WorldChangeEvent event) {
        if (Bh.player != null) {
            this.FV(Bh.player.getName().getString());
        }
    }

    public static native Object GC(char var0);
}
