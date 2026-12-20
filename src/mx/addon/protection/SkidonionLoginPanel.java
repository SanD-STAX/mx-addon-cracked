/*
 * [去混淆] 原类: skidonion.ZZovm.G
 * [去混淆] 新类: mx.addon.protection.SkidonionLoginPanel
 * [去混淆] 角色: SkidonionLoginPanel - Swing 登录/授权面板，native db() 阻塞等待登录结果
 */
package mx.addon.protection;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.util.ResourceBundle;
import java.util.concurrent.ExecutorService;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class SkidonionLoginPanel extends JPanel {
   private final ResourceBundle pE;
   private final JFrame pF;
   private PipedInputStream pG;
   private PipedOutputStream pH;
   private boolean pI;
   private static ExecutorService pJ;
   private JLabel pK;
   private JTextField pL;
   private JLabel pM;
   private JPasswordField pN;
   private JButton pO;
   private JLabel pP;
   private JLabel pQ;
   private JLabel pR;

   public SkidonionLoginPanel(JFrame var1) {
      this.pF = var1;
      this.pE = ResourceBundle.getBundle("tech.skidonion.verification.lang");
      this.do_();
      this.da();
   }

   private native void da();

   public native int db();

   private native void dc(ActionEvent var1);

   private native void dd();

   private native void de(MouseEvent var1);

   private native void df(MouseEvent var1);

   private native void dg(MouseEvent var1);

   private native void dh(MouseEvent var1);

   private native void di(MouseEvent var1);

   private native void dj(MouseEvent var1);

   private native void dk(MouseEvent var1);

   private native void dl(MouseEvent var1);

   private native void dm(MouseEvent var1);

   private native void dn(KeyEvent var1);

   private native void do_();

   static {
      NativeLoader.___(508, SkidonionLoginPanel.class);
      NativeRegistration.___508_280(SkidonionLoginPanel.class);
   }

    // [native-parity] restored native declarations (missing in src, present in original class)
    private native void dp(java.awt.event.ActionEvent var0);
    private static native java.lang.Thread dq(java.lang.Runnable var0);
    static native void dr(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.KeyEvent var1);
    static native void ds(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dt(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void du(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dv(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dw(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dx(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dy(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dz(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
    static native void dA(mx.addon.protection.SkidonionLoginPanel var0, java.awt.event.MouseEvent var1);
}
