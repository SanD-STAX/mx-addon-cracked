/*
 * [去混淆] 原类: a.a.a.c.a.k
 * [去混淆] 新类: mx.addon.manager.TradeEntry
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.manager;

class TradeEntry {

    private final boolean o;

    private final long p;

    private final String l;

    public String m() {
        return this.l;
    }

    public long q() {
        return this.p;
    }

    private TradeEntry(String name, boolean enabled, long start) {
        this.l = name;
        this.o = enabled;
        this.p = start;
    }

    public boolean p() {
        return this.o;
    }
}
