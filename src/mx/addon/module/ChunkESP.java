/*
 * [去混淆] 原类: a.a.a.b.a.a.d.p
 * [去混淆] 新类: mx.addon.module.ChunkESP
 * [去混淆] 真实模块名: ChunkESP
 * [去混淆] 角色: Exploit 分类模块类（真实模块名: ChunkESP）
 */
package mx.addon.module;


import mx.addon.eventbus.EventSubscribe;
import mx.addon.event.ScreenChangeEvent;
import mx.addon.event.ClientUpdateEvent;
import mx.addon.event.WorldChangeEvent;
import java.awt.Color;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.HashMapPalette;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import net.minecraft.world.level.chunk.Palette;
import net.minecraft.world.level.chunk.PalettedContainer;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.ReceivingLevelScreen;
import net.minecraft.core.Holder;
import net.minecraft.world.level.chunk.PalettedContainerRO;
import net.minecraft.network.protocol.game.ServerboundChunkBatchReceivedPacket;
import mx.addon.protection.NativeLoader;
import mx.addon.protection.NativeLoader.NativeRegistration;

public class ChunkESP extends mx.addon.module.Module {

    private final mx.addon.setting.BooleanSetting liquidExploit;

    private final mx.addon.setting.BooleanSetting blockUpdateExploit;

    public final mx.addon.setting.DoubleSetting chunksDistance;

    private final mx.addon.setting.ColorSetting newSetting;

    public static int BS;

    final Set Cc;

    final Set Ca;

    final Set Ce;

    private final mx.addon.setting.BooleanSetting worldLeaveRemove;

    public static int BU;

    private final mx.addon.setting.ColorSetting old;

    private final mx.addon.setting.ColorSetting blockExploit;

    private final mx.addon.setting.BooleanSetting paletteExploit;

    private static Set BR;

    private static Direction[] BO;

    private final mx.addon.setting.BooleanSetting removeRenderDist;

    private final mx.addon.setting.ColorSetting beingUpdatedColor;

    private final mx.addon.setting.BooleanSetting endOldChunks;

    public static int BW;

    public static int BV;

    private static Set BQ;

    private int Cu;

    private final mx.addon.setting.BooleanSetting overworldOldChunks;

    private static ExecutorService BN;

    public static int BT;

    final Set Cb;

    private final mx.addon.setting.BooleanSetting netherOldChunks;

    public int Ct;

    final Set Cd;

    private final mx.addon.setting.BooleanSetting beingUpdated;

    private final mx.addon.setting.ColorSetting oldVersion;

    public final mx.addon.setting.DoubleSetting renderHeight;

    private static Set BP;

    public final mx.addon.setting.EnumSetting detectMode = this.bB(new mx.addon.setting.EnumSetting((String) "DetectMode", DetectMode.pp));

    public static boolean $skidonion$1591882490;

    private native void uQ(Set chunkSet, BlockPos cameraPos, double renderDistanceBlocks);

    static {
        NativeLoader.___(230, ChunkESP.class);
        NativeRegistration.___230_30(ChunkESP.class);
    }

    @EventSubscribe
    private void uL(ScreenChangeEvent event) {
        if (event.X instanceof DisconnectedScreen) {
            this.uJ();
            if (this.worldLeaveRemove.u()) {
                this.uK();
            }
        }
        if (event.X instanceof ReceivingLevelScreen) {
            this.uJ();
        }
    }

    @EventSubscribe
    public void u(ClientUpdateEvent event) {
        if (Bh.player.getHealth() == 0.0F) {
            this.uJ();
        }
        if (this.detectMode.al() == DetectMode.pp && this.blockUpdateExploit.u()) {
            if (this.Cu < 6) {
                this.Cu++;
            }
            if (this.Cu == 5) {
                this.bm((String) "§4BlockExploitMode RECOMMENDED. Required to determine false positives from the Block Exploit from the OldChunks.");
            }
        } else {
            this.Cu = 0;
        }
        if (this.removeRenderDist.u()) {
            this.uP();
        }
    }

    @EventSubscribe
    private void uM(WorldChangeEvent event) {
        this.uJ();
        if (this.worldLeaveRemove.u()) {
            this.uK();
        }
    }

