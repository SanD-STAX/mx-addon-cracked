/*
 * [去混淆] 原类: a.a.a.c.a.b
 * [去混淆] 新类: mx.addon.manager.RateCounter
 * [去混淆] 运行语义名: RateCounter（helper；依据: timestamp list counting events in the last 1000ms）
 * [去混淆] 角色: ManagerSupport helper
 */
package mx.addon.manager;

import java.util.ArrayList;
import java.util.List;

public class RateCounter {

    private final List a = new ArrayList();

    public int b() {
        this.a.removeIf(aLong -> ((Long) aLong) + 1000L < System.currentTimeMillis());
        return this.a.size();
    }

    public void a() {
        this.a.add(System.currentTimeMillis());
    }
}
