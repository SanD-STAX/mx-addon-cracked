/*
 * [去混淆] 原类: a.a.a.b.a.a.h.H
 * [去混淆] 新类: mx.addon.module.AutoCrystalPlusPage
 * [去混淆] 枚举语义名: AutoCrystalPlusPage（设置标签: Page）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public enum AutoCrystalPlusPage {

   fD,
   fI,
   fK,
   fE,
   fG,
   fJ,
   fF,
   fH,
   fB,
   fC,
   fA;

   private static AutoCrystalPlusPage[] fL;
   public static boolean $skidonion$915853164;

   private AutoCrystalPlusPage() {
   }

   static {
      NativeLoader.___(191, AutoCrystalPlusPage.class);
      NativeRegistration.___191_40(AutoCrystalPlusPage.class);
   }

   private static native Object aj(char var0);

    // [native-parity] restored native declarations (missing in src, present in original class)
    private static native mx.addon.module.AutoCrystalPlusPage[] ai();
}
