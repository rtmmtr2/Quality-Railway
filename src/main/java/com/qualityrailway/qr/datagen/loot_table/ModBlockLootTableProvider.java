package com.qualityrailway.qr.datagen.loot_table;

import com.qualityrailway.qr.blocks.ModBlocks;
import com.qualityrailway.qr.blocks.hxd3c.bogey.AllCustomBogeyStyles;
import com.qualityrailway.qr.blocks.track.AllTracks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.HashSet;
import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    public ModBlockLootTableProvider() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        // ===== Registrate 注册的方块 =====
        this.dropSelf(AllTracks.TRACK_STANDARD_38KG.get());
        this.dropSelf(AllTracks.TRACK_STANDARD_43KG.get());
        this.dropSelf(AllTracks.NODE_TRACK.get());
        this.dropSelf(AllCustomBogeyStyles.HXD3C_BOGEY.get());
        this.dropSelf(AllCustomBogeyStyles.HXD3C_BACKWARD_BOGEY.get());

        // ===== DeferredRegister 注册的方块 =====
        for (RegistryObject<Block> entry : ModBlocks.BLOCKS.getEntries()) {
            this.dropSelf(entry.get());
        }
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        Set<Block> blocks = new HashSet<>();

        // Registrate 注册的方块
        blocks.add(AllTracks.TRACK_STANDARD_38KG.get());
        blocks.add(AllTracks.TRACK_STANDARD_43KG.get());
        blocks.add(AllTracks.NODE_TRACK.get());
        blocks.add(AllCustomBogeyStyles.HXD3C_BOGEY.get());
        blocks.add(AllCustomBogeyStyles.HXD3C_BACKWARD_BOGEY.get());

        // DeferredRegister 注册的方块
        for (RegistryObject<Block> entry : ModBlocks.BLOCKS.getEntries()) {
            blocks.add(entry.get());
        }

        return blocks;
    }
}