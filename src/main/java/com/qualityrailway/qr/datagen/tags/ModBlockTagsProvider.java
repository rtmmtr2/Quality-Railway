package com.qualityrailway.qr.datagen.tags;

import com.qualityrailway.qr.blocks.track.AllTracks;
import com.qualityrailway.qr.qr;
import com.simibubi.create.AllTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, qr.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(AllTracks.TRACK_STANDARD_38KG.get())
                .add(AllTracks.TRACK_STANDARD_43KG.get())
                .add(AllTracks.NODE_TRACK.get());

        tag(AllTags.AllBlockTags.TRACKS.tag)
                .add(AllTracks.TRACK_STANDARD_38KG.get())
                .add(AllTracks.TRACK_STANDARD_43KG.get())
                .add(AllTracks.NODE_TRACK.get());

        tag(AllTags.AllBlockTags.GIRDABLE_TRACKS.tag)
                .add(AllTracks.TRACK_STANDARD_38KG.get())
                .add(AllTracks.TRACK_STANDARD_43KG.get())
                .add(AllTracks.NODE_TRACK.get());

        tag(AllTags.AllBlockTags.RELOCATION_NOT_SUPPORTED.tag)
                .add(AllTracks.TRACK_STANDARD_38KG.get())
                .add(AllTracks.TRACK_STANDARD_43KG.get());
    }
}