    @EventSubscribe
    private void uO(mx.addon.event.PacketReceiveEvent event) {
        if (!(event.o() instanceof ServerboundChunkBatchReceivedPacket)) {
            if (event.o() instanceof ClientboundSectionBlocksUpdatePacket var3 && this.liquidExploit.u()) {
                var3.runUpdates((pos, state) -> {
                    ChunkPos var3x = new ChunkPos(pos);
                    if (!state.getFluidState().isEmpty() && !state.getFluidState().isSource()) {
                        for (Direction var7x : BO) {
                            try {
                                if (Bh.level.getBlockState(pos.relative(var7x)).getFluidState().isSource() && !this.Cd.contains(var3x) && !this.Cc.contains(var3x) && !this.Ca.contains(var3x) && !this.Cb.contains(var3x)) {
                                    this.Ce.remove(var3x);
                                    this.Ca.add(var3x);
                                    return;
                                }
                            } catch (Exception var9x) {
                                var9x.printStackTrace();
                            }
                        }
                    }
                });
            } else {
                Packet var50;
                if (!((var50 = event.o()) instanceof ClientboundBlockUpdatePacket)) {
                    if (event.o() instanceof ClientboundLevelChunkWithLightPacket var51 && Bh.level != null) {
                        ChunkPos var53 = new ChunkPos(var51.getX(), var51.getZ());
                        if (Bh.level.getChunkSource().getChunkForLighting(var51.getX(), var51.getZ()) == null) {
                            LevelChunk var10 = new LevelChunk(Bh.level, var53);
                            try {
                                CompletableFuture var11 = CompletableFuture.runAsync(() -> var10.replaceWithPacketData(var51.getChunkData().getReadBuffer(), new CompoundTag(), var51.getChunkData().getBlockEntitiesTagsConsumer(var51.getX(), var51.getZ())), BN);
                                var11.join();
                            } catch (CompletionException var46) {
                                var46.printStackTrace();
                            }
                            boolean var61 = false;
                            boolean var12 = false;
                            boolean var13 = false;
                            boolean var14 = false;
                            boolean var15 = false;
                            boolean var16 = false;
                            LevelChunkSection[] var17 = var10.getSections();
                            if (this.overworldOldChunks.u() && Bh.level.dimension() == Level.OVERWORLD) {
                                for (int var18 = 0; var18 < 17; var18++) {
                                    LevelChunkSection var19 = var17[var18];
                                    if (var19 != null && !var19.hasOnlyAir()) {
                                        for (int var20 = 0; var20 < 16; var20++) {
                                            for (int var9 = 0; var9 < 16; var9++) {
                                                for (int var8 = 0; var8 < 16; var8++) {
                                                    if (!var14 && BP.contains(var19.getBlockState(var20, var9, var8).getBlock())) {
                                                        var14 = true;
                                                    }
                                                    if (!var15 && BQ.contains(var19.getBlockState(var20, var9, var8).getBlock())) {
                                                        var15 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (var14 && !var15) {
                                    var12 = true;
                                }
                            }
                            if (this.netherOldChunks.u() && Bh.level.dimension() == Level.NETHER) {
                                for (int var62 = 0; var62 < 8; var62++) {
                                    LevelChunkSection var63 = var17[var62];
                                    if (var63 != null && !var63.hasOnlyAir()) {
                                        for (int var64 = 0; var64 < 16; var64++) {
                                            for (int var60 = 0; var60 < 16; var60++) {
                                                for (int var58 = 0; var58 < 16; var58++) {
                                                    if (!var16 && BR.contains(var63.getBlockState(var64, var60, var58).getBlock())) {
                                                        var16 = true;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                if (!var12 && !var16) {
                                    var12 = true;
                                }
                            }
                            PalettedContainerRO var7;
                            if (this.endOldChunks.u() && Bh.level.dimension() == Level.END && (var7 = var10.getSection(0).getBiomes()) instanceof PalettedContainer) {
                                PalettedContainer var21 = (PalettedContainer) var7;
                                Palette var22 = var21.data.palette();
                                for (int var5 = 0; var5 < var22.getSize(); var5++) {
                                    if (((Holder) var22.valueFor(var5)).unwrapKey().get() == Biomes.THE_END) {
                                        var12 = true;
                                        break;
                                    }
                                }
                            }
                            if (this.paletteExploit.u()) {
                                boolean var65 = true;
                                boolean var67 = false;
                                int var23 = 0;
                                int var24 = 0;
                                int var25 = 0;
                                try {
                                    for (int var55 = 0; var55 < 8; var55++) {
                                        LevelChunkSection var26 = var17[var55];
                                        if (var26 != null) {
                                            int var27 = 0;
                                            int var28 = 0;
                                            if (!var26.hasOnlyAir()) {
                                                PalettedContainer var29 = var26.getStates();
                                                Palette var30 = var29.data.palette();
                                                int var31 = var30.getSize();
                                                if (var30 instanceof HashMapPalette) {
                                                    HashSet var32 = new HashSet();
                                                    for (int var33 = 0; var33 < 16; var33++) {
                                                        for (int var34 = 0; var34 < 16; var34++) {
                                                            for (int var35 = 0; var35 < 16; var35++) {
                                                                var32.add((BlockState) var29.get(var33, var34, var35));
                                                            }
                                                        }
                                                    }
                                                    int var75 = var32.size();
                                                    if (var75 <= 1) {
                                                        var75 = var31;
                                                    }
                                                    if (var75 < var31) {
                                                        var27 = 2;
                                                        var24++;
                                                    }
                                                }
                                                for (int var74 = 0; var74 < var31; var74++) {
                                                    BlockState var76 = (BlockState) var30.valueFor(var74);
                                                    if (var74 == 0 && var23 == 0 && var76.getBlock() == Blocks.AIR && Bh.level.dimension() != Level.END) {
                                                        var67 = true;
                                                    }
                                                    if (var74 == 0 && var76.getBlock() == Blocks.AIR && Bh.level.dimension() != Level.NETHER && Bh.level.dimension() != Level.END) {
                                                        var27++;
                                                    }
                                                    if (var74 == 1 && (var76.getBlock() == Blocks.WATER || var76.getBlock() == Blocks.STONE || var76.getBlock() == Blocks.GRASS_BLOCK || var76.getBlock() == Blocks.SNOW_BLOCK) && Bh.level.dimension() != Level.NETHER && Bh.level.dimension() != Level.END) {
                                                        var27++;
                                                    }
                                                    if (var74 == 2 && (var76.getBlock() == Blocks.SNOW_BLOCK || var76.getBlock() == Blocks.DIRT || var76.getBlock() == Blocks.POWDER_SNOW) && Bh.level.dimension() != Level.NETHER && Bh.level.dimension() != Level.END) {
                                                        var27++;
                                                    }
                                                    if (var23 == 4 && var76.getBlock() == Blocks.BEDROCK && Bh.level.dimension() != Level.NETHER && Bh.level.dimension() != Level.END && !var13 && this.beingUpdated.u()) {
                                                        var13 = true;
                                                    }
                                                    if (var76.getBlock() == Blocks.AIR && (Bh.level.dimension() == Level.NETHER || Bh.level.dimension() == Level.END)) {
                                                        var28++;
                                                    }
                                                }
                                                if (var28 >= 2) {
                                                    var25++;
                                                }
                                                if (var27 >= 2) {
                                                    var24++;
                                                }
                                            }
                                            PalettedContainerRO var36;
                                            if (Bh.level.dimension() == Level.END && (var36 = var26.getBiomes()) instanceof PalettedContainer) {
                                                PalettedContainer var71 = (PalettedContainer) var36;
                                                Palette var72 = var71.data.palette();
                                                for (int var73 = 0; var73 < var72.getSize(); var73++) {
                                                    if (var73 == 0 && ((Holder) var72.valueFor(var73)).unwrapKey().get() == Biomes.PLAINS) {
                                                        var61 = true;
                                                    }
                                                    if (!var61 && var73 == 0 && ((Holder) var72.valueFor(var73)).unwrapKey().get() != Biomes.THE_END) {
                                                        var61 = false;
                                                    }
                                                }
                                            }
                                            if (!var26.hasOnlyAir()) {
                                                var23++;
                                            }
                                        }
                                    }
                                    if (var23 > 0) {
                                        if (this.beingUpdated.u() && (Bh.level.dimension() == Level.NETHER || Bh.level.dimension() == Level.END)) {
                                            double var37 = (double) var25 / var23 * 100.0;
                                            if (var37 >= 25.0) {
                                                var13 = true;
                                            }
                                        } else if (Bh.level.dimension() != Level.NETHER && Bh.level.dimension() != Level.END && (double) var24 / var23 * 100.0 >= 65.0) {
                                            var61 = true;
                                        }
                                    }
                                } catch (Exception var49) {
                                    if (this.beingUpdated.u() && (Bh.level.dimension() == Level.NETHER || Bh.level.dimension() == Level.END)) {
                                        double var39 = (double) var25 / var23 * 100.0;
                                        if (var39 >= 25.0) {
                                            var13 = true;
                                        }
                                    }
                                    if (Bh.level.dimension() != Level.NETHER && Bh.level.dimension() != Level.END && (double) var24 / var23 * 100.0 >= 65.0) {
                                        var61 = true;
                                    }
                                }
                                if (var67) {
                                    var61 = true;
                                }
                                if (Bh.level.dimension() != Level.END) {
                                    var65 = !var12;
                                }
                                if (var61 && !var13 && var65) {
                                    try {
                                        if (!this.Cd.contains(var53) && !this.Cc.contains(var53) && !this.Ce.contains(var53) && !this.Cb.contains(var53) && !this.Ca.contains(var53)) {
                                            this.Ca.add(var53);
                                            return;
                                        }
                                    } catch (Exception var45) {
                                        var45.printStackTrace();
                                    }
                                } else if (!var61 && !var13 && var12) {
                                    try {
                                        if (!this.Cd.contains(var53) && !this.Cc.contains(var53) && !this.Cb.contains(var53) && !this.Ce.contains(var53) && !this.Ca.contains(var53)) {
                                            this.Cd.add(var53);
                                            return;
                                        }
                                    } catch (Exception var44) {
                                        var44.printStackTrace();
                                    }
                                } else if (var13) {
                                    try {
                                        if (!this.Cd.contains(var53) && !this.Cc.contains(var53) && !this.Cb.contains(var53) && !this.Ce.contains(var53) && !this.Ca.contains(var53)) {
                                            this.Cc.add(var53);
                                            return;
                                        }
                                    } catch (Exception var43) {
                                        var43.printStackTrace();
                                    }
                                } else if (!var61) {
                                    try {
                                        if (!this.Cd.contains(var53) && !this.Cc.contains(var53) && !this.Ce.contains(var53) && !this.Cb.contains(var53) && !this.Ca.contains(var53)) {
                                            this.Cb.add(var53);
                                            return;
                                        }
                                    } catch (Exception var42) {
                                        var42.printStackTrace();
                                    }
                                }
                            }
                            if (this.liquidExploit.u()) {
                                for (int var66 = 0; var66 < 16; var66++) {
                                    for (int var68 = Bh.level.getMinBuildHeight(); var68 < Bh.level.getMaxBuildHeight(); var68++) {
                                        for (int var69 = 0; var69 < 16; var69++) {
                                            FluidState var70 = var10.getFluidState(var66, var68, var69);
                                            try {
                                                if (!this.Cd.contains(var53) && !this.Cc.contains(var53) && !this.Cb.contains(var53) && !this.Ce.contains(var53) && !this.Ca.contains(var53) && !var70.isEmpty() && !var70.isSource()) {
                                                    this.Cb.add(var53);
                                                    return;
                                                }
                                            } catch (Exception var41) {
                                                var41.printStackTrace();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    ClientboundBlockUpdatePacket var54 = (ClientboundBlockUpdatePacket) var50;
                    ChunkPos var4 = new ChunkPos(var54.getPos());
                    if (this.blockUpdateExploit.u()) {
                        try {
                            if (!this.Cd.contains(var4) && !this.Cc.contains(var4) && !this.Ce.contains(var4) && !this.Cb.contains(var4) && !this.Ca.contains(var4)) {
                                this.Ce.add(var4);
                            }
                        } catch (Exception var48) {
                            var48.printStackTrace();
                        }
                    }
                    if (!var54.getBlockState().getFluidState().isEmpty() && !var54.getBlockState().getFluidState().isSource() && this.liquidExploit.u()) {
                        for (Direction var59 : BO) {
                            try {
                                if (Bh.level.getBlockState(var54.getPos().relative(var59)).getFluidState().isSource() && !this.Cd.contains(var4) && !this.Cc.contains(var4) && !this.Ca.contains(var4) && !this.Cb.contains(var4)) {
                                    this.Ce.remove(var4);
                                    this.Ca.add(var4);
                                    return;
                                }
                            } catch (Exception var47) {
                                var47.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    public ChunkESP() {
        super((String) "ChunkESP", mx.addon.module.Category.Exploit);
        this.chunksDistance = this.bz(new mx.addon.setting.DoubleSetting((String) "Chunks-Distance", 128, 6, 1024));
        this.renderHeight = this.bz(new mx.addon.setting.DoubleSetting((String) "RenderHeight", 0, -112, 319));
        this.Ca = Collections.synchronizedSet(new HashSet());
        this.Cb = Collections.synchronizedSet(new HashSet());
        this.Cc = Collections.synchronizedSet(new HashSet());
        this.Cd = Collections.synchronizedSet(new HashSet());
        this.Ce = Collections.synchronizedSet(new HashSet());
        this.paletteExploit = this.bA(new mx.addon.setting.BooleanSetting((String) "PaletteExploit", true));
        this.beingUpdated = this.bA(new mx.addon.setting.BooleanSetting((String) "BeingUpdated", true));
        this.overworldOldChunks = this.bA(new mx.addon.setting.BooleanSetting((String) "OverworldOldChunks", true));
        this.netherOldChunks = this.bA(new mx.addon.setting.BooleanSetting((String) "NetherOldChunks", true));
        this.endOldChunks = this.bA(new mx.addon.setting.BooleanSetting((String) "EndOldChunks", true));
        this.liquidExploit = this.bA(new mx.addon.setting.BooleanSetting((String) "LiquidExploit", false));
        this.blockUpdateExploit = this.bA(new mx.addon.setting.BooleanSetting((String) "blockUpdateExploit", false));
        this.worldLeaveRemove = this.bA(new mx.addon.setting.BooleanSetting((String) "WorldLeaveRemove", true));
        this.removeRenderDist = this.bA(new mx.addon.setting.BooleanSetting((String) "RemoveRenderDist", false));
        this.newSetting = this.by(new mx.addon.setting.ColorSetting((String) "New", new Color(255, 0, 0, 95)));
        this.blockExploit = this.by(new mx.addon.setting.ColorSetting((String) "BlockExploit", new Color(0, 0, 255, 75)));
        this.old = this.by(new mx.addon.setting.ColorSetting((String) "Old", new Color(0, 255, 0, 40)));
        this.beingUpdatedColor = this.by(new mx.addon.setting.ColorSetting((String) "BeingUpdated", new Color(0, 255, 0, 40)));
        this.oldVersion = this.by(new mx.addon.setting.ColorSetting((String) "OldVersion", new Color(190, 255, 0, 40)));
        this.Ct = 0;
        this.Cu = 0;
        this.aU((String) "区块显示");
    }

    private native void uJ();

    @EventSubscribe
    private void uN(mx.addon.event.WorldRenderEvent event) {
        Set var2 = this.Ca;
        synchronized (var2) {
            for (ChunkPos var5 : (java.lang.Iterable<ChunkPos>) (this.Ca)) {
                if (var5 != null && Bh.getCameraEntity().blockPosition().closerThan(var5.getWorldPosition(), this.chunksDistance.O() * 16.0)) {
                    event.c(new AABB(new Vec3(var5.getWorldPosition().getX(), var5.getWorldPosition().getY() + this.renderHeight.O(), var5.getWorldPosition().getZ()), new Vec3(var5.getWorldPosition().getX() + 16, var5.getWorldPosition().getY() + this.renderHeight.O(), var5.getWorldPosition().getZ() + 16)), this.newSetting.a());
                }
            }
        }
        var2 = this.Ce;
        synchronized (var2) {
            for (ChunkPos var24 : (java.lang.Iterable<ChunkPos>) (this.Ce)) {
                if (var24 != null && Bh.getCameraEntity().blockPosition().closerThan(var24.getWorldPosition(), this.chunksDistance.O() * 16.0)) {
                    if (this.detectMode.al() == DetectMode.pr && this.blockUpdateExploit.u()) {
                        event.c(new AABB(new Vec3(var24.getWorldPosition().getX(), var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ()), new Vec3(var24.getWorldPosition().getX() + 16, var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ() + 16)), this.blockExploit.a());
                    } else if (this.detectMode.al() == DetectMode.pp && this.blockUpdateExploit.u()) {
                        event.c(new AABB(new Vec3(var24.getWorldPosition().getX(), var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ()), new Vec3(var24.getWorldPosition().getX() + 16, var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ() + 16)), this.newSetting.a());
                    } else if (this.detectMode.al() == DetectMode.pq && this.blockUpdateExploit.u()) {
                        event.c(new AABB(new Vec3(var24.getWorldPosition().getX(), var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ()), new Vec3(var24.getWorldPosition().getX() + 16, var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ() + 16)), this.old.a());
                    } else if (this.detectMode.al() == DetectMode.pr | this.detectMode.al() == DetectMode.pp | this.detectMode.al() == DetectMode.pq) {
                        event.c(new AABB(new Vec3(var24.getWorldPosition().getX(), var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ()), new Vec3(var24.getWorldPosition().getX() + 16, var24.getWorldPosition().getY() + this.renderHeight.O(), var24.getWorldPosition().getZ() + 16)), this.old.a());
                    }
                }
            }
        }
        var2 = this.Cb;
        synchronized (var2) {
            for (ChunkPos var25 : (java.lang.Iterable<ChunkPos>) (this.Cb)) {
                if (var25 != null && Bh.getCameraEntity().blockPosition().closerThan(var25.getWorldPosition(), this.chunksDistance.O() * 16.0)) {
                    event.c(new AABB(new Vec3(var25.getWorldPosition().getX(), var25.getWorldPosition().getY() + this.renderHeight.O(), var25.getWorldPosition().getZ()), new Vec3(var25.getWorldPosition().getX() + 16, var25.getWorldPosition().getY() + this.renderHeight.O(), var25.getWorldPosition().getZ() + 16)), this.old.a());
                }
            }
        }
        var2 = this.Cc;
        synchronized (var2) {
            for (ChunkPos var26 : (java.lang.Iterable<ChunkPos>) (this.Cc)) {
                if (var26 != null && Bh.getCameraEntity().blockPosition().closerThan(var26.getWorldPosition(), this.chunksDistance.O() * 16.0)) {
                    event.c(new AABB(new Vec3(var26.getWorldPosition().getX(), var26.getWorldPosition().getY() + this.renderHeight.O(), var26.getWorldPosition().getZ()), new Vec3(var26.getWorldPosition().getX() + 16, var26.getWorldPosition().getY() + this.renderHeight.O(), var26.getWorldPosition().getZ() + 16)), this.beingUpdatedColor.a());
                }
            }
        }
        var2 = this.Cd;
        synchronized (var2) {
            for (ChunkPos var27 : (java.lang.Iterable<ChunkPos>) (this.Cd)) {
                if (var27 != null && Bh.getCameraEntity().blockPosition().closerThan(var27.getWorldPosition(), this.chunksDistance.O() * 16.0)) {
                    event.c(new AABB(new Vec3(var27.getWorldPosition().getX(), var27.getWorldPosition().getY() + this.renderHeight.O(), var27.getWorldPosition().getZ()), new Vec3(var27.getWorldPosition().getX() + 16, var27.getWorldPosition().getY() + this.renderHeight.O(), var27.getWorldPosition().getZ() + 16)), this.oldVersion.a());
                }
            }
        }
    }

    @Override
    public void z() {
        this.Ct = 0;
    }

    private native void uK();

    private native void uP();

    private static native Object uU(char var0);
}
