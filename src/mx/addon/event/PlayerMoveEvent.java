/*
 * [去混淆] 原类: a.a.a.a.a.a.V
 * [去混淆] 新类: mx.addon.event.PlayerMoveEvent
 * [去混淆] 运行语义名: PlayerMoveEvent（event；依据: LocalPlayerMixin move fires x/y/z movement vector）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class PlayerMoveEvent extends mx.addon.event.Event {

    private double H;

    private double I;

    public boolean af;

    private static final PlayerMoveEvent ae = new PlayerMoveEvent();

    private double J;

    public void N(double x) {
        this.af = true;
        this.H = x;
    }

    public double K() {
        return this.H;
    }

    public double M() {
        return this.J;
    }

    public void O(double y) {
        this.af = true;
        this.I = y;
    }

    public double L() {
        return this.I;
    }

    public void P(double z) {
        this.af = true;
        this.J = z;
    }

    public static PlayerMoveEvent al(double x, double y, double z) {
        ae.af = false;
        ae.H = x;
        ae.I = y;
        ae.J = z;
        ae.r(false);
        return ae;
    }

    private PlayerMoveEvent() {
    }
}
