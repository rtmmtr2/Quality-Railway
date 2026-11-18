package com.qualityrailway.qr.datagen.tags;

import com.qualityrailway.qr.blocks.track.AllTracks;
import com.qualityrailway.qr.items.ModItems;
import com.qualityrailway.qr.qr;
import com.simibubi.create.AllTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, qr.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.create(new ResourceLocation(qr.MODID, "tracks")))
                .add(AllTracks.TRACK_STANDARD_38KG.asItem())
                .add(AllTracks.TRACK_STANDARD_43KG.asItem())
                .add(AllTracks.NODE_TRACK.asItem());

        tag(ItemTags.create(new ResourceLocation(qr.MODID, "ticket")))
                .add(ModItems.RedTicket.get())
                .add(ModItems.BlueTicket.get());

        tag(AllTags.AllItemTags.TRACKS.tag)
                .add(AllTracks.TRACK_STANDARD_38KG.asItem())
                .add(AllTracks.TRACK_STANDARD_43KG.asItem())
                .add(AllTracks.NODE_TRACK.asItem());
    }
}