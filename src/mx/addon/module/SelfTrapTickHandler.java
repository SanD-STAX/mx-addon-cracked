/*
 * [去混淆] 原类: a.a.a.b.a.a.h.a
 * [去混淆] 新类: mx.addon.module.SelfTrapTickHandler
 * [去混淆] 运行语义名: SelfTrapTickHandler（module；依据: inner SelfTrap this$0; @EventSubscribe MinecraftTickEvent handler）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.BlockPos;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SelfTrapTickHandler {
    // [field-restore] restored from original class
    mx.addon.module.SelfTrap b;


    boolean a;

    @EventSubscribe
    public void a(mx.addon.event.MinecraftTickEvent event) {
        if (!mx.addon.module.Module.bG()) {
            if ((!this.b.timing.aq(mx.addon.module.enums.EventTiming.oe) || !event.s()) && (!this.b.timing.aq(mx.addon.module.enums.EventTiming.of) || !event.t())) {
                if (!this.b.headKey.p()) {
                    this.a = false;
                } else if (!this.a) {
                    this.a = true;
                    this.b.cO = null;
                    this.b.cg = 0;
                    BlockPos var2 = mx.addon.nativebridge.NativeBridge02.zs(true);
                    if (this.b.cl() != -1) {
                        if (this.b.inAir.u() || mx.addon.render.MinecraftHolder.Bh.player.onGround()) {
                            Block var3 = mx.addon.world.WorldUtils06.py(var2.above());
                            if (var3 != Blocks.OBSIDIAN && var3 != Blocks.BEDROCK) {
                                this.b.gN(var2.above(2));
                            } else {
                                this.b.mX(var2.above(2));
                            }
                        }
                    }
                }
            }
        }
    }

    static {
        NativeLoader.___(15, SelfTrapTickHandler.class);
        NativeRegistration.___15_10(SelfTrapTickHandler.class);
    }

    public SelfTrapTickHandler(final SelfTrap this$0) {
        this.b = this$0;
        this.a = false;
    }
}
