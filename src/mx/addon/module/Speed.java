/*
 * [去混淆] 原类: a.a.a.b.a.a.g.k
 * [去混淆] 新类: mx.addon.module.Speed
 * [去混淆] 真实模块名: Speed
 * [去混淆] 角色: Movement 分类模块类（真实模块名: Speed）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.MxAddon;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class Speed extends mx.addon.module.Module {

    private int hn;

    private double hj;

    private final mx.addon.setting.DoubleSetting speed;

    private boolean hp;

    private int hm;

    public final mx.addon.setting.DoubleSetting boatExpand;

    private final mx.addon.setting.BooleanSetting inBlock;

    private double ho;

    private final mx.addon.setting.DoubleSetting lagTime;

    private final mx.addon.setting.BooleanSetting velocityBoost;

    public final mx.addon.setting.DoubleSetting gU;

    private final mx.addon.setting.BooleanSetting strict;

    private int hl;

    public final mx.addon.setting.DoubleSetting gV;

    private final mx.addon.setting.BooleanSetting slowness;

    private final mx.addon.setting.BooleanSetting inWater;

    private final mx.addon.setting.DoubleSetting vFactor;

    private final mx.addon.setting.BooleanSetting explosionsBoost;

    private final mx.addon.setting.BooleanSetting airStop;

    private final mx.addon.setting.BooleanSetting boatLongJump;

    private final mx.addon.math.CooldownTimer hh;

    public final mx.addon.setting.DoubleSetting gQ;

    public static Speed gP;

    private final mx.addon.setting.DoubleSetting coolDown;

    private final mx.addon.setting.BooleanSetting jump;

    private final mx.addon.setting.EnumSetting mode = this.bB(new mx.addon.setting.EnumSetting((String) "Mode", SpeedMode.gw));

    private final mx.addon.setting.DoubleSetting hFactor;

    private final mx.addon.math.CooldownTimer dV;

    private boolean hi;

    private double hk;

    public static boolean $skidonion$229688840;

    @EventSubscribe
    public void u(mx.addon.event.ClientUpdateEvent event) {
        if (this.mode.aq(SpeedMode.gy)) {
            if (!mx.addon.nativebridge.NativeBridge01.V()) {
                return;
            }
            int var2 = 0;
            AABB var3 = this.strict.u() ? Bh.player.getBoundingBox() : Bh.player.getBoundingBox().inflate(1.0);
            for (Entity var5 : (java.lang.Iterable<Entity>) (MxAddon.x.tl())) {
                AABB var6 = var5.getBoundingBox();
                if (this.boatLongJump.u() && Bh.player.onGround() && var5 instanceof Boat && var3.intersects(var6.inflate(this.boatExpand.O()))) {
                    double var7 = Math.toRadians(Sprint.Ku(Bh.player.getYRot()));
                    double var9 = this.gU.O();
                    Bh.player.setDeltaMovement(-Math.sin(var7) * var9, this.gV.O(), Math.cos(var7) * var9);
                    return;
                }
                if (var3.intersects(var6) && this.io(var5)) {
                    var2++;
                }
            }
            double var11 = Math.toRadians(Sprint.Ku(Bh.player.getYRot()));
            double var13 = this.gQ.O() * var2;
            Bh.player.push(-Math.sin(var11) * var13, 0.0, Math.cos(var11) * var13);
        }
    }

    public native void ir();

    public native Vec2 iq(float speed);

    public Speed() {
        super((String) "Speed", mx.addon.module.Category.Movement);
        this.gQ = this.bz(new mx.addon.setting.DoubleSetting((String) "CollideSpeed", 0.08, 0.0, 0.08, 0.01, () -> this.mode.aq(SpeedMode.gy)));
        this.strict = this.bA(new mx.addon.setting.BooleanSetting((String) "Strict", true, () -> this.mode.aq(SpeedMode.gy)));
        this.boatLongJump = this.bA(new mx.addon.setting.BooleanSetting((String) "BoatLongJump", true, () -> this.mode.aq(SpeedMode.gy)));
        this.boatExpand = this.bz(new mx.addon.setting.DoubleSetting((String) "BoatExpand", 0.2, 0.0, 1.0, 0.01, () -> this.mode.aq(SpeedMode.gy)));
        this.gU = this.bz(new mx.addon.setting.DoubleSetting((String) "BoatSpeed", 0.2, -2.0, 2.0, 0.01, () -> this.mode.aq(SpeedMode.gy)));
        this.gV = this.bz(new mx.addon.setting.DoubleSetting((String) "BoatJump", 0.2, 0.0, 2.0, 0.01, () -> this.mode.aq(SpeedMode.gy)));
        this.inWater = this.bA(new mx.addon.setting.BooleanSetting((String) "InWater", false, () -> !this.mode.aq(SpeedMode.gy)));
        this.inBlock = this.bA(new mx.addon.setting.BooleanSetting((String) "InBlock", false, () -> !this.mode.aq(SpeedMode.gy)));
        this.airStop = this.bA(new mx.addon.setting.BooleanSetting((String) "AirStop", false, () -> !this.mode.aq(SpeedMode.gy)));
        this.lagTime = this.bz(new mx.addon.setting.DoubleSetting((String) "LagTime", 500.0, 0.0, 1000.0, 1.0, () -> !this.mode.aq(SpeedMode.gy)));
        this.jump = this.bA(new mx.addon.setting.BooleanSetting((String) "Jump", true, () -> this.mode.aq(SpeedMode.gw)));
        this.speed = this.bz(new mx.addon.setting.DoubleSetting((String) "Speed", 0.2873, 0.0, 1.0, 1.0E-4, () -> this.mode.aq(SpeedMode.gw)));
        this.explosionsBoost = this.bA(new mx.addon.setting.BooleanSetting((String) "ExplosionsBoost", false, () -> this.mode.aq(SpeedMode.gw)));
        this.velocityBoost = this.bA(new mx.addon.setting.BooleanSetting((String) "VelocityBoost", true, () -> this.mode.aq(SpeedMode.gw)));
        this.hFactor = this.bz(new mx.addon.setting.DoubleSetting((String) "H-Factor", 1.0, 0.0, 5.0, 0.01, () -> this.mode.aq(SpeedMode.gw)));
        this.vFactor = this.bz(new mx.addon.setting.DoubleSetting((String) "V-Factor", 1.0, 0.0, 5.0, 0.01, () -> this.mode.aq(SpeedMode.gw)));
        this.coolDown = this.bz(new mx.addon.setting.DoubleSetting((String) "CoolDown", 1000.0, 0.0, 5000.0, 1.0, () -> this.mode.aq(SpeedMode.gw)));
        this.slowness = this.bA(new mx.addon.setting.BooleanSetting((String) "Slowness", false, () -> this.mode.aq(SpeedMode.gw)));
        this.hh = new mx.addon.math.CooldownTimer();
        this.dV = new mx.addon.math.CooldownTimer();
        this.hm = 4;
        this.aU((String) "加速");
        gP = this;
    }

    private native boolean io(Entity entity);

    static {
        NativeLoader.___(75, Speed.class);
        NativeRegistration.___75_190(Speed.class);
    }

    @EventSubscribe
    public native void ip(mx.addon.event.PlayerMoveEvent event);

    @EventSubscribe(c = 100)
    public native void im(mx.addon.event.PacketReceiveEvent event);

    @EventSubscribe
    public void in(mx.addon.event.PlayerMoveEndEvent event) {
        if (!bG()) {
            double var2 = Bh.player.getX() - Bh.player.xo;
            double var4 = Bh.player.getZ() - Bh.player.zo;
            this.hk = Math.sqrt(var2 * var2 + var4 * var4);
        }
    }

    @Override
    public void v() {
        if (Bh.player != null) {
            this.hj = mx.addon.nativebridge.NativeBridge01.ai(false);
            this.hk = mx.addon.nativebridge.NativeBridge01.Y();
        }
        this.hn = 4;
    }

    @Override
    public String ak() {
        return ((SpeedMode) this.mode.al()).name();
    }

    private static native Object is(char var0);
}
