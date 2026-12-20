/*
 * [去混淆] 原类: skidonion.ZZovm.C
 * [去混淆] 新类: mx.addon.protection.ChaCha20Cipher
 * [去混淆] 角色: ChaCha20LikeCipher - 16×32-bit state、64-byte block、32-byte key、12-byte nonce；疑似 ChaCha20
 */
package mx.addon.protection;

import java.util.concurrent.atomic.AtomicInteger;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ChaCha20Cipher {

    private static byte[] a;

    private final int[] b = new int[16];

    private final byte[] c = new byte[64];

    private final AtomicInteger d;

    private long e;

    private final byte[] f;

    private final int[] g = new int[16];

    public ChaCha20Cipher(byte[] var1, byte[] var2, long var3) {
        this.g[0] = b(a, 0);
        this.g[1] = b(a, 4);
        this.g[2] = b(a, 8);
        this.g[3] = b(a, 12);
        this.g[4] = b(var1, 0);
        this.g[5] = b(var1, 4);
        this.g[6] = b(var1, 8);
        this.g[7] = b(var1, 12);
        this.g[8] = b(var1, 16);
        this.g[9] = b(var1, 20);
        this.g[10] = b(var1, 24);
        this.g[11] = b(var1, 28);
        this.g[12] = (int) (var3 & 4294967295L);
        this.g[13] = b(var2, 0) + (int) (var3 >>> 32);
        this.g[14] = b(var2, 4);
        this.g[15] = b(var2, 8);
        this.e = var3;
        this.f = var2;
        this.d = new AtomicInteger(64);
    }

    private static native int a(int var0, int var1);

    private static native int b(byte[] var0, int var1);

    private static native void c(int var0, byte[] var1, int var2);

    private static native void d(int[] var0, int var1, int var2, int var3, int var4);

    private native void e();

    public native byte[] f(byte[] var1);

    public native void g(long var1);

    public native long h();

    public native void i(long var1);

    static {
        NativeLoader.___(514, ChaCha20Cipher.class);
        NativeRegistration.___514_100(ChaCha20Cipher.class);
    }
}
