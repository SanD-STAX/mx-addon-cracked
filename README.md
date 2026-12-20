# mx-addon 2.1.4 反编译源码整理 / Full-deobf 可运行构建

本目录包含从 `mx-addon-2.1.4-fix.jar` 反编译、去混淆并修复编译后的完整源码树，以及一个可直接放进 Minecraft 1.21.1 + Fabric 运行环境的后向映射成品 jar。

## 当前成果

- `src/`：871 个 `.java` 文件（`mx.addon.*`，29 个包）
  - 已完成全部去混淆、语法修复、类型/引用修复、Mixin 选择器转换，`gradle compileJava` **BUILD SUCCESSFUL**
  - 100 个混淆器生成的 `$SyntheticFiller*` 空壳类已移除
  - 原 native 声明、JNI 方法表、枚举 ordinal/名称/values 顺序、枚举扁平化子类结构均按原 jar 对齐
  - `mx.addon.protection.AuthBridge` 改为纯 Java 桩：`public static int a() { return 1; }`（绕过在线登录/授权校验，反向映射后为 `skidonion.ZZovm.a`）
- `build/mx-addon-2.1.4-full-deobf.jar`：**最终可运行构建**（约 152 MB）
  - 939 个 class（`RemapBack` 将 mod 类名/成员名映射回原始混淆名，Minecraft 引用保持 intermediary）
  - 原始 jar 的全部非 class 资源（原 `fabric.mod.json`、`addon.mixins.json`、`addon.accesswidener`、assets、`skidonion/ZZovm/*` 原生负载、10 个内嵌 `META-INF/jars/*.jar`）
  - 重新按原始 mixin 类名生成 key 的 `mx-addon-refmap.json`
  - 运行期由 native 动态定义的 `skidonion.ZZovm.___.____` 不打包（对应编译期桩 `NativeRegistration` 已丢弃）
- `maps/`：类/包/模块/角色名映射表
- `.toolchain/`：分析、编译修复、原生验证、反向映射工具链（`reverse-map/tool/src/RemapBack.java` 等）

## 构建流程（复现）

前置：JDK 21（`C:/Program Files/Microsoft/jdk-21.0.12.101-hotspot`）、`.toolchain/gradle-8.12`、`libs/`、`resources/` 已就绪。

```bash
# 1) 编译并生成 intermediary 命名空间 jar（含 Mixin refmap / AW）
export JAVA_HOME="C:/Program Files/Microsoft/jdk-21.0.12.101-hotspot"
./.toolchain/gradle-8.12/bin/gradle remapJar
#    -> build/libs/mx-addon-deobf-2.1.4-deobf.jar

# 2) 提取其中的 class 文件到目录
python - <<'PY'
import zipfile, os, shutil
src='build/libs/mx-addon-deobf-2.1.4-deobf.jar'; out='build/remap-classes'
if os.path.isdir(out): shutil.rmtree(out)
z=zipfile.ZipFile(src)
for i in z.infolist():
    if i.filename.endswith('.class'):
        p=os.path.join(out,i.filename); os.makedirs(os.path.dirname(p),exist_ok=True)
        open(p,'wb').write(z.read(i.filename))
PY

# 3) 反向映射（mod 名 -> 原始混淆名，恢复 JNI native 方法表，丢弃运行期桩类）
cd .toolchain/reverse-map
bash tool/remapback.sh \
  "D:/1Project/Deobf/N - mxAddon/build/remap-classes" \
  "D:/1Project/Deobf/N - mxAddon/build/remapback-out" \
  --maps "D:/1Project/Deobf/N - mxAddon/.toolchain/reverse-map/out" \
  --jar "D:/1Project/Deobf/N - mxAddon/build/mx-addon-back-classes.jar" \
  --jni
cd ../..

# 4) 用原始资源 + 重写 key 的 refmap 重新封装最终 jar
python .toolchain/build-notes/assemble_final.py
#    -> build/mx-addon-2.1.4-full-deobf.jar
```

封装规则（`assemble_final.py`）：以 `build/mx-addon-back-classes.jar` 的 939 个 class 为类集合，复制 `mx-addon-2.1.4-fix.jar` 的全部非 class 资源；其中 `mx-addon-refmap.json` 使用 `build/libs/mx-addon-deobf-2.1.4-deobf.jar` 里的 Gradle 生成版，并把外层 key 按 `.toolchain/reverse-map/out/class_map.json` 映射为原始 mixin 类内部名（如 `mx/addon/mixin/LocalPlayerMixin` -> `dev/mx/addon/asm/mixins/xc`）。

若需重算反向映射：`bash .toolchain/reverse-map/scripts/recompute.sh`。注意 `out/` 中还包含 `enum_flat_map.json`、`enum_builder_map.json`、`enum_builder_order.json`、`enum_values_map.json`、`enum_clinit_names.json` 等枚举修复映射文件，重算时不要删除；`enum_position_map.json` 已更新为正确的 ordinal 顺序，可保持重算结果稳定。

