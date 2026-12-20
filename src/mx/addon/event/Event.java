/*
 * [去混淆] 原类: a.a.a.a.a.a
 * [去混淆] 新类: mx.addon.event.Event
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.event;

public class Event {

    public EventPhase p;

    private boolean q = false;

    public boolean q() {
        return this.q;
    }

    public void r(boolean cancel) {
        this.q = cancel;
    }

    public boolean t() {
        return this.p == EventPhase.ev;
    }

    public Event() {
        this(EventPhase.ev);
    }

    public Event(EventPhase stage) {
        this.p = stage;
    }

    public void p() {
        this.r(true);
    }

    public boolean s() {
        return this.p == EventPhase.ew;
    }
}
