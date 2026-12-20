/*
 * [去混淆] 原类: a.a.a.b.c.f.a.a
 * [去混淆] 新类: mx.addon.gui.screen.ItemSearchListWidget
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.gui.screen;

import mx.addon.render.RenderUtils;
import mx.addon.gui.setting.TextSettingWidget;
import mx.addon.manager.ItemTradeManager;
import mx.addon.manager.FontManager;
import mx.addon.manager.KitManager;
import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Objects;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.StringUtil;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.registries.BuiltInRegistries;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;

public class ItemSearchListWidget extends mx.addon.gui.screen.CustomWindowsManager {

    private String f;

    private final ArrayList<ItemSearchEntry> c;

    private boolean d;

    private final ArrayList<ItemSearchEntry> b = new ArrayList<>();

    private boolean e;

    private final mx.addon.config.MxPaths a;

    static Object g;

    @Override
    public void d(char key, int keyCode) {
        if (StringUtil.isAllowedChatCharacter(key) && this.e) {
            this.f = this.f + key;
            this.f();
        }
    }

    static {
        // [deobfuscated] recovered string pool (9 entries)
      g = new Object[] { "Search", "", "item.minecraft.", "block.minecraft.", "All", "Selected", "It's empty here yet", "+", "-" };

    }

    private void f() {
        this.c.clear();
        this.t();
        int var1 = 0;
        for (Item var3 : BuiltInRegistries.ITEM) {
            if (this.f.equals("Search") || this.f.isEmpty() || var3.getDescriptionId().contains(this.f) || var3.getDescription().getString().toLowerCase().contains(this.f.toLowerCase())) {
                this.c.add(new ItemSearchEntry((float) var1, (float) (var1 * 20), var3, var3.getDescriptionId()));
                var1++;
            }
        }
    }

    private void e() {
        this.b.clear();
        int var1 = 0;
        for (Item var3 : BuiltInRegistries.ITEM) {
            if (this.a instanceof ItemTradeManager var5) {
                if (var5.G(var3.getDescriptionId())) {
                    this.b.add(new ItemSearchEntry((float) var1, (float) (var1 * 20), var3.asItem(), var3.getDescriptionId()));
                    var1++;
                }
            } else if (this.a instanceof KitManager var7 && var7.Y(var3.getDescriptionId())) {
                this.b.add(new ItemSearchEntry((float) var1, (float) (var1 * 20), var3.asItem(), var3.getDescriptionId()));
                var1++;
            }
        }
    }

    @Override
    public void b(double mouseX, double mouseY, int button) {
        super.b(mouseX, mouseY, button);
        if (mx.addon.render.RenderUtils.dM(mouseX, mouseY, this.k() + 8.0F, this.m() + 19.0F, 52.0, 19.0)) {
            this.d = true;
            this.t();
        }
        if (mx.addon.render.RenderUtils.dM(mouseX, mouseY, this.k() + 54.0F, this.m() + 19.0F, 70.0, 19.0)) {
            this.d = false;
            this.t();
        }
        if (mx.addon.render.RenderUtils.dM(mouseX, mouseY, this.k() + this.o() - 90.0F, this.m() + 3.0F, 70.0, 10.0)) {
            this.e = true;
            this.f = "";
        }
        for (ItemSearchEntry var8 : (java.lang.Iterable<ItemSearchEntry>) (Lists.newArrayList(this.d ? this.c : this.b))) {
            if (!((int) (var8.K + this.m() + 50.0F) + this.s() > this.m() + this.q())) {
                String var9 = var8.T().replace("item.minecraft.", "").replace("block.minecraft.", "");
                if (mx.addon.render.RenderUtils.dM(mouseX, mouseY, this.k() + this.o() - 20.0F, var8.K + this.m() + 35.0F + this.s(), 10.0, 10.0)) {
                    boolean var10 = this.b.stream().anyMatch(sI -> Objects.equals(sI.T(), var8.M));
                    if (this.d && !var10) {
                        if (this.a instanceof ItemTradeManager var17) {
                            if (!var17.G(var9)) {
                                var17.I(var9);
                                this.e();
                            }
                            continue;
                        }
                        if (this.a instanceof KitManager var18) {
                            if (!var18.Y(var9)) {
                                var18.I(var9);
                                this.e();
                            }
                            continue;
                        }
                    }
                    if (this.a instanceof ItemTradeManager var12) {
                        var12.H(var9);
                    } else if (this.a instanceof KitManager var13) {
                        var13.H(var9);
                    }
                    this.e();
                }
            }
        }
    }

    public ItemSearchListWidget(mx.addon.config.MxPaths manager) {
        this(mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledWidth() / 2.0F - 100.0F, mx.addon.render.MinecraftHolder.Bh.getWindow().getGuiScaledHeight() / 2.0F - 150.0F, 200.0F, 300.0F, manager);
    }

    public ItemSearchListWidget(float x, float y, float width, float height, mx.addon.config.MxPaths manager) {
        super(x, y, width, height);
        this.c = new ArrayList<>();
        this.d = true;
        this.e = false;
        this.f = "Search";
        this.a = manager;
        this.e();
        int var6 = 0;
        for (Block var8 : BuiltInRegistries.BLOCK) {
            this.c.add(new ItemSearchEntry((float) var6, (float) (var6 * 20), var8.asItem(), var8.getDescriptionId()));
            var6++;
        }
        for (Item var10 : BuiltInRegistries.ITEM) {
            this.c.add(new ItemSearchEntry((float) var6, (float) (var6 * 20), var10, var10.getDescriptionId()));
            var6++;
        }
    }

    @Override
    public void c(int keyCode, int scanCode, int modifiers) {
        if (keyCode != 70 || !InputConstants.isKeyDown(mx.addon.render.MinecraftHolder.Bh.getWindow().getWindow(), 341) && !InputConstants.isKeyDown(mx.addon.render.MinecraftHolder.Bh.getWindow().getWindow(), 345)) {
            if (this.e) {
                switch(keyCode) {
                    case 32:
                        this.f = this.f + " ";
                        break;
                    case 256:
                        this.e = false;
                        this.f = "Search";
                        this.f();
                        break;
                    case 259:
                        this.f = mx.addon.gui.setting.TextSettingWidget.IH(this.f);
                        this.f();
                        if (Objects.equals(this.f, "")) {
                            this.e = false;
                            this.f = "Search";
                        }
                }
            }
        } else {
            this.e = !this.e;
        }
    }

    @Override
    public void a(GuiGraphics context, int mouseX, int mouseY) {
        super.a(context, mouseX, mouseY);
        boolean var4 = mx.addon.render.RenderUtils.dM(mouseX, mouseY, this.k() + this.o() - 90.0F, this.m() + 3.0F, 70.0, 10.0);
        mx.addon.render.RenderUtils.dI(context.pose(), this.k() + this.o() - 90.0F, this.m() + 3.0F, 70.0F, 10.0F, var4 ? new Color(-981236861, true) : new Color(-984131753, true));
        mx.addon.manager.FontManager.b.P(context.pose(), this.f, this.k() + this.o() - 86.0F, this.m() + 7.0F, new Color(14013909).getRGB());
        RenderSystem.setShader(GameRenderer::getPositionColorShader);
        int var5 = this.d ? new Color(14013909).getRGB() : Color.GRAY.getRGB();
        int var6 = this.d ? Color.GRAY.getRGB() : new Color(12434877).getRGB();
        BufferBuilder var7 = Tesselator.getInstance().begin(Mode.DEBUG_LINE_STRIP, DefaultVertexFormat.POSITION_COLOR);
        var7.addVertex(this.k() + 1.5F, this.m() + 29.0F, 0.0F).setColor(Color.DARK_GRAY.getRGB());
        var7.addVertex(this.k() + 8.0F, this.m() + 29.0F, 0.0F).setColor(var5);
        var7.addVertex(this.k() + 8.0F, this.m() + 19.0F, 0.0F).setColor(var5);
        var7.addVertex(this.k() + 48.0F, this.m() + 19.0F, 0.0F).setColor(var5);
        var7.addVertex(this.k() + 54.0F, this.m() + 29.0F, 0.0F).setColor(var5);
        var7.addVertex(this.k() + 52.0F, this.m() + 25.0F, 0.0F).setColor(var6);
        var7.addVertex(this.k() + 52.0F, this.m() + 19.0F, 0.0F).setColor(var6);
        var7.addVertex(this.k() + 92.0F, this.m() + 19.0F, 0.0F).setColor(var6);
        var7.addVertex(this.k() + 100.0F, this.m() + 29.0F, 0.0F).setColor(Color.GRAY.getRGB());
        var7.addVertex(this.k() + this.o() - 1.0F, this.m() + 29.0F, 0.0F).setColor(Color.DARK_GRAY.getRGB());
        BufferUploader.drawWithShader(var7.buildOrThrow());
        mx.addon.manager.FontManager.b.P(context.pose(), "All", this.k() + 25.0F, this.m() + 25.0F, var5);
        mx.addon.manager.FontManager.b.P(context.pose(), "Selected", this.k() + 60.0F, this.m() + 25.0F, var6);
        if (!this.d && this.b.isEmpty()) {
            mx.addon.manager.FontManager.a.W(context.pose(), "It's empty here yet", this.k() + this.o() / 2.0F, this.m() + this.q() / 2.0F, new Color(12434877).getRGB());
        }
        context.enableScissor((int) this.k(), (int) (this.m() + 30.0F), (int) (this.k() + this.o()), (int) (this.m() + this.q() - 1.0F));
        for (ItemSearchEntry var9 : (java.lang.Iterable<ItemSearchEntry>) (this.d ? this.c : this.b)) {
            if (!(var9.K + this.m() + 25.0F + this.s() > this.m() + this.q()) && !(var9.K + this.s() + this.m() + 10.0F < this.m())) {
                context.pose().pushPose();
                context.pose().translate(this.k() + 6.0F, var9.K + this.m() + 32.0F + this.s(), 0.0F);
                context.renderItem(var9.S().getDefaultInstance(), 0, 0);
                context.pose().popPose();
                mx.addon.manager.FontManager.a.P(context.pose(), I18n.get(var9.T(), new Object[0]), this.k() + 26.0F, var9.K + this.m() + 38.0F + this.s(), new Color(12434877).getRGB());
                boolean var10 = mx.addon.render.RenderUtils.dM(mouseX, mouseY, this.k() + this.o() - 20.0F, var9.K + this.m() + 35.0F + this.s(), 11.0, 11.0);
                mx.addon.render.RenderUtils.dI(context.pose(), this.k() + this.o() - 20.0F, var9.K + this.m() + 35.0F + this.s(), 11.0F, 11.0F, var10 ? new Color(-981828998, true) : new Color(-984131753, true));
                boolean var11 = this.b.stream().anyMatch(sI -> Objects.equals(sI.M, var9.M));
                if (this.d && !var11) {
                    mx.addon.manager.FontManager.a.P(context.pose(), "+", this.k() + this.o() - 17.0F, var9.K + this.m() + 37.0F + this.s(), -1);
                } else {
                    mx.addon.manager.FontManager.a.P(context.pose(), "-", this.k() + this.o() - 16.5, var9.K + this.m() + 37.5 + this.s(), -1);
                }
            }
        }
        this.u((this.d ? this.c : this.b).size() * 20);
        context.disableScissor();
    }

    private static Object i(char var0) {
        return ((Object[]) g)[var0];
    }
}
