/*
 * [去混淆] 原类: a.a.a.a.b.d.d
 * [去混淆] 新类: mx.addon.nativebridge.NativeBridge04
 * [去混淆] 角色: NativeBridge helper
 */
package mx.addon.nativebridge;

import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.core.Holder.Reference;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class NativeBridge04 {

    static {
        NativeLoader.___(430, NativeBridge04.class);
        NativeRegistration.___430_00(NativeBridge04.class);
    }

    public static void c(SoundEvent sound, float pitch, float volume) {
        mx.addon.render.MinecraftHolder.Bh.getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch, volume));
    }

    public static void d(SoundEvent sound, float volume) {
        c(sound, 1.0F, volume);
    }

    public static void a(Reference sound) {
        b(sound, 300.0F);
    }

    public static void b(Reference sound, float pitch) {
        mx.addon.render.MinecraftHolder.Bh.getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch));
    }

    public static void e(SoundEvent sound) {
        d(sound, 1.0F);
    }
}
