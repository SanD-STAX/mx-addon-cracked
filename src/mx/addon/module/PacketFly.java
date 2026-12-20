/*
 * [去混淆] 原类: a.a.a.b.a.a.g.u
 * [去混淆] 新类: mx.addon.module.PacketFly
 * [去混淆] 真实模块名: PacketFly
 * [去混淆] 角色: Movement 分类模块类（真实模块名: PacketFly）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import io.netty.util.internal.ConcurrentSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.world.phys.Vec3;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket.Rot;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class PacketFly extends mx.addon.module.Module {

    public final mx.addon.setting.DoubleSetting pr;

    public Vec3 pN;

    public final mx.addon.setting.BooleanSetting pu;

    public final mx.addon.setting.DoubleSetting pA;

    public final AtomicInteger pM;

    public final mx.addon.setting.DoubleSetting zoomies;

    public final mx.addon.setting.DoubleSetting invalidOffset;

    public final mx.addon.setting.DoubleSetting pC;

    public final mx.addon.setting.BooleanSetting pE;

    public final mx.addon.setting.BooleanSetting bbOffset;

    public int pO;

    public final mx.addon.setting.EnumSetting j = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", PacketFlyMode.me));

    public final mx.addon.setting.BooleanSetting pD;

    public final mx.addon.setting.EnumSetting G;

    public final mx.addon.setting.BooleanSetting zeroSpeed;

    public float pQ;

    public boolean pP;

    public final mx.addon.setting.BooleanSetting jI;

    public final mx.addon.setting.BooleanSetting zeroY;

    public final mx.addon.setting.BooleanSetting pF;

    public int pR;

    public final mx.addon.setting.DoubleSetting py;

    public final mx.addon.setting.DoubleSetting pz;

    public static PacketFly pq;

    public final Set pL;

    public final mx.addon.setting.BooleanSetting antiKick;

    public final mx.addon.setting.DoubleSetting invalids;

    public final Map pK;

    public final mx.addon.setting.BooleanSetting zeroTeleport;

    public final mx.addon.setting.DoubleSetting pB;

    public final mx.addon.setting.EnumSetting phase;

    public static boolean $skidonion$1778653196;

    @EventSubscribe
    public native void ip(mx.addon.event.PlayerMoveEvent event);

    @EventSubscribe
    public native void im(mx.addon.event.PacketReceiveEvent event);

    @Override
    public String ak() {
        return ((PacketFlyMode) this.j.al()).toString();
    }

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        this.pK.entrySet().removeIf(entry -> System.currentTimeMillis() - ((PacketFlyPosition) ((java.util.Map.Entry) entry).getValue()).a() > TimeUnit.SECONDS.toMillis(30L));
    }

    public native void nK(Vec3 vec);

    public PacketFly() {
        super((String) "PacketFly", mx.addon.module.Category.Movement);
        this.pr = this.bz(new mx.addon.setting.DoubleSetting((String) "Factor", 1.0, 0.0, 10.0));
        this.phase = this.bB(new mx.addon.setting.EnumSetting((String) "Phase", PacketFlyPhase.ar));
        this.G = this.bB(new mx.addon.setting.EnumSetting((String) "Type", PacketFlyType.Up));
        this.antiKick = this.bA(new mx.addon.setting.BooleanSetting((String) "AntiKick", true));
        this.jI = this.bA(new mx.addon.setting.BooleanSetting((String) "NoRotation", false));
        this.pu = this.bA(new mx.addon.setting.BooleanSetting((String) "NoMovePacket", false));
        this.bbOffset = this.bA(new mx.addon.setting.BooleanSetting((String) "BB-Offset", false));
        this.invalidOffset = this.bz(new mx.addon.setting.DoubleSetting((String) "Invalid-Offset", 1337, 0, 1337));
        this.invalids = this.bz(new mx.addon.setting.DoubleSetting((String) "Invalids", 1, 0, 10));
        this.py = this.bz(new mx.addon.setting.DoubleSetting((String) "Teleport", 1, 0, 10));
        this.pz = this.bz(new mx.addon.setting.DoubleSetting((String) "C-Y", 0.0, -256.0, 256.0));
        this.pA = this.bz(new mx.addon.setting.DoubleSetting((String) "C-Multiplier", 1.0, 0.0, 2.0));
        this.pB = this.bz(new mx.addon.setting.DoubleSetting((String) "Y-Multiplier", 1.0, 0.0, 2.0));
        this.pC = this.bz(new mx.addon.setting.DoubleSetting((String) "X/Z-Multiplier", 1.0, 0.0, 2.0));
        this.pD = this.bA(new mx.addon.setting.BooleanSetting((String) "Elytra", false));
        this.pE = this.bA(new mx.addon.setting.BooleanSetting((String) "Jitter-XZ", false));
        this.pF = this.bA(new mx.addon.setting.BooleanSetting((String) "Jitter-Y", false));
        this.zeroSpeed = this.bA(new mx.addon.setting.BooleanSetting((String) "Zero-Speed", false));
        this.zeroY = this.bA(new mx.addon.setting.BooleanSetting((String) "Zero-Y", false));
        this.zeroTeleport = this.bA(new mx.addon.setting.BooleanSetting((String) "Zero-Teleport", true));
        this.zoomies = this.bz(new mx.addon.setting.DoubleSetting((String) "Zoomies", 3, 0, 10));
        this.pK = new ConcurrentHashMap();
        this.pL = new ConcurrentSet();
        this.pM = new AtomicInteger();
        this.pR = 0;
        this.aU((String) "发包飞行");
        pq = this;
    }

    public native boolean nI(int amount);

    static {
        NativeLoader.___(134, PacketFly.class);
        NativeRegistration.___134_70(PacketFly.class);
    }

    public native void nJ(double x, double y, double z, boolean confirm);

    @EventSubscribe
    public void la(mx.addon.event.PacketSendEvent event) {
        if (event.o() instanceof ServerboundMovePlayerPacket var3 && this.j.al() != PacketFlyMode.mh && !this.pL.remove(event.o())) {
            if (var3 instanceof Rot && !this.jI.u()) {
                return;
            }
            if (!this.pu.u()) {
                return;
            }
            event.r(true);
        }
    }

    @Override
    public void v() {
        this.nG();
        if (Bh.player == null) {
            this.bl();
        }
    }

    public native void nL(Packet packet);

    public native void nG();

    @Override
    public void bs() {
        this.bl();
        this.nG();
    }

    @EventSubscribe
    public native void nF(mx.addon.event.PlayerTickEvent event);

    public native boolean nH();

    private static native Object nN(char var0);
}
