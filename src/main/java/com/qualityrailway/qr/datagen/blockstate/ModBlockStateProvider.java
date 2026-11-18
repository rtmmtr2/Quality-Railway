package com.qualityrailway.qr.datagen.blockstate;

import com.qualityrailway.qr.blocks.ModBlocks;
import com.qualityrailway.qr.blocks.hxd3c.bogey.AllCustomBogeyStyles;
import com.qualityrailway.qr.blocks.track.AllTracks;
import com.qualityrailway.qr.qr;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoorHingeSide;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, qr.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {

        // ===== 单变体 =====
        simpleBlock(ModBlocks.bell.get(), models().getExistingFile(modLoc("block/tools/bell")));
        simpleBlock(ModBlocks.gravel.get(), models().getExistingFile(modLoc("block/tools/gravel")));
        simpleBlock(ModBlocks.railway_ballast.get(), models().getExistingFile(modLoc("block/tools/railway_ballast")));

        slabBlock(ModBlocks.gravel_slab.get(),
                models().getExistingFile(modLoc("block/tools/gravel")),
                models().getExistingFile(modLoc("block/tools/gravel_slab")),
                models().getExistingFile(modLoc("block/tools/gravel_slab_top")));

        slabBlock(ModBlocks.railway_ballast_slab.get(),
                models().getExistingFile(modLoc("block/tools/railway_ballast")),
                models().getExistingFile(modLoc("block/tools/railway_ballast_slab")),
                models().getExistingFile(modLoc("block/tools/railway_ballast_slab_top")));
        // ===== C70 =====
        horizontal(ModBlocks.c70_left_end_board, "block/c70/c70_left_end_board");
        horizontal(ModBlocks.c70_right_end_board, "block/c70/c70_right_end_board");
        horizontal(ModBlocks.c70_front_board, "block/c70/c70_front_board");
        horizontal(ModBlocks.c70_left_board, "block/c70/c70_left_board");
        horizontal(ModBlocks.c70_door, "block/c70/c70_door");
        horizontal(ModBlocks.c70_floor, "block/c70/c70_floor");

        // ===== GQ70 =====
        horizontal(ModBlocks.gq70_end_tank, "block/gq70/gq70_end_tank");
        horizontal(ModBlocks.gq70_tank_a, "block/gq70/gq70_tank_a");
        horizontal(ModBlocks.gq70_tank_b, "block/gq70/gq70_tank_b");
        horizontal(ModBlocks.gq70_tank_c, "block/gq70/gq70_tank_c");

        // ===== DF7G =====
        horizontal(ModBlocks.df7g_cab, "block/df7g/df7g_cab");
        horizontal(ModBlocks.df7g_cowcatcher_a, "block/df7g/df7g_cowcatcher_a");
        horizontal(ModBlocks.df7g_cowcatcher_b, "block/df7g/df7g_cowcatcher_b");
        horizontal(ModBlocks.df7g_floor_a, "block/df7g/df7g_floor_a");
        horizontal(ModBlocks.df7g_floor_b, "block/df7g/df7g_floor_b");
        horizontal(ModBlocks.df7g_floor_c, "block/df7g/df7g_floor_c");
        horizontal(ModBlocks.df7g_floor_d, "block/df7g/df7g_floor_d");
        horizontal(ModBlocks.df7g_floor_e, "block/df7g/df7g_floor_e");
        horizontal(ModBlocks.df7g_floor_f, "block/df7g/df7g_floor_f");
        horizontal(ModBlocks.df7g_enclosure_a, "block/df7g/df7g_enclosure_a");
        horizontal(ModBlocks.df7g_enclosure_b, "block/df7g/df7g_enclosure_b");
        horizontal(ModBlocks.df7g_enclosure_c, "block/df7g/df7g_enclosure_c");
        horizontal(ModBlocks.df7g_enclosure_d, "block/df7g/df7g_enclosure_d");
        horizontal(ModBlocks.df7g_enclosure_e, "block/df7g/df7g_enclosure_e");
        horizontal(ModBlocks.df7g_enclosure_f, "block/df7g/df7g_enclosure_f");
        horizontal(ModBlocks.df7g_enclosure_end, "block/df7g/df7g_enclosure_end");

        // ===== DF4D =====
        horizontal(ModBlocks.df4d_cab, "block/df4d/df4d_cab");
        horizontal(ModBlocks.df4d_chimney_a, "block/df4d/df4d_chimney_a");
        horizontal(ModBlocks.df4d_floor_a, "block/df4d/df4d_floor_a");
        horizontal(ModBlocks.df4d_floor_b, "block/df4d/df4d_floor_b");
        horizontal(ModBlocks.df4d_floor_c, "block/df4d/df4d_floor_c");
        horizontal(ModBlocks.df4d_floor_d, "block/df4d/df4d_floor_d");
        horizontal(ModBlocks.df4d_left_board_a, "block/df4d/df4d_left_board_a");
        horizontal(ModBlocks.df4d_left_board_b, "block/df4d/df4d_left_board_b");
        horizontal(ModBlocks.df4d_left_board_c, "block/df4d/df4d_left_board_c");
        horizontal(ModBlocks.df4d_left_board_d, "block/df4d/df4d_left_board_d");
        horizontal(ModBlocks.df4d_left_board_e, "block/df4d/df4d_left_board_e");
        horizontal(ModBlocks.df4d_left_board_f, "block/df4d/df4d_left_board_f");
        horizontal(ModBlocks.df4d_left_board_g, "block/df4d/df4d_left_board_g");
        horizontal(ModBlocks.df4d_radiator_a, "block/df4d/df4d_radiator_a");
        horizontal(ModBlocks.df4d_radiator_b, "block/df4d/df4d_radiator_b");
        horizontal(ModBlocks.df4d_right_board_a, "block/df4d/df4d_right_board_a");
        horizontal(ModBlocks.df4d_right_board_b, "block/df4d/df4d_right_board_b");
        horizontal(ModBlocks.df4d_right_board_c, "block/df4d/df4d_right_board_c");
        horizontal(ModBlocks.df4d_right_board_d, "block/df4d/df4d_right_board_d");
        horizontal(ModBlocks.df4d_right_board_e, "block/df4d/df4d_right_board_e");
        horizontal(ModBlocks.df4d_right_board_f, "block/df4d/df4d_right_board_f");
        horizontal(ModBlocks.df4d_right_board_g, "block/df4d/df4d_right_board_g");
        horizontal(ModBlocks.df4d_roof_a, "block/df4d/df4d_roof_a");
        horizontal(ModBlocks.df4d_roof_b, "block/df4d/df4d_roof_b");
        horizontal(ModBlocks.df4d_roof_c, "block/df4d/df4d_roof_c");
        horizontal(ModBlocks.df4d_roof_d, "block/df4d/df4d_roof_d");
        horizontal(ModBlocks.df4d_roof_e, "block/df4d/df4d_roof_e");

        // ===== Signs =====
        horizontal(ModBlocks.automatic_tickets, "block/signs/automatic_tickets");
        horizontal(ModBlocks.entrance, "block/signs/entrance");
        horizontal(ModBlocks.exit, "block/signs/exit");
        horizontal(ModBlocks.railway_tickets, "block/signs/railway_tickets");
        horizontal(ModBlocks.shopping, "block/signs/shopping");
        horizontal(ModBlocks.vip, "block/signs/vip");
        horizontal(ModBlocks.passengers_stopped, "block/signs/passengers_stopped");
        horizontal(ModBlocks.waiting_room, "block/signs/waiting_room");
        horizontal(ModBlocks.ticket_check, "block/signs/ticket_check");
        horizontal(ModBlocks.police, "block/signs/police");
        horizontal(ModBlocks.information, "block/signs/information");
        horizontal(ModBlocks.toilet, "block/signs/toilet");
        horizontal(ModBlocks.sign_post, "block/signs/sign_post");
        horizontal(ModBlocks.first_approach_section_sign, "block/signs/first_approach_section_sign");
        horizontal(ModBlocks.second_approach_section_sign, "block/signs/second_approach_section_sign");
        horizontal(ModBlocks.third_approach_section_sign, "block/signs/third_approach_section_sign");
        horizontal(ModBlocks.dual_pantograph_prohibited_sign, "block/signs/dual_pantograph_prohibited_sign");
        horizontal(ModBlocks.china_railway_freight_a, "block/signs/china_railway_freight_1");
        horizontal(ModBlocks.china_railway_freight_b, "block/signs/china_railway_freight_2");
        horizontal(ModBlocks.catenary_end, "block/signs/catenary_end");
        horizontal(ModBlocks.communication_switching, "block/signs/communication_switching");
        horizontal(ModBlocks.derailer, "block/signs/derailer");
        horizontal(ModBlocks.electrified_zone, "block/signs/electrified_zone");
        horizontal(ModBlocks.fifty_meters_to_buffer_stop, "block/signs/fifty_meters_to_buffer_stop");
        horizontal(ModBlocks.locomotive_stopping_position, "block/signs/locomotive_stopping_position");
        horizontal(ModBlocks.no_entry, "block/signs/no_entry");
        horizontal(ModBlocks.no_thoroughfare, "block/signs/no_thoroughfare");
        horizontal(ModBlocks.non_electrified_zone, "block/signs/non_electrified_zone");
        horizontal(ModBlocks.prepare_to_lower_pantograph, "block/signs/prepare_to_lower_pantograph");
        horizontal(ModBlocks.road_rail_vehicle_coordination, "block/signs/road_rail_vehicle_coordination");
        horizontal(ModBlocks.track_scale, "block/signs/track_scale");
        horizontal(ModBlocks.drinking_water, "block/signs/drinking_water");
        horizontal(ModBlocks.crh_emu_stop, "block/signs/crh_emu_stop");
        horizontal(ModBlocks.crh_fight_location, "block/signs/crh_fight_location");
        horizontal(ModBlocks.platform_1, "block/signs/platform_1");
        horizontal(ModBlocks.platform_1_and_2, "block/signs/platform_1_and_2");
        horizontal(ModBlocks.platform_1_and_2_left, "block/signs/platform_1_and_2_left");
        horizontal(ModBlocks.platform_1_and_2_right, "block/signs/platform_1_and_2_right");
        horizontal(ModBlocks.platform_1_left, "block/signs/platform_1_left");
        horizontal(ModBlocks.platform_1_right, "block/signs/platform_1_right");
        horizontal(ModBlocks.platform_2, "block/signs/platform_2");
        horizontal(ModBlocks.platform_2_and_3, "block/signs/platform_2_and_3");
        horizontal(ModBlocks.platform_2_and_3_left, "block/signs/platform_2_and_3_left");
        horizontal(ModBlocks.platform_2_and_3_right, "block/signs/platform_2_and_3_right");
        horizontal(ModBlocks.platform_3, "block/signs/platform_3");
        horizontal(ModBlocks.platform_3_and_4, "block/signs/platform_3_and_4");
        horizontal(ModBlocks.platform_3_and_4_left, "block/signs/platform_3_and_4_left");
        horizontal(ModBlocks.platform_3_and_4_right, "block/signs/platform_3_and_4_right");
        horizontal(ModBlocks.platform_4, "block/signs/platform_4");
        horizontal(ModBlocks.platform_4_and_5, "block/signs/platform_4_and_5");
        horizontal(ModBlocks.platform_4_and_5_left, "block/signs/platform_4_and_5_left");
        horizontal(ModBlocks.platform_4_and_5_right, "block/signs/platform_4_and_5_right");
        horizontal(ModBlocks.platform_5, "block/signs/platform_5");
        horizontal(ModBlocks.platform_5_and_6, "block/signs/platform_5_and_6");
        horizontal(ModBlocks.platform_5_and_6_left, "block/signs/platform_5_and_6_left");
        horizontal(ModBlocks.platform_5_and_6_right, "block/signs/platform_5_and_6_right");
        horizontal(ModBlocks.platform_6, "block/signs/platform_6");
        horizontal(ModBlocks.platform_6_and_7, "block/signs/platform_6_and_7");
        horizontal(ModBlocks.platform_6_and_7_left, "block/signs/platform_6_and_7_left");
        horizontal(ModBlocks.platform_6_and_7_right, "block/signs/platform_6_and_7_right");
        horizontal(ModBlocks.platform_7, "block/signs/platform_7");
        horizontal(ModBlocks.platform_7_and_8, "block/signs/platform_7_and_8");
        horizontal(ModBlocks.platform_7_and_8_left, "block/signs/platform_7_and_8_left");
        horizontal(ModBlocks.platform_7_and_8_right, "block/signs/platform_7_and_8_right");
        horizontal(ModBlocks.platform_8, "block/signs/platform_8");

        // ===== Gates =====
        horizontal(ModBlocks.GateBlockLeft, "block/gates/gate_block_left");
        horizontal(ModBlocks.TicketMachineBlock, "block/gates/ticket_machine_block");

        // ===== 闸机（facing + open） =====
        gate(ModBlocks.ArriveGateBlockRight,
                "block/gates/arrive_gate_block_right_closed",
                "block/gates/arrive_gate_block_right_open");
        gate(ModBlocks.DepartGateBlockRight,
                "block/gates/depart_gate_block_right_closed",
                "block/gates/depart_gate_block_right_open");

        // ===== 门 =====
        door(ModBlocks.df4d_cab_door_a, "df4d_cab_door_a");
        door(ModBlocks.df4d_cab_door_b, "df4d_cab_door_b");
        door(ModBlocks.df4d_middle_door, "df4d_middle_door");

        hxd3cBogey(AllCustomBogeyStyles.HXD3C_BOGEY.get());
        hxd3cBogey(AllCustomBogeyStyles.HXD3C_BACKWARD_BOGEY.get());
    }

    // ===== Helpers =====

    private void horizontal(RegistryObject<? extends Block> block, String modelPath) {
        ModelFile model = models().getExistingFile(modLoc(modelPath));
        getVariantBuilder(block.get()).forAllStates(state -> {
            Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            int y = switch (facing) {
                case NORTH -> 180;
                case EAST -> 270;
                case SOUTH -> 0;
                case WEST -> 90;
                default -> 0;
            };
            return ConfiguredModel.builder().modelFile(model).rotationY(y).build();
        });
    }

    private void gate(RegistryObject<? extends Block> block, String closedPath, String openPath) {
        ModelFile closed = models().getExistingFile(modLoc(closedPath));
        ModelFile open = models().getExistingFile(modLoc(openPath));
        getVariantBuilder(block.get()).forAllStates(state -> {
            Direction facing = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
            boolean isOpen = state.getValue(BlockStateProperties.OPEN);
            int y = switch (facing) {
                case NORTH -> 0;
                case EAST -> 90;
                case SOUTH -> 180;
                case WEST -> 270;
                default -> 0;
            };
            return ConfiguredModel.builder()
                    .modelFile(isOpen ? open : closed)
                    .rotationY(y)
                    .build();
        });
    }

    private void door(RegistryObject<? extends Block> block, String name) {
        ModelFile bottom = models().getExistingFile(modLoc("block/df4d/" + name + "_bottom"));
        ModelFile bottomHinge = models().getExistingFile(modLoc("block/df4d/" + name + "_bottom_hinge"));
        ModelFile top = models().getExistingFile(modLoc("block/df4d/" + name + "_top"));
        ModelFile topHinge = models().getExistingFile(modLoc("block/df4d/" + name + "_top_hinge"));

        DoorBlock door = (DoorBlock) block.get();
        getVariantBuilder(door).forAllStatesExcept(state -> {
            Direction facing = state.getValue(DoorBlock.FACING);
            DoorHingeSide hinge = state.getValue(DoorBlock.HINGE);
            DoubleBlockHalf half = state.getValue(DoorBlock.HALF);
            boolean open = state.getValue(DoorBlock.OPEN);

            int yRot = switch (facing) {
                case EAST -> 0;
                case NORTH -> 270;
                case SOUTH -> 90;
                case WEST -> 180;
                default -> 0;
            };

            ModelFile model;
            if (half == DoubleBlockHalf.LOWER) {
                if (hinge == DoorHingeSide.LEFT) {
                    model = open ? bottomHinge : bottom;
                    if (open) yRot = (yRot + 90) % 360;
                } else {
                    model = open ? bottom : bottomHinge;
                    if (open) yRot = (yRot + 270) % 360;
                }
            } else {
                if (hinge == DoorHingeSide.LEFT) {
                    model = open ? topHinge : top;
                    if (open) yRot = (yRot + 90) % 360;
                } else {
                    model = open ? top : topHinge;
                    if (open) yRot = (yRot + 270) % 360;
                }
            }

            return ConfiguredModel.builder().modelFile(model).rotationY(yRot).build();
        }, DoorBlock.POWERED);
    }

    private void hxd3cBogey(Block block) {
        // 用 UncheckedModelFile，跳过存在性检查，避免 slim 版或路径问题
        ModelFile model = new ModelFile.UncheckedModelFile(
                new ResourceLocation(qr.MODID,
                        "block/hxd3c/common/bogey/hxd3c_bogey_top"));

        getVariantBuilder(block).forAllStates(state ->
                ConfiguredModel.builder()
                        .modelFile(model)
                        .build());
    }
}