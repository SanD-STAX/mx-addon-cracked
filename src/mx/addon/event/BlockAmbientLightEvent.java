/*
 * [去混淆] 原类: a.a.a.a.a.a.x
 * [去混淆] 新类: mx.addon.event.BlockAmbientLightEvent
 * [去混淆] 运行语义名: BlockAmbientLightEvent（event；依据: BlockBehaviourMixin getAmbientOcclusionLightLevel override event）
 * [去混淆] 角色: 事件对象（ClientEvent）
 */
package mx.addon.event;

public class BlockAmbientLightEvent {

    private static final BlockAmbientLightEvent a = new BlockAmbientLightEvent();

    public float b = -1.0F;

    public static BlockAmbientLightEvent a() {
        a.b = -1.0F;
        return a;
    }

    private BlockAmbientLightEvent() {
    }
}
