/*
 * [去混淆] 原类: a.a.a.a.b.h.h
 * [去混淆] 新类: mx.addon.compat.PathNode
 * [去混淆] 运行语义名: PathNode（compat；依据: path node: location, parent, path, distances and costs）
 * [去混淆] 角色: BaritoneCompat helper
 */
package mx.addon.compat;

import java.util.ArrayList;

public class PathNode {

    private double f;

    private ArrayList c;

    private double d;

    private PathNode b;

    private double e;

    private PathVec3 a;

    public void h(double squareDistanceToFromTarget) {
        this.d = squareDistanceToFromTarget;
    }

    public void b(PathVec3 loc) {
        this.a = loc;
    }

    public PathNode(PathVec3 loc, PathNode parent, ArrayList path, double squareDistanceToFromTarget, double cost, double totalCost) {
        this.a = loc;
        this.b = parent;
        this.c = path;
        this.d = squareDistanceToFromTarget;
        this.e = cost;
        this.f = totalCost;
    }

    public ArrayList e() {
        return this.c;
    }

    public void d(PathNode parent) {
        this.b = parent;
    }

    public void j(double cost) {
        this.e = cost;
    }

    public double k() {
        return this.f;
    }

    public PathNode c() {
        return this.b;
    }

    public double i() {
        return this.e;
    }

    public void f(ArrayList path) {
        this.c = path;
    }

    public PathVec3 a() {
        return this.a;
    }

    public double g() {
        return this.d;
    }

    public void l(double totalCost) {
        this.f = totalCost;
    }
}
