/*
 * [去混淆] 原类: a.a.a.a.b.k.a
 * [去混淆] 新类: mx.addon.hardware.HardwareIdProvider
 * [去混淆] 角色: 手工语义命名
 */
package mx.addon.hardware;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public final class HardwareIdProvider {

    private static volatile String b;

    private static volatile boolean c;

    private static Object a;

    public static boolean $skidonion$1393372699;

    private static String e(String json, String key) {
        String var2 = "\"" + key + "\":";
        int var3 = json.indexOf(var2);
        if (var3 < 0) {
            return null;
        } else {
            var3 += var2.length();
            while (var3 < json.length() && Character.isWhitespace(json.charAt(var3))) {
                var3++;
            }
            if (var3 < json.length() && json.charAt(var3) == '"') {
                var3++;
                StringBuilder var4 = new StringBuilder();
                while (var3 < json.length()) {
                    char var5 = json.charAt(var3);
                    if (var5 == '\\') {
                        if (var3 + 1 < json.length()) {
                            var4.append(json.charAt(var3 + 1));
                        }
                        var3 += 2;
                    } else {
                        if (var5 == '"') {
                            break;
                        }
                        var4.append(var5);
                        var3++;
                    }
                }
                return var4.toString();
            } else {
                return null;
            }
        }
    }

    static {
        NativeLoader.___(320, HardwareIdProvider.class);
        NativeRegistration.___320_10(HardwareIdProvider.class);
    }

    private static native String h(String fingerprint);

    private static native String g(String key, String value);

    private static native boolean f(String value);

    private static String c() {
        String var0;
        try {
            var0 = d();
        } catch (Throwable var8) {
            return (String) "";
        }
        if (var0 != null && !var0.isEmpty()) {
            String[] var1 = new String[] { (String) "MachineGuid", (String) "SmbiosUuid", (String) "BoardSerial", (String) "CpuId", (String) "DiskSerial", (String) "NicMac" };
            StringBuilder var2 = new StringBuilder();
            for (String var6 : var1) {
                String var7 = e(var0, var6);
                if (f(var7)) {
                    if (var2.length() > 0) {
                        var2.append('|');
                    }
                    var2.append(var6).append('=').append(g(var6, var7));
                }
            }
            return var2.length() == 0 ? (String) "" : h(var2.toString());
        } else {
            return (String) "";
        }
    }

    private HardwareIdProvider() {
    }

    public static String a() {
        String var0 = b;
        if (var0 != null) {
            return var0;
        } else {
            synchronized (a) {
                if (b != null) {
                    return b;
                } else {
                    b = c();
                    return b;
                }
            }
        }
    }

    private static String d() throws Exception {
        String var0 = (String) "$ErrorActionPreference='SilentlyContinue';$r=[ordered]@{};$r.MachineGuid=[string](Get-ItemProperty 'HKLM:\\SOFTWARE\\Microsoft\\Cryptography' -Name MachineGuid).MachineGuid;$r.SmbiosUuid=[string](Get-CimInstance Win32_ComputerSystemProduct).UUID;$r.BoardSerial=[string](Get-CimInstance Win32_BaseBoard).SerialNumber;$r.CpuId=[string](Get-CimInstance Win32_Processor | Select-Object -First 1).ProcessorId;$r.DiskSerial=[string](Get-Partition -DriveLetter (Get-Item Env:SystemDrive).Value.TrimEnd(':') | Get-Disk | Select-Object -First 1).SerialNumber;$r.NicMac=[string](Get-CimInstance Win32_NetworkAdapter -Filter 'PhysicalAdapter=True' | Where-Object { $_.MACAddress } | Select-Object -First 1).MACAddress;ConvertTo-Json $r -Compress";
        ProcessBuilder var1 = new ProcessBuilder((String) "powershell", (String) "-NoProfile", (String) "-NonInteractive", (String) "-Command", var0);
        var1.redirectErrorStream(true);
        Process var2 = var1.start();
        ByteArrayOutputStream var3 = new ByteArrayOutputStream();
        try (InputStream var4 = var2.getInputStream()) {
            byte[] var5 = new byte[4096];
            int var6;
            while ((var6 = var4.read(var5)) != -1) {
                var3.write(var5, 0, var6);
            }
        }
        var2.waitFor();
        return var3.toString(StandardCharsets.UTF_8).trim();
    }

    public static void b() {
        if (b == null && !c) {
            c = true;
            Thread var0 = new Thread(() -> {
                try {
                    a();
                } finally {
                    c = false;
                }
            }, (String) "mx-hwid");
            var0.setDaemon(true);
            var0.start();
        }
    }

    private static native Object j(char var0);
}
