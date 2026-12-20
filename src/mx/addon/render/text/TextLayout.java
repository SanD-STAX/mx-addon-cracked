/*
 * [去混淆] 原类: a.a.a.a.b.c.h
 * [去混淆] 新类: mx.addon.render.text.TextLayout
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.render.text;

import com.mojang.blaze3d.vertex.PoseStack;

public interface TextLayout {

    void j(PoseStack var1, String var2, double var3, double var5, float var7, float var8, float var9, float var10);

    void i(PoseStack var1, String var2, double var3, double var5, int var7);

    float k(String var1);

    void e(PoseStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8);

    void p(PoseStack var1, String var2, float var3, float var4, float var5, float var6, float var7, float var8, boolean var9);

    void c(PoseStack var1, String var2, float var3, float var4, int var5);

    float n();

    void o(PoseStack var1, String var2, float var3, float var4, int var5, boolean var6);

    void g(PoseStack var1, String var2, float var3, float var4, int var5);

    void h(PoseStack var1, String var2, float var3, float var4, int var5);

    String r(String var1, double var2, boolean var4);

    String q(String var1, double var2);

    float l();

    void d(PoseStack var1, String var2, double var3, double var5, int var7);

    void f(PoseStack var1, String var2, float var3, float var4, int var5, boolean var6);

    float m(String var1);
}
