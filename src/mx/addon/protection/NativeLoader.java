/*
 * [去混淆] 原类: skidonion.ZZovm.___
 * [去混淆] 新类: mx.addon.protection.NativeLoader
 * [去混淆] 角色: NativeLoader - XOR-1/多态伪装 .diy、临时文件落盘、System.load 与 native 注册入口
 */
package mx.addon.protection;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class NativeLoader {

    public static native void ___(int var0, Class<?> var1);

    static {
        System.out.println("[skidonion] loading native library...");
        String osName = System.getProperty("os.name").toLowerCase();
        String platform = System.getProperty("os.arch").toLowerCase();
        StringBuilder libName = new StringBuilder("PhantomShieldX");
        if (platform.contains("x86_64") || platform.contains("amd64")) {
            libName.append("64");
        } else if (platform.contains("aarch64")) {
            libName.append("ARM64");
        } else if (platform.contains("x86")) {
            libName.append("32");
        }
        if (osName.contains("nix") || osName.contains("nux") || osName.contains("aix")) {
            libName.insert(0, "lib");
            libName.append(".so");
        } else if (osName.contains("win")) {
            libName.append(".diy");
        } else if (osName.contains("mac")) {
            libName.insert(0, "lib");
            libName.append(".dylib");
        } else {
            libName.insert(0, "lib");
            libName.append(".so");
        }
        int pkgIndex = NativeLoader.class.getName().lastIndexOf(".");
        String pkgName = NativeLoader.class.getName().substring(0, pkgIndex).replace(".", "/");
        String libFileName = String.format("/%s/%s", pkgName, libName);
        File libFile;
        try {
            libFile = File.createTempFile("lib", ".zip");
            libFile.deleteOnExit();
            if (!libFile.exists()) {
                throw new IOException();
            }
        } catch (IOException var23) {
            throw new UnsatisfiedLinkError("Failed to create temp file");
        }
        byte[] arrayOfByte = new byte[2048];
        try {
            InputStream inputStream = NativeLoader.class.getResourceAsStream(libFileName);
            if (inputStream == null) {
                throw new UnsatisfiedLinkError(String.format("Failed to open lib file: %s", libFileName));
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(libFile);
                try {
                    boolean dirty = libName.toString().endsWith(".diy");
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    byte[] buffer = new byte[1024];
                    int size;
                    while ((size = inputStream.read(buffer)) != -1) {
                        baos.write(buffer, 0, size);
                    }
                    byte[] barr = baos.toByteArray();
                    if (dirty) {
                        int l = Math.min(1024, barr.length);
                        for (int i = 0; i < l; i++) {
                            barr[i] = (byte) (barr[i] ^ 1);
                        }
                    }
                    fileOutputStream.write(barr);
                    if (dirty) {
                        Random random = new Random();
                        for (int i = 0; i < 100; i++) {
                            fileOutputStream.write(("TXT" + random.nextInt(100) + "\n").getBytes(StandardCharsets.UTF_8));
                        }
                        ZipOutputStream zos = new ZipOutputStream(fileOutputStream);
                        zos.putNextEntry(new ZipEntry("data.txt"));
                        for (int i = 0; i < 100; i++) {
                            zos.write(("DIY" + random.nextInt(100) + "\n").getBytes(StandardCharsets.UTF_8));
                        }
                        zos.closeEntry();
                        zos.close();
                    }
                    fileOutputStream.close();
                } catch (Throwable var20) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable var19) {
                        var20.addSuppressed(var19);
                    }
                    throw var20;
                }
                inputStream.close();
            } catch (Throwable var21) {
                try {
                    inputStream.close();
                } catch (Throwable var18) {
                    var21.addSuppressed(var18);
                }
                throw var21;
            }
        } catch (IOException var22) {
            throw new UnsatisfiedLinkError(String.format("Failed to copy file: %s", var22.getMessage()));
        }
        System.load(libFile.getAbsolutePath());
    }

   /**
    * 运行时由 native 层动态生成的注册辅助类。
    * 原始类文件中不存在；此处按全部调用点生成静态分析桩。
    */
   public static class NativeRegistration {
      public static void ___0_40(Class<?> clazz) { }
      public static void ___100_10(Class<?> clazz) { }
      public static void ___101_50(Class<?> clazz) { }
      public static void ___102_10(Class<?> clazz) { }
      public static void ___103_10(Class<?> clazz) { }
      public static void ___104_00(Class<?> clazz) { }
      public static void ___105_10(Class<?> clazz) { }
      public static void ___106_20(Class<?> clazz) { }
      public static void ___107_100(Class<?> clazz) { }
      public static void ___108_40(Class<?> clazz) { }
      public static void ___109_40(Class<?> clazz) { }
      public static void ___10_00(Class<?> clazz) { }
      public static void ___110_50(Class<?> clazz) { }
      public static void ___111_40(Class<?> clazz) { }
      public static void ___112_60(Class<?> clazz) { }
      public static void ___113_20(Class<?> clazz) { }
      public static void ___114_00(Class<?> clazz) { }
      public static void ___115_00(Class<?> clazz) { }
      public static void ___116_30(Class<?> clazz) { }
      public static void ___117_40(Class<?> clazz) { }
      public static void ___118_00(Class<?> clazz) { }
      public static void ___119_10(Class<?> clazz) { }
      public static void ___11_00(Class<?> clazz) { }
      public static void ___120_40(Class<?> clazz) { }
      public static void ___121_00(Class<?> clazz) { }
      public static void ___122_00(Class<?> clazz) { }
      public static void ___123_10(Class<?> clazz) { }
      public static void ___124_40(Class<?> clazz) { }
      public static void ___125_400(Class<?> clazz) { }
      public static void ___126_200(Class<?> clazz) { }
      public static void ___127_10(Class<?> clazz) { }
      public static void ___128_50(Class<?> clazz) { }
      public static void ___129_40(Class<?> clazz) { }
      public static void ___12_40(Class<?> clazz) { }
      public static void ___130_40(Class<?> clazz) { }
      public static void ___131_170(Class<?> clazz) { }
      public static void ___132_10(Class<?> clazz) { }
      public static void ___133_00(Class<?> clazz) { }
      public static void ___134_70(Class<?> clazz) { }
      public static void ___135_10(Class<?> clazz) { }
      public static void ___136_00(Class<?> clazz) { }
      public static void ___137_00(Class<?> clazz) { }
      public static void ___138_10(Class<?> clazz) { }
      public static void ___139_10(Class<?> clazz) { }
      public static void ___13_40(Class<?> clazz) { }
      public static void ___140_40(Class<?> clazz) { }
      public static void ___141_40(Class<?> clazz) { }
      public static void ___142_150(Class<?> clazz) { }
      public static void ___143_200(Class<?> clazz) { }
      public static void ___144_40(Class<?> clazz) { }
      public static void ___145_00(Class<?> clazz) { }
      public static void ___146_30(Class<?> clazz) { }
      public static void ___147_20(Class<?> clazz) { }
      public static void ___148_10(Class<?> clazz) { }
      public static void ___149_10(Class<?> clazz) { }
      public static void ___14_40(Class<?> clazz) { }
      public static void ___150_60(Class<?> clazz) { }
      public static void ___151_10(Class<?> clazz) { }
      public static void ___152_470(Class<?> clazz) { }
      public static void ___153_40(Class<?> clazz) { }
      public static void ___154_10(Class<?> clazz) { }
      public static void ___155_50(Class<?> clazz) { }
      public static void ___156_40(Class<?> clazz) { }
      public static void ___157_150(Class<?> clazz) { }
      public static void ___158_40(Class<?> clazz) { }
      public static void ___159_10(Class<?> clazz) { }
      public static void ___15_10(Class<?> clazz) { }
      public static void ___160_40(Class<?> clazz) { }
      public static void ___161_20(Class<?> clazz) { }
      public static void ___162_10(Class<?> clazz) { }
      public static void ___163_40(Class<?> clazz) { }
      public static void ___164_20(Class<?> clazz) { }
      public static void ___165_10(Class<?> clazz) { }
      public static void ___166_50(Class<?> clazz) { }
      public static void ___167_30(Class<?> clazz) { }
      public static void ___168_00(Class<?> clazz) { }
      public static void ___169_60(Class<?> clazz) { }
      public static void ___16_10(Class<?> clazz) { }
      public static void ___170_10(Class<?> clazz) { }
      public static void ___171_10(Class<?> clazz) { }
      public static void ___172_40(Class<?> clazz) { }
      public static void ___173_40(Class<?> clazz) { }
      public static void ___174_40(Class<?> clazz) { }
      public static void ___175_00(Class<?> clazz) { }
      public static void ___176_170(Class<?> clazz) { }
      public static void ___177_70(Class<?> clazz) { }
      public static void ___178_10(Class<?> clazz) { }
      public static void ___179_100(Class<?> clazz) { }
      public static void ___17_00(Class<?> clazz) { }
      public static void ___180_40(Class<?> clazz) { }
      public static void ___181_10(Class<?> clazz) { }
      public static void ___182_10(Class<?> clazz) { }
      public static void ___183_10(Class<?> clazz) { }
      public static void ___184_00(Class<?> clazz) { }
      public static void ___185_40(Class<?> clazz) { }
      public static void ___186_40(Class<?> clazz) { }
      public static void ___187_40(Class<?> clazz) { }
      public static void ___188_40(Class<?> clazz) { }
      public static void ___189_10(Class<?> clazz) { }
      public static void ___18_40(Class<?> clazz) { }
      public static void ___190_00(Class<?> clazz) { }
      public static void ___191_40(Class<?> clazz) { }
      public static void ___192_10(Class<?> clazz) { }
      public static void ___193_40(Class<?> clazz) { }
      public static void ___194_40(Class<?> clazz) { }
      public static void ___195_40(Class<?> clazz) { }
      public static void ___196_40(Class<?> clazz) { }
      public static void ___197_40(Class<?> clazz) { }
      public static void ___198_40(Class<?> clazz) { }
      public static void ___199_10(Class<?> clazz) { }
      public static void ___19_40(Class<?> clazz) { }
      public static void ___1_10(Class<?> clazz) { }
      public static void ___200_70(Class<?> clazz) { }
      public static void ___201_40(Class<?> clazz) { }
      public static void ___202_90(Class<?> clazz) { }
      public static void ___203_20(Class<?> clazz) { }
      public static void ___204_60(Class<?> clazz) { }
      public static void ___205_10(Class<?> clazz) { }
      public static void ___206_00(Class<?> clazz) { }
      public static void ___207_40(Class<?> clazz) { }
      public static void ___208_40(Class<?> clazz) { }
      public static void ___209_10(Class<?> clazz) { }
      public static void ___20_10(Class<?> clazz) { }
      public static void ___210_70(Class<?> clazz) { }
      public static void ___211_00(Class<?> clazz) { }
      public static void ___212_00(Class<?> clazz) { }
      public static void ___213_40(Class<?> clazz) { }
      public static void ___214_20(Class<?> clazz) { }
      public static void ___215_40(Class<?> clazz) { }
      public static void ___216_00(Class<?> clazz) { }
      public static void ___217_40(Class<?> clazz) { }
      public static void ___218_10(Class<?> clazz) { }
      public static void ___219_00(Class<?> clazz) { }
      public static void ___21_40(Class<?> clazz) { }
      public static void ___220_40(Class<?> clazz) { }
      public static void ___221_10(Class<?> clazz) { }
      public static void ___222_50(Class<?> clazz) { }
      public static void ___223_10(Class<?> clazz) { }
      public static void ___224_40(Class<?> clazz) { }
      public static void ___225_00(Class<?> clazz) { }
      public static void ___226_40(Class<?> clazz) { }
      public static void ___227_60(Class<?> clazz) { }
      public static void ___228_690(Class<?> clazz) { }
      public static void ___229_10(Class<?> clazz) { }
      public static void ___22_70(Class<?> clazz) { }
      public static void ___230_30(Class<?> clazz) { }
      public static void ___231_10(Class<?> clazz) { }
      public static void ___232_70(Class<?> clazz) { }
      public static void ___233_10(Class<?> clazz) { }
      public static void ___234_20(Class<?> clazz) { }
      public static void ___235_40(Class<?> clazz) { }
      public static void ___236_450(Class<?> clazz) { }
      public static void ___237_110(Class<?> clazz) { }
      public static void ___238_350(Class<?> clazz) { }
      public static void ___239_40(Class<?> clazz) { }
      public static void ___23_40(Class<?> clazz) { }
      public static void ___240_10(Class<?> clazz) { }
      public static void ___241_40(Class<?> clazz) { }
      public static void ___242_150(Class<?> clazz) { }
      public static void ___243_40(Class<?> clazz) { }
      public static void ___244_00(Class<?> clazz) { }
      public static void ___245_40(Class<?> clazz) { }
      public static void ___246_770(Class<?> clazz) { }
      public static void ___247_20(Class<?> clazz) { }
      public static void ___248_60(Class<?> clazz) { }
      public static void ___249_00(Class<?> clazz) { }
      public static void ___24_10(Class<?> clazz) { }
      public static void ___250_50(Class<?> clazz) { }
      public static void ___251_10(Class<?> clazz) { }
      public static void ___252_40(Class<?> clazz) { }
      public static void ___253_00(Class<?> clazz) { }
      public static void ___254_10(Class<?> clazz) { }
      public static void ___255_30(Class<?> clazz) { }
      public static void ___256_10(Class<?> clazz) { }
      public static void ___257_50(Class<?> clazz) { }
      public static void ___258_40(Class<?> clazz) { }
      public static void ___259_60(Class<?> clazz) { }
      public static void ___25_00(Class<?> clazz) { }
      public static void ___260_230(Class<?> clazz) { }
      public static void ___261_40(Class<?> clazz) { }
      public static void ___262_40(Class<?> clazz) { }
      public static void ___263_40(Class<?> clazz) { }
      public static void ___264_50(Class<?> clazz) { }
      public static void ___265_40(Class<?> clazz) { }
      public static void ___266_00(Class<?> clazz) { }
      public static void ___267_00(Class<?> clazz) { }
      public static void ___268_40(Class<?> clazz) { }
      public static void ___269_40(Class<?> clazz) { }
      public static void ___26_10(Class<?> clazz) { }
      public static void ___270_40(Class<?> clazz) { }
      public static void ___271_40(Class<?> clazz) { }
      public static void ___272_40(Class<?> clazz) { }
      public static void ___273_40(Class<?> clazz) { }
      public static void ___274_40(Class<?> clazz) { }
      public static void ___275_40(Class<?> clazz) { }
      public static void ___276_00(Class<?> clazz) { }
      public static void ___277_40(Class<?> clazz) { }
      public static void ___278_40(Class<?> clazz) { }
      public static void ___279_10(Class<?> clazz) { }
      public static void ___27_40(Class<?> clazz) { }
      public static void ___280_00(Class<?> clazz) { }
      public static void ___281_60(Class<?> clazz) { }
      public static void ___282_40(Class<?> clazz) { }
      public static void ___283_00(Class<?> clazz) { }
      public static void ___284_20(Class<?> clazz) { }
      public static void ___285_20(Class<?> clazz) { }
      public static void ___286_00(Class<?> clazz) { }
      public static void ___287_10(Class<?> clazz) { }
      public static void ___288_10(Class<?> clazz) { }
      public static void ___289_40(Class<?> clazz) { }
      public static void ___28_40(Class<?> clazz) { }
      public static void ___290_40(Class<?> clazz) { }
      public static void ___291_40(Class<?> clazz) { }
      public static void ___292_10(Class<?> clazz) { }
      public static void ___293_40(Class<?> clazz) { }
      public static void ___294_200(Class<?> clazz) { }
      public static void ___295_40(Class<?> clazz) { }
      public static void ___296_00(Class<?> clazz) { }
      public static void ___297_30(Class<?> clazz) { }
      public static void ___298_00(Class<?> clazz) { }
      public static void ___299_60(Class<?> clazz) { }
      public static void ___29_00(Class<?> clazz) { }
      public static void ___2_40(Class<?> clazz) { }
      public static void ___300_00(Class<?> clazz) { }
      public static void ___301_40(Class<?> clazz) { }
      public static void ___302_10(Class<?> clazz) { }
      public static void ___303_40(Class<?> clazz) { }
      public static void ___304_40(Class<?> clazz) { }
      public static void ___305_00(Class<?> clazz) { }
      public static void ___306_10(Class<?> clazz) { }
      public static void ___307_40(Class<?> clazz) { }
      public static void ___308_10(Class<?> clazz) { }
      public static void ___309_40(Class<?> clazz) { }
      public static void ___30_40(Class<?> clazz) { }
      public static void ___310_50(Class<?> clazz) { }
      public static void ___311_00(Class<?> clazz) { }
      public static void ___312_40(Class<?> clazz) { }
      public static void ___313_340(Class<?> clazz) { }
      public static void ___314_20(Class<?> clazz) { }
      public static void ___315_60(Class<?> clazz) { }
      public static void ___316_10(Class<?> clazz) { }
      public static void ___317_70(Class<?> clazz) { }
      public static void ___318_40(Class<?> clazz) { }
      public static void ___319_10(Class<?> clazz) { }
      public static void ___31_110(Class<?> clazz) { }
      public static void ___320_10(Class<?> clazz) { }
      public static void ___321_40(Class<?> clazz) { }
      public static void ___322_50(Class<?> clazz) { }
      public static void ___323_00(Class<?> clazz) { }
      public static void ___324_360(Class<?> clazz) { }
      public static void ___325_10(Class<?> clazz) { }
      public static void ___326_00(Class<?> clazz) { }
      public static void ___327_00(Class<?> clazz) { }
      public static void ___328_90(Class<?> clazz) { }
      public static void ___329_10(Class<?> clazz) { }
      public static void ___32_40(Class<?> clazz) { }
      public static void ___330_40(Class<?> clazz) { }
      public static void ___331_10(Class<?> clazz) { }
      public static void ___332_10(Class<?> clazz) { }
      public static void ___333_40(Class<?> clazz) { }
      public static void ___334_10(Class<?> clazz) { }
      public static void ___335_180(Class<?> clazz) { }
      public static void ___336_00(Class<?> clazz) { }
      public static void ___337_10(Class<?> clazz) { }
      public static void ___338_10(Class<?> clazz) { }
      public static void ___339_00(Class<?> clazz) { }
      public static void ___33_10(Class<?> clazz) { }
      public static void ___340_10(Class<?> clazz) { }
      public static void ___341_40(Class<?> clazz) { }
      public static void ___342_60(Class<?> clazz) { }
      public static void ___343_200(Class<?> clazz) { }
      public static void ___344_10(Class<?> clazz) { }
      public static void ___345_40(Class<?> clazz) { }
      public static void ___346_40(Class<?> clazz) { }
      public static void ___347_10(Class<?> clazz) { }
      public static void ___348_90(Class<?> clazz) { }
      public static void ___349_40(Class<?> clazz) { }
      public static void ___34_10(Class<?> clazz) { }
      public static void ___350_00(Class<?> clazz) { }
      public static void ___351_40(Class<?> clazz) { }
      public static void ___352_40(Class<?> clazz) { }
      public static void ___353_10(Class<?> clazz) { }
      public static void ___354_40(Class<?> clazz) { }
      public static void ___355_10(Class<?> clazz) { }
      public static void ___356_170(Class<?> clazz) { }
      public static void ___357_10(Class<?> clazz) { }
      public static void ___358_40(Class<?> clazz) { }
      public static void ___359_40(Class<?> clazz) { }
      public static void ___35_10(Class<?> clazz) { }
      public static void ___360_20(Class<?> clazz) { }
      public static void ___361_40(Class<?> clazz) { }
      public static void ___362_40(Class<?> clazz) { }
      public static void ___363_60(Class<?> clazz) { }
      public static void ___364_10(Class<?> clazz) { }
      public static void ___365_10(Class<?> clazz) { }
      public static void ___366_10(Class<?> clazz) { }
      public static void ___367_00(Class<?> clazz) { }
      public static void ___368_10(Class<?> clazz) { }
      public static void ___369_40(Class<?> clazz) { }
      public static void ___36_10(Class<?> clazz) { }
      public static void ___370_40(Class<?> clazz) { }
      public static void ___371_40(Class<?> clazz) { }
      public static void ___372_40(Class<?> clazz) { }
      public static void ___373_40(Class<?> clazz) { }
      public static void ___374_10(Class<?> clazz) { }
      public static void ___375_40(Class<?> clazz) { }
      public static void ___376_10(Class<?> clazz) { }
      public static void ___377_40(Class<?> clazz) { }
      public static void ___378_40(Class<?> clazz) { }
      public static void ___379_00(Class<?> clazz) { }
      public static void ___37_40(Class<?> clazz) { }
      public static void ___380_10(Class<?> clazz) { }
      public static void ___381_670(Class<?> clazz) { }
      public static void ___382_10(Class<?> clazz) { }
      public static void ___383_10(Class<?> clazz) { }
      public static void ___384_40(Class<?> clazz) { }
      public static void ___385_10(Class<?> clazz) { }
      public static void ___386_60(Class<?> clazz) { }
      public static void ___387_170(Class<?> clazz) { }
      public static void ___388_20(Class<?> clazz) { }
      public static void ___389_00(Class<?> clazz) { }
      public static void ___38_00(Class<?> clazz) { }
      public static void ___390_40(Class<?> clazz) { }
      public static void ___391_260(Class<?> clazz) { }
      public static void ___392_40(Class<?> clazz) { }
      public static void ___393_10(Class<?> clazz) { }
      public static void ___394_20(Class<?> clazz) { }
      public static void ___395_40(Class<?> clazz) { }
      public static void ___396_40(Class<?> clazz) { }
      public static void ___397_130(Class<?> clazz) { }
      public static void ___398_40(Class<?> clazz) { }
      public static void ___399_200(Class<?> clazz) { }
      public static void ___39_10(Class<?> clazz) { }
      public static void ___3_00(Class<?> clazz) { }
      public static void ___400_10(Class<?> clazz) { }
      public static void ___401_00(Class<?> clazz) { }
      public static void ___402_00(Class<?> clazz) { }
      public static void ___403_10(Class<?> clazz) { }
      public static void ___404_20(Class<?> clazz) { }
      public static void ___405_40(Class<?> clazz) { }
      public static void ___406_40(Class<?> clazz) { }
      public static void ___407_60(Class<?> clazz) { }
      public static void ___408_40(Class<?> clazz) { }
      public static void ___409_00(Class<?> clazz) { }
      public static void ___40_00(Class<?> clazz) { }
      public static void ___410_40(Class<?> clazz) { }
      public static void ___411_40(Class<?> clazz) { }
      public static void ___412_00(Class<?> clazz) { }
      public static void ___413_40(Class<?> clazz) { }
      public static void ___414_50(Class<?> clazz) { }
      public static void ___415_40(Class<?> clazz) { }
      public static void ___416_40(Class<?> clazz) { }
      public static void ___417_10(Class<?> clazz) { }
      public static void ___418_10(Class<?> clazz) { }
      public static void ___419_40(Class<?> clazz) { }
      public static void ___41_00(Class<?> clazz) { }
      public static void ___420_40(Class<?> clazz) { }
      public static void ___421_60(Class<?> clazz) { }
      public static void ___422_00(Class<?> clazz) { }
      public static void ___423_10(Class<?> clazz) { }
      public static void ___424_90(Class<?> clazz) { }
      public static void ___425_10(Class<?> clazz) { }
      public static void ___426_230(Class<?> clazz) { }
      public static void ___427_40(Class<?> clazz) { }
      public static void ___428_200(Class<?> clazz) { }
      public static void ___429_10(Class<?> clazz) { }
      public static void ___42_590(Class<?> clazz) { }
      public static void ___430_00(Class<?> clazz) { }
      public static void ___431_170(Class<?> clazz) { }
      public static void ___432_10(Class<?> clazz) { }
      public static void ___433_10(Class<?> clazz) { }
      public static void ___434_10(Class<?> clazz) { }
      public static void ___435_00(Class<?> clazz) { }
      public static void ___436_40(Class<?> clazz) { }
      public static void ___437_10(Class<?> clazz) { }
      public static void ___438_20(Class<?> clazz) { }
      public static void ___439_40(Class<?> clazz) { }
      public static void ___43_940(Class<?> clazz) { }
      public static void ___440_60(Class<?> clazz) { }
      public static void ___441_40(Class<?> clazz) { }
      public static void ___442_40(Class<?> clazz) { }
      public static void ___443_10(Class<?> clazz) { }
      public static void ___444_50(Class<?> clazz) { }
      public static void ___445_40(Class<?> clazz) { }
      public static void ___446_40(Class<?> clazz) { }
      public static void ___447_10(Class<?> clazz) { }
      public static void ___448_40(Class<?> clazz) { }
      public static void ___449_00(Class<?> clazz) { }
      public static void ___44_40(Class<?> clazz) { }
      public static void ___450_40(Class<?> clazz) { }
      public static void ___451_60(Class<?> clazz) { }
      public static void ___452_40(Class<?> clazz) { }
      public static void ___453_340(Class<?> clazz) { }
      public static void ___454_90(Class<?> clazz) { }
      public static void ___455_00(Class<?> clazz) { }
      public static void ___456_40(Class<?> clazz) { }
      public static void ___457_00(Class<?> clazz) { }
      public static void ___458_40(Class<?> clazz) { }
      public static void ___459_40(Class<?> clazz) { }
      public static void ___45_190(Class<?> clazz) { }
      public static void ___460_100(Class<?> clazz) { }
      public static void ___461_40(Class<?> clazz) { }
      public static void ___462_60(Class<?> clazz) { }
      public static void ___463_40(Class<?> clazz) { }
      public static void ___464_10(Class<?> clazz) { }
      public static void ___465_40(Class<?> clazz) { }
      public static void ___466_40(Class<?> clazz) { }
      public static void ___467_30(Class<?> clazz) { }
      public static void ___468_10(Class<?> clazz) { }
      public static void ___469_40(Class<?> clazz) { }
      public static void ___46_200(Class<?> clazz) { }
      public static void ___470_00(Class<?> clazz) { }
      public static void ___471_00(Class<?> clazz) { }
      public static void ___472_00(Class<?> clazz) { }
      public static void ___473_40(Class<?> clazz) { }
      public static void ___474_10(Class<?> clazz) { }
      public static void ___475_40(Class<?> clazz) { }
      public static void ___476_100(Class<?> clazz) { }
      public static void ___477_40(Class<?> clazz) { }
      public static void ___478_40(Class<?> clazz) { }
      public static void ___479_40(Class<?> clazz) { }
      public static void ___47_10(Class<?> clazz) { }
      public static void ___480_180(Class<?> clazz) { }
      public static void ___481_180(Class<?> clazz) { }
      public static void ___483_310(Class<?> clazz) { }
      public static void ___484_200(Class<?> clazz) { }
      public static void ___485_100(Class<?> clazz) { }
      public static void ___486_100(Class<?> clazz) { }
      public static void ___488_60(Class<?> clazz) { }
      public static void ___489_70(Class<?> clazz) { }
      public static void ___48_40(Class<?> clazz) { }
      public static void ___490_420(Class<?> clazz) { }
      public static void ___491_320(Class<?> clazz) { }
      public static void ___492_60(Class<?> clazz) { }
      public static void ___493_320(Class<?> clazz) { }
      public static void ___494_140(Class<?> clazz) { }
      public static void ___495_40(Class<?> clazz) { }
      public static void ___496_50(Class<?> clazz) { }
      public static void ___498_100(Class<?> clazz) { }
      public static void ___499_50(Class<?> clazz) { }
      public static void ___49_290(Class<?> clazz) { }
      public static void ___4_20(Class<?> clazz) { }
      public static void ___501_20(Class<?> clazz) { }
      public static void ___502_70(Class<?> clazz) { }
      public static void ___503_20(Class<?> clazz) { }
      public static void ___508_280(Class<?> clazz) { }
      public static void ___509_10(Class<?> clazz) { }
      public static void ___50_00(Class<?> clazz) { }
      public static void ___510_10(Class<?> clazz) { }
      public static void ___511_20(Class<?> clazz) { }
      public static void ___512_30(Class<?> clazz) { }
      public static void ___513_20(Class<?> clazz) { }
      public static void ___514_100(Class<?> clazz) { }
      public static void ___515_70(Class<?> clazz) { }
      public static void ___516_3580(Class<?> clazz) { }
      public static void ___51_40(Class<?> clazz) { }
      public static void ___52_10(Class<?> clazz) { }
      public static void ___53_190(Class<?> clazz) { }
      public static void ___54_10(Class<?> clazz) { }
      public static void ___55_40(Class<?> clazz) { }
      public static void ___56_360(Class<?> clazz) { }
      public static void ___57_10(Class<?> clazz) { }
      public static void ___58_40(Class<?> clazz) { }
      public static void ___59_10(Class<?> clazz) { }
      public static void ___5_40(Class<?> clazz) { }
      public static void ___60_40(Class<?> clazz) { }
      public static void ___61_10(Class<?> clazz) { }
      public static void ___62_00(Class<?> clazz) { }
      public static void ___63_20(Class<?> clazz) { }
      public static void ___64_20(Class<?> clazz) { }
      public static void ___65_10(Class<?> clazz) { }
      public static void ___66_40(Class<?> clazz) { }
      public static void ___67_10(Class<?> clazz) { }
      public static void ___68_40(Class<?> clazz) { }
      public static void ___69_390(Class<?> clazz) { }
      public static void ___6_40(Class<?> clazz) { }
      public static void ___70_10(Class<?> clazz) { }
      public static void ___71_20(Class<?> clazz) { }
      public static void ___72_40(Class<?> clazz) { }
      public static void ___73_00(Class<?> clazz) { }
      public static void ___74_40(Class<?> clazz) { }
      public static void ___75_190(Class<?> clazz) { }
      public static void ___76_40(Class<?> clazz) { }
      public static void ___77_20(Class<?> clazz) { }
      public static void ___78_00(Class<?> clazz) { }
      public static void ___79_40(Class<?> clazz) { }
      public static void ___7_10(Class<?> clazz) { }
      public static void ___80_10(Class<?> clazz) { }
      public static void ___81_00(Class<?> clazz) { }
      public static void ___82_10(Class<?> clazz) { }
      public static void ___83_00(Class<?> clazz) { }
      public static void ___84_00(Class<?> clazz) { }
      public static void ___85_1060(Class<?> clazz) { }
      public static void ___86_100(Class<?> clazz) { }
      public static void ___87_00(Class<?> clazz) { }
      public static void ___88_40(Class<?> clazz) { }
      public static void ___89_40(Class<?> clazz) { }
      public static void ___8_10(Class<?> clazz) { }
      public static void ___90_10(Class<?> clazz) { }
      public static void ___91_00(Class<?> clazz) { }
      public static void ___92_10(Class<?> clazz) { }
      public static void ___93_40(Class<?> clazz) { }
      public static void ___94_40(Class<?> clazz) { }
      public static void ___95_40(Class<?> clazz) { }
      public static void ___96_40(Class<?> clazz) { }
      public static void ___97_10(Class<?> clazz) { }
      public static void ___98_40(Class<?> clazz) { }
      public static void ___99_60(Class<?> clazz) { }
      public static void ___9_10(Class<?> clazz) { }
      public static void ___500_20(Class<?> clazz) { }
      public static void ___505_40(Class<?> clazz) { }
      public static void ___497_00(Class<?> clazz) { }
      public static void ___507_40(Class<?> clazz) { }
      public static void ___506_40(Class<?> clazz) { }
      public static void ___482_50(Class<?> clazz) { }
      public static void ___504_20(Class<?> clazz) { }
      public static void ___487_50(Class<?> clazz) { }
   }
}
