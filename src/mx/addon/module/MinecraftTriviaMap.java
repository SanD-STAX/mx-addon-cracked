/*
 * [去混淆] 原类: a.a.a.b.a.a.b.x
 * [去混淆] 新类: mx.addon.module.MinecraftTriviaMap
 * [去混淆] 运行语义名: MinecraftTriviaMap（module；依据: HashMap of Minecraft trivia questions/answers initialized in constructor）
 * [去混淆] 角色: 模块包辅助类（非 Module 子类）
 */
package mx.addon.module;

import java.util.HashMap;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

class MinecraftTriviaMap extends HashMap {

    public static boolean $skidonion$2074171443;

    MinecraftTriviaMap() {
        this.put((String) "红石火把", (String) "15");
        this.put((String) "猪被闪电", (String) "僵尸猪人");
        this.put((String) "小箱子能", (String) "27");
        this.put((String) "开服年份", (String) "2020");
        this.put((String) "定位末地遗迹", (String) "0");
        this.put((String) "爬行者被闪电", (String) "高压爬行者");
        this.put((String) "大箱子能", (String) "54");
        this.put((String) "羊驼会主动", (String) "不会");
        this.put((String) "无限水", (String) "3");
        this.put((String) "挖掘速度最快", (String) "金镐");
        this.put((String) "凋灵死后", (String) "下界之星");
        this.put((String) "苦力怕的官方", (String) "爬行者");
        this.put((String) "南瓜的生长", (String) "不需要");
        this.put((String) "定位末地", (String) "0");
    }

    static {
        NativeLoader.___(288, MinecraftTriviaMap.class);
        NativeRegistration.___288_10(MinecraftTriviaMap.class);
    }

    private static native Object a(char var0);
}
