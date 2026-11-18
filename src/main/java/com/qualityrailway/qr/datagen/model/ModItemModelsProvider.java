package com.qualityrailway.qr.datagen.model;

import com.qualityrailway.qr.qr;
import net.minecraft.data.PackOutput;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemModelsProvider extends ItemModelProvider {

    public ModItemModelsProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, qr.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // ===== 继承方块模型 =====
        withExistingParent("bell",                modLoc("block/tools/bell"));
        withExistingParent("gravel",              modLoc("block/tools/gravel"));
        withExistingParent("gravel_slab",         modLoc("block/tools/gravel_slab"));
        withExistingParent("h_beam",              modLoc("block/catenary/pole/h_beam"));
        withExistingParent("railway_ballast",     modLoc("block/tools/railway_ballast"));
        withExistingParent("railway_ballast_slab",modLoc("block/tools/railway_ballast_slab"));

        // ===== C70 =====
        for (String s : new String[]{
                "c70_door", "c70_floor", "c70_front_board",
                "c70_left_board", "c70_left_end_board", "c70_right_end_board"})
            gen("c70/" + s);

        // ===== GQ70 =====
        for (String s : new String[]{
                "gq70_end_tank", "gq70_tank_a", "gq70_tank_b", "gq70_tank_c"})
            gen("gq70/" + s);

        // ===== DF7G =====
        for (String s : new String[]{
                "df7g_cab", "df7g_cowcatcher_a",
                "df7g_enclosure_a", "df7g_enclosure_b", "df7g_enclosure_c",
                "df7g_enclosure_d", "df7g_enclosure_e", "df7g_enclosure_f",
                "df7g_enclosure_end",
                "df7g_floor_a", "df7g_floor_b", "df7g_floor_c",
                "df7g_floor_d", "df7g_floor_e", "df7g_floor_f"})
            gen("df7g/" + s);
        genWithTexture("df7g_cowcatcher_b", "df7g/df7g_cowcatcher_a");

        // ===== DF4D =====
        for (String s : new String[]{
                "df4d_cab", "df4d_cab_door_a", "df4d_cab_door_b",
                "df4d_chimney_a",
                "df4d_floor_a", "df4d_floor_b", "df4d_floor_c",
                "df4d_left_board_a", "df4d_left_board_b", "df4d_left_board_c",
                "df4d_left_board_d", "df4d_left_board_e", "df4d_left_board_f",
                "df4d_left_board_g",
                "df4d_middle_door",
                "df4d_radiator_a", "df4d_radiator_b",
                "df4d_right_board_a", "df4d_right_board_b", "df4d_right_board_c",
                "df4d_right_board_d", "df4d_right_board_e", "df4d_right_board_f",
                "df4d_right_board_g",
                "df4d_roof_a", "df4d_roof_b", "df4d_roof_c",
                "df4d_roof_d", "df4d_roof_e"})
            gen("df4d/" + s);
        genWithTexture("df4d_floor_d", "df4d/df4d_floor_b");

        // ===== Gates =====
        for (String s : new String[]{
                "arrive_gate_block_right", "blue_ticket", "depart_gate_block_right",
                "gate_block_left", "red_ticket", "ticket_machine_block"})
            gen("gates/" + s);

        // ===== Signs =====
        for (String s : new String[]{
                "automatic_tickets", "catenary_end", "communication_switching",
                "crh_emu_stop", "crh_fight_location", "derailer", "drinking_water",
                "dual_pantograph_prohibited_sign", "electrified_zone",
                "entrance", "exit", "fifty_meters_to_buffer_stop",
                "first_approach_section_sign", "information",
                "locomotive_stopping_position", "no_entry", "no_thoroughfare",
                "non_electrified_zone", "passengers_stopped",
                "platform_1", "platform_1_and_2", "platform_1_and_2_left",
                "platform_1_and_2_right", "platform_1_left", "platform_1_right",
                "platform_2", "platform_2_and_3", "platform_2_and_3_left",
                "platform_2_and_3_right",
                "platform_3", "platform_3_and_4", "platform_3_and_4_left",
                "platform_3_and_4_right",
                "platform_4", "platform_4_and_5", "platform_4_and_5_left",
                "platform_4_and_5_right",
                "platform_5", "platform_5_and_6", "platform_5_and_6_left",
                "platform_5_and_6_right",
                "platform_6", "platform_6_and_7", "platform_6_and_7_left",
                "platform_6_and_7_right",
                "platform_7", "platform_7_and_8", "platform_7_and_8_left",
                "platform_7_and_8_right",
                "platform_8",
                "police", "prepare_to_lower_pantograph", "railway_tickets",
                "road_rail_vehicle_coordination", "second_approach_section_sign",
                "shopping", "sign_post", "third_approach_section_sign",
                "ticket_check", "toilet", "track_scale", "vip", "waiting_room"})
            gen("signs/" + s);
        genWithTexture("china_railway_freight_a", "signs/china_railway_freight_1");
        genWithTexture("china_railway_freight_b", "signs/china_railway_freight_2");

        // ===== Track =====
        genWithTexture("concrete_tie",
                "track/standard/38kg/concrete_tie");
        genWithTexture("incomplete_track_standard_38kg",
                "track/standard/38kg/incomplete_track_standard_38kg");
        genWithTexture("track_standard_38kg",
                "track/standard/38kg/track_standard_38kg");
        genWithTexture("incomplete_track_standard_43kg",
                "track/standard/43kg/incomplete_track_standard_43kg");
        genWithTexture("track_standard_43kg",
                "track/standard/43kg/track_standard_43kg");

        // ===== 其它 =====
        genWithTexture("qr_item",   "qr_item");
        genWithTexture("sign",      "sign");
        genWithTexture("signboard", "signboard");
        genWithTexture("spanner",   "spanner");
        genWithTexture("steel_plate", "tools/steel_plate");
        genWithTexture("catenary_red", "catenary/catenary_red");

        withExistingParent("node_track", modLoc("block/track/node_track"));

        singleTexture("hxd3c_bogey",
                mcLoc("item/generated"),
                "layer0", modLoc("item/bogey/hxd3c_bogey"));
        singleTexture("hxd3c_backward_bogey",
                mcLoc("item/generated"),
                "layer0", modLoc("item/bogey/hxd3c_bogey"));
    }

    // ===== Helpers =====

    /** item id 和 textures 路径里的文件名一致，子目录也一致：item/<sub>/<name> */
    private void gen(String sub) {
        String name = sub.substring(sub.lastIndexOf('/') + 1);
        singleTexture(name, mcLoc("item/generated"), "layer0", modLoc("item/" + sub));
    }

    /** item id 和 textures 路径里的文件名不一致时，手动指定 */
    private void genWithTexture(String name, String texturePath) {
        singleTexture(name, mcLoc("item/generated"), "layer0", modLoc("item/" + texturePath));
    }
}