## 验证结果（针对最终 jar）

- `gradle compileJava`：BUILD SUCCESSFUL（仅剩 1 条无害的 blaze3d 未映射警告）
- 全部 939 个 class 无重复字段/方法；`Class.forName(..., false)` 939/939 加载通过
- 常量池/字节码引用检查：63,595 条引用中仅 34 条命中外部库父类（fastutil `Char2IntArrayMap.put`、Guava `AbstractIterator`），无 mod/MC 引用缺失
- 原生方法表与原始 jar 对比：缺失类 0、多余 native 0；唯一差异是刻意保留的 `skidonion/ZZovm/a.a()I` Java 桩（另有 114 条 public/private 可见性差异，JNI 按名称+签名绑定，不影响）
- Mixin：107 个配置类全部存在；334 个可重映射选择器全部被重写后的 refmap 覆盖；仅保留原 jar 自带的两处 `remap=false, require=0` 目标（与原行为一致）
- Access Widener：19 条目标在 intermediary 1.21.1 MC jar 中全部存在；`fabric.mod.json` 入口点、icon、10 个内嵌 jar 全部存在
- 枚举：147 个枚举中 145 个可加载（另 2 个在原/final 两侧均因缺外部测试依赖报错）；`values()` 名称/顺序、静态字段赋值与原 jar **0 差异**；`Category` 使用匿名常量子类（`j()` 输出与原 jar 逐一对比一致）
- Native 实测（stub 授权）：`EasingFunction`、`Category`、`FontsStyle`、`PacketFlyType`、`MobType` 等枚举初始化与字段/values 顺序与原 jar 一致；`EasingFunction.f(double)`、`PacketFlyType.g(Vec3,int)` 输出与原 jar 对比一致；`AutoAnchor`/`PlaceRender`/`Potions` 等含 native 静态初始化类加载成功

## 说明与限制

- 2,421 个 native 方法的业务逻辑仍在 Themida 壳内，必须保留原始类名/方法签名与 `skidonion/ZZovm/*` 资源；本构建已按原始名称表恢复。
- 原 jar 的 100 个 `$SyntheticFiller*` 类未被任何 mod 类引用，最终 jar 未打包。
- 原 jar 中 2 处 `@At(..., remap=false, require=0)` 的 Yarn 名称目标按原样保留（原构建同样不会生效）。
- 最终 jar 沿用原始 `fabric.mod.json`（未声明 fabric-api 依赖，但代码引用了 3 个 Fabric API 类，与原 jar 一致；运行时需环境中已有 Fabric API）。
- 源码中仍有大量短混淆方法名/字段名与 `varN` 局部变量名；本构建以“可编译、可运行、名字可回映射”为目标，未做全量语义重命名。

## 追加修复与验证记录

在首版最终 jar 之后继续做了运行时级排查，补充修复如下：

- `NativeInit.register` 恢复第二步 helper 调用：`NativeLoader.___(id, cls)` 后反射调用运行期生成的 `skidonion.ZZovm.___.____.___<id>_<suffix>(cls)`。三个接口（`RaycastFactory`、`SkyboxStarField`、`WindowResizeCallback`）初始化均通过。
- `RemapBack` 的成员改名改为沿完整继承链（父类/接口）按“原方法名+描述符”精确解析，移除按描述符猜测的兜底；修复了继承方法被误改名的问题（例如 `AutoRegearLala.ez.bb()` 曾误映射到子类私有方法）。
- 补齐匿名/未映射类跨包访问：最终 jar 中所有 mod class 设为 `public`，`$SwitchMap$...` 合成字段设为 `public`。
- 新增 `.toolchain/compile-check/scan/LambdaMap.java` 生成的 `out/synthetic_method_map.json`（111 个类 / 1004 个 lambda 方法）：按 invokedynamic /bootstrap 描述符对齐恢复原 jar 的合成 lambda 方法名；`WindowResizeCallback` 的 `lambda$static$1/lambda$static$0` 恢复为原 `b/c`，native helper 可正常 findStatic。
- 源码补回 `NativeMathUtils.O(LineSegment, BlockPos)`（原生 helper 初始化默认 `RaycastFactory` 字段 `a` 所需），`NativeMathUtils` 静态初始化通过。
- 重新生成的修复映射文件（均位于 `.toolchain/reverse-map/out/`）：`enum_flat_map.json`、`enum_builder_map.json`、`enum_builder_order.json`、`enum_values_map.json`、`enum_clinit_names.json`、`synthetic_method_map.json`。若源码有改动，需在重算 map 后重跑：
  `java -cp ".toolchain/compile-check/scan;.toolchain/reverse-map/libs/asm-9.7.1.jar;.toolchain/reverse-map/libs/asm-tree-9.7.1.jar;.toolchain/reverse-map/libs/gson-2.11.0.jar" LambdaMap mx-addon-2.1.4-fix.jar build/remap-classes .toolchain/reverse-map/out/class_map.json .toolchain/reverse-map/out/synthetic_method_map.json`

