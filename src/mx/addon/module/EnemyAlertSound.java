/*
 * [去混淆] 原类: a.a.a.b.a.a.b.Q
 * [去混淆] 新类: mx.addon.module.EnemyAlertSound
 * [去混淆] 枚举语义名: EnemyAlertSound（设置标签: Sound）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;


import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundEvent;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum EnemyAlertSound {
    Bell(SoundEvents.NOTE_BLOCK_BELL.value(), SoundEvents.AMETHYST_BLOCK_CHIME),
    BellPure(SoundEvents.NOTE_BLOCK_BELL.value(), null),
    Chime(SoundEvents.AMETHYST_BLOCK_CHIME, SoundEvents.NOTE_BLOCK_BELL.value()),
    Pling(SoundEvents.NOTE_BLOCK_PLING.value(), SoundEvents.NOTE_BLOCK_BELL.value()),
    Harp(SoundEvents.NOTE_BLOCK_HARP.value(), null),
    Xylophone(SoundEvents.NOTE_BLOCK_XYLOPHONE.value(), SoundEvents.NOTE_BLOCK_BELL.value()),
    Chime2(SoundEvents.NOTE_BLOCK_CHIME.value(), null),
    CowBell(SoundEvents.NOTE_BLOCK_COW_BELL.value(), null),
    Bass(SoundEvents.NOTE_BLOCK_BASS.value(), null),
    Flute(SoundEvents.NOTE_BLOCK_FLUTE.value(), null),
    Guitar(SoundEvents.NOTE_BLOCK_GUITAR.value(), null),
    IronXylophone(SoundEvents.NOTE_BLOCK_IRON_XYLOPHONE.value(), SoundEvents.NOTE_BLOCK_BELL.value()),
    Orb(SoundEvents.EXPERIENCE_ORB_PICKUP, null),
    ArrowHit(SoundEvents.ARROW_HIT_PLAYER, null),
    Toast(SoundEvents.UI_TOAST_IN, null),
    Button(SoundEvents.UI_BUTTON_CLICK.value(), null),
    EndermanTeleport(SoundEvents.ENDERMAN_TELEPORT, null),
    AmethystBreak(SoundEvents.AMETHYST_BLOCK_BREAK, null),
    AmethystPlace(SoundEvents.AMETHYST_BLOCK_PLACE, null),
    Tripwire(SoundEvents.TRIPWIRE_ATTACH, null),
    BellBlock(SoundEvents.BELL_BLOCK, null),
    Anvil(SoundEvents.ANVIL_LAND, null)
;

    public final SoundEvent nO;

    public final SoundEvent nP;

    private static EnemyAlertSound[] nQ;

    public static boolean $skidonion$907171644;

    private EnemyAlertSound(SoundEvent event, SoundEvent second) {
        this.nO = event;
        this.nP = second;
    }

    static {
        NativeLoader.___(446, EnemyAlertSound.class);
        NativeRegistration.___446_40(EnemyAlertSound.class);
    }

    private static native Object bI(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.EnemyAlertSound[] bH();
}
