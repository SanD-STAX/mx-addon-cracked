/*
 * [去混淆] 原类: a.a.a.a.b.h.g
 * [去混淆] 新类: mx.addon.compat.PathNodeComparator
 * [去混淆] 运行语义名: PathNodeComparator（compat；依据: Comparator ordering BaritoneCompat08 nodes by cost + f）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import java.util.Comparator;

public class PathNodeComparator implements Comparator {

    public int a(PathNode o1, PathNode o2) {
        return (int) (o1.g() + o1.k() - (o2.g() + o2.k()));
    }

    @Override
    public int compare(Object o1, Object o2) {
        return this.a((PathNode) o1, (PathNode) o2);
    }
}
