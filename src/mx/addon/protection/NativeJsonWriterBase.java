/*
 * [去混淆] 原类: skidonion.ZZovm.z
 * [去混淆] 新类: mx.addon.protection.NativeJsonWriterBase
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.protection;

import java.io.Writer;
import mx.addon.protection.NativeLoader.NativeRegistration;

public abstract class NativeJsonWriterBase {

    public static NativeJsonWriterBase b;

    public static NativeJsonWriterBase c;

    abstract NativeJsonScope d(Writer var1);

    static {
        NativeLoader.___(501, NativeJsonWriterBase.class);
        NativeRegistration.___501_20(NativeJsonWriterBase.class);
    }
}
