/*
 * [去混淆] 原类: a.a.a.a.b.f.a
 * [去混淆] 新类: mx.addon.render.CameraRotationState
 * [去混淆] 运行语义名: CameraRotationState（helper；依据: camera yaw/pitch/rotation state fields and accessors）
 * [去混淆] 角色: RenderSupport helper
 */
package mx.addon.render;

import net.minecraft.client.Minecraft;

public class CameraRotationState {

    public boolean f;

    public float c;

    public float d;

    public float b;

    public boolean e;

    public float a;

    public float a() {
        return Minecraft.getInstance().getCameraEntity().getYHeadRot();
    }

    public float b() {
        return Minecraft.getInstance().getCameraEntity().getXRot();
    }
}
