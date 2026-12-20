/*
 * [去混淆] 原类: a.a.a.b.a.a.a.h
 * [去混淆] 新类: mx.addon.module.MaceSequenceTracker
 * [去混淆] 运行语义名: MaceSequenceTracker（module；依据: MaceGodPlus sequence state with AtomicLong/AtomicInteger and h(sequence,targetId,...)）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

final class MaceSequenceTracker {

    final AtomicLong i;

    int j;

    final AtomicLong h;

    final int a;

    final AtomicInteger g;

    final int b;

    final int c;

    final long d;

    final AtomicInteger f = new AtomicInteger();

    final float e;

    MaceSequenceTracker(int sequence, int targetId, int attackerId, long sentAt, float targetHealthBefore) {
        this.g = new AtomicInteger();
        this.h = new AtomicLong(-1L);
        this.i = new AtomicLong(-1L);
        this.a = sequence;
        this.b = targetId;
        this.c = attackerId;
        this.d = sentAt;
        this.e = targetHealthBefore;
    }

    static {
        NativeLoader.___(148, MaceSequenceTracker.class);
        NativeRegistration.___148_10(MaceSequenceTracker.class);
    }
}