追加验证（当前最终 jar）：

- `VerifyLoad`：939/939 class 加载通过
- `AccessCheck`：63,093 条引用中剩余 18 处均为 Minecraft 的 Access Widener 目标（或原 jar 同样的直接字段访问），无 mod 跨包访问问题
- `BsmCheck`：3,567 个 MethodHandle / Bootstrap Handle 全部可解析
- `InitAll`（全量静态初始化 + native 注册）：831 个非 mixin 类中 814 通过；剩余 17 个均为测试环境缺少 Satin/Baritone 或未启动 Minecraft Registry/Bootstrap（非 jar 缺陷）
- `ScanDup`：0 重复成员；`CompareNative`：缺失/多余 native 0（仅保留 AuthBridge Java 桩），可见性差异 114（public/private）

## 真实 Fabric 客户端启动验证与后续修复

最终 jar 已用**生产模式 Fabric Loader** 实际启动验证（不是 dev 映射环境）：

- 测试环境：Fabric Loader 0.16.10 + Fabric API 0.116.19+1.21.1（51 个 intermediary 模块 jar）+ 1.21.1 intermediary Minecraft jar，`mods/` 中放入 `build/mx-addon-2.1.4-full-deobf.jar`，通过 `net.fabricmc.loader.impl.launch.knot.KnotClient` 启动（脚本见 `build/fabric-prod/launch.py`，日志见 `build/fabric-prod/run5.log`）。
- 结果：Mixin 子系统初始化成功；`[skidonion] loading native library...` 加载 native 库；入口点 `dev.mx.addon.Addon.onInitialize` 执行完成（ModuleManager/HUD 等模块初始化）；资源包重载（vanilla + fabric-api + mx-addon + satin）、Sound engine 启动、全部贴图 atlas 创建；持续运行到超时被终止且**无崩溃报告**。仅有无网络环境下的 Mojang 会话/公钥请求超时，以及测试用 asset index 版本不匹配的字体警告等环境日志。

启动验证过程中发现并修复：

1. **Mixin selector 修正**（`RefmapCheck` 全量校验 279 条 refmap 映射值，最终 `bad=0`）：
   - `ClientPlayNetworkHandler.sendPacket` → `ClientPacketListener.send`（`AbstractSignEditScreenMixin`、`LocalPlayerMixin` 共 3 处）
   - `NetworkThreadUtils.forceMainThread` → `PacketUtils.ensureRunningOnSameThread`（`ClientPacketListenerMixin` 4 处）
   - `KeyboardInputMixin` 的 `@At(FIELD)` 目标 owner 从父类 `Input;shiftKeyDown` 改为字节码实际 owner `KeyboardInput;shiftKeyDown`（映射为 `class_743.field_3903`，与原始 refmap 一致）
2. **缺失合成方法恢复**（`RestoreSynthetic` 工具）：
   - 发现原 jar 中 73 个类共 338 个非 native 合成方法（主要是 Native 虚拟化方法内部的 lambda/类型分发 helper，如 `NativeBridge03.AB(Item,ItemStack)Z`、`NativeMathUtils.H/K/N` 等）在源码重编译后缺失，native 实现会按原名 `findStatic` 查找它们。
   - 新增 `.toolchain/compile-check/scan/RestoreSynthetic.java`，将原 jar 中缺失的合成方法原样拷回 RemapBack 输出的类，生成 `build/mx-addon-back-classes-restored.jar`；`assemble_final.py` 优先使用该 jar。
   - 恢复后在 `NativeBridge03.yV` 等 native 路径上不再出现 `NoSuchMethodException`。
3. **静态目标完整性验证**：
   - `RefmapCheck`：279 条 refmap 值全部指向真实存在的 intermediary MC 成员（77 条 accessor 字段 selector 格式正常）
   - `MixinTargetCheck`：263 个可解析 `@At` 目标逐个检查目标方法字节码中的调用/字段指令，仅剩原 jar 自带的 2 处 `remap=false, require=0` 目标（原本就不生效）
   - `VerifyLoad`：939/939 class 加载通过；`ScanDup`：0 重复成员；`RefCheck`：无 mod/MC 引用缺失

### 复现构建补充步骤

在第 3 步 RemapBack 之后、第 4 步封装之前增加：

```bash
export JAVA_HOME="C:/Program Files/Microsoft/jdk-21.0.12.101-hotspot"
ASM=".toolchain/reverse-map/libs/asm-9.7.1.jar;.toolchain/reverse-map/libs/asm-tree-9.7.1.jar"
"$JAVA_HOME/bin/java.exe" -Xmx2G -cp ".toolchain/compile-check/scan;$ASM"   RestoreSynthetic mx-addon-2.1.4-fix.jar build/mx-addon-back-classes.jar   build/mx-addon-back-classes-restored.jar --apply
python .toolchain/build-notes/assemble_final.py
```
