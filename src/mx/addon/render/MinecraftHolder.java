/*
 * [去混淆] 原类: a.a.a.a.b.a
 * [去混淆] 新类: mx.addon.render.MinecraftHolder
 * [去混淆] 运行语义名: MinecraftHolder（helper；依据: marker interface exposing static Minecraft Bh = Minecraft.getInstance()）
 * [去混淆] 角色: fallback helper in mx.addon.render
 */
package mx.addon.render;

import net.minecraft.client.Minecraft;

public interface MinecraftHolder {

    Minecraft Bh = Minecraft.getInstance();
}
