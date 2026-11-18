package com.qualityrailway.qr.datagen.lang;

import com.qualityrailway.qr.qr;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModEnUsLangProvider extends LanguageProvider {

    public ModEnUsLangProvider(PackOutput output) {
        super(output, qr.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        // C70
        add("block.qr.c70_left_end_board", "C70 Left End Board");
        add("block.qr.c70_right_end_board", "C70 Right End Board");
        add("block.qr.c70_front_board", "C70 Front Board");
        add("block.qr.c70_left_board", "C70 Left Board");
        add("block.qr.c70_door", "C70 Door");
        add("block.qr.c70_floor", "C70 Floor");
        add("block.qr.gq70_end_tank", "GQ70 End Tank");
        add("block.qr.gq70_tank_a", "GQ70 Tank A");
        add("block.qr.gq70_tank_b", "GQ70 Tank B");
        add("block.qr.gq70_tank_c", "GQ70 Tank C");

        // DF7G
        add("block.qr.df7g_cab", "DF7G Cab");
        add("block.qr.df7g_cowcatcher_a", "DF7G Cowcatcher A");
        add("block.qr.df7g_cowcatcher_b", "DF7G Cowcatcher B");
        add("block.qr.df7g_floor_a", "DF7G Floor A");
        add("block.qr.df7g_floor_b", "DF7G Floor B");
        add("block.qr.df7g_floor_c", "DF7G Floor C");
        add("block.qr.df7g_floor_d", "DF7G Floor D");
        add("block.qr.df7g_floor_e", "DF7G Floor E");
        add("block.qr.df7g_floor_f", "DF7G Floor F");
        add("block.qr.df7g_enclosure_a", "DF7G Enclosure A");
        add("block.qr.df7g_enclosure_b", "DF7G Enclosure B");
        add("block.qr.df7g_enclosure_c", "DF7G Enclosure C");
        add("block.qr.df7g_enclosure_d", "DF7G Enclosure D");
        add("block.qr.df7g_enclosure_e", "DF7G Enclosure E");
        add("block.qr.df7g_enclosure_f", "DF7G Enclosure F");
        add("block.qr.df7g_enclosure_end", "DF7G Enclosure End");

        // DF4D
        add("block.qr.df4d_cab", "DF4D Cab");
        add("block.qr.df4d_chimney_a", "DF4D Chimney");
        add("block.qr.df4d_floor_a", "DF4D Floor A");
        add("block.qr.df4d_floor_b", "DF4D Floor B");
        add("block.qr.df4d_floor_c", "DF4D Floor C");
        add("block.qr.df4d_left_board_a", "DF4D Left Board A");
        add("block.qr.df4d_left_board_b", "DF4D Left Board B");
        add("block.qr.df4d_left_board_c", "DF4D Left Board C");
        add("block.qr.df4d_left_board_d", "DF4D Left Board D");
        add("block.qr.df4d_left_board_e", "DF4D Left Board E");
        add("block.qr.df4d_left_board_f", "DF4D Left Board F");
        add("block.qr.df4d_left_board_g", "DF4D Left Board G");
        add("block.qr.df4d_radiator_a", "DF4D Radiator A");
        add("block.qr.df4d_radiator_b", "DF4D Radiator B");
        add("block.qr.df4d_right_board_a", "DF4D Right Board A");
        add("block.qr.df4d_right_board_b", "DF4D Right Board B");
        add("block.qr.df4d_right_board_c", "DF4D Right Board C");
        add("block.qr.df4d_right_board_d", "DF4D Right Board D");
        add("block.qr.df4d_right_board_e", "DF4D Right Board E");
        add("block.qr.df4d_right_board_f", "DF4D Right Board F");
        add("block.qr.df4d_right_board_g", "DF4D Right Board G");
        add("block.qr.df4d_roof_a", "DF4D Roof A");
        add("block.qr.df4d_roof_b", "DF4D Roof B");
        add("block.qr.df4d_roof_c", "DF4D Roof C");
        add("block.qr.df4d_roof_d", "DF4D Roof D");
        add("block.qr.df4d_roof_e", "DF4D Roof E");
        add("block.qr.df4d_cab_door_a", "DF4D Cab Door A");
        add("block.qr.df4d_cab_door_b", "DF4D Cab Door B");
        add("block.qr.df4d_middle_door", "DF4D Middle Door");
        add("block.qr.df4d_floor_d", "DF4D Floor D (put it under the door)");

        // Items
        add("item.qr.steel_plate", "Steel Plate");
        add("item.qr.qr_item", "QR Item");
        add("item.qr.spanner", "Spanner");

        // Tools / signs / catenary
        add("block.qr.bell", "Bell");
        add("block.qr.railway_ballast", "Railway Ballast");
        add("block.qr.railway_ballast_slab", "Railway Ballast Slab");
        add("block.qr.gravel", "Gravel");
        add("block.qr.gravel_slab", "Gravel Slab");
        add("block.qr.ticket_check", "Ticket Check");
        add("block.qr.police", "Police");
        add("block.qr.information", "Information");
        add("block.qr.toilet", "Toilet");
        add("block.qr.sign_post", "Sign Post");
        add("block.qr.first_approach_section_sign", "First Approach Section");
        add("block.qr.second_approach_section_sign", "Second Approach Section");
        add("block.qr.third_approach_section_sign", "Third Approach Section");
        add("block.qr.dual_pantograph_prohibited_sign", "Dual Pantograph Prohibited");
        add("block.qr.automatic_tickets", "Automatic Tickets");
        add("block.qr.entrance", "Entrance");
        add("block.qr.exit", "Exit");
        add("block.qr.railway_tickets", "Railway Tickets");
        add("block.qr.shopping", "Shopping");
        add("block.qr.vip", "VIP");
        add("block.qr.passengers_stopped", "Passengers Stopped");
        add("block.qr.waiting_room", "Waiting Room");
        add("block.qr.china_railway_freight_a", "China Railway Freight A");
        add("block.qr.china_railway_freight_b", "China Railway Freight B");
        add("block.qr.catenary_end", "Catenary End");
        add("block.qr.communication_switching", "Communication Switching");
        add("block.qr.derailer", "Derailer");
        add("block.qr.electrified_zone", "Electrified Zone");
        add("block.qr.fifty_meters_to_buffer_stop", "Fifty Meters To Buffer Stop");
        add("block.qr.locomotive_stopping_position", "Locomotive Stopping Position");
        add("block.qr.no_entry", "No Entry");
        add("block.qr.no_thoroughfare", "No Thoroughfare");
        add("block.qr.non_electrified_zone", "Non Electrified Zone");
        add("block.qr.prepare_to_lower_pantograph", "Prepare To Lower Pantograph");
        add("block.qr.road_rail_vehicle_coordination", "Road Rail Vehicle Coordination");
        add("block.qr.track_scale", "Track Scale");

        // Platforms
        add("block.qr.platform_1", "Platform 1");
        add("block.qr.platform_1_and_2", "Platform 1-2");
        add("block.qr.platform_1_and_2_left", "Platform 1-2 Left");
        add("block.qr.platform_1_and_2_right", "Platform 1-2 Right");
        add("block.qr.platform_1_left", "Platform 1 Left");
        add("block.qr.platform_1_right", "Platform 1 Right");
        add("block.qr.platform_2", "Platform 2");
        add("block.qr.platform_2_and_3", "Platform 2-3");
        add("block.qr.platform_2_and_3_left", "Platform 2-3 Left");
        add("block.qr.platform_2_and_3_right", "Platform 2-3 Right");
        add("block.qr.platform_3", "Platform 3");
        add("block.qr.platform_3_and_4", "Platform 3-4");
        add("block.qr.platform_3_and_4_left", "Platform 3-4 Left");
        add("block.qr.platform_3_and_4_right", "Platform 3-4 Right");
        add("block.qr.platform_4", "Platform 4");
        add("block.qr.platform_4_and_5", "Platform 4-5");
        add("block.qr.platform_4_and_5_left", "Platform 4-5 Left");
        add("block.qr.platform_4_and_5_right", "Platform 4-5 Right");
        add("block.qr.platform_5", "Platform 5");
        add("block.qr.platform_5_and_6", "Platform 5-6");
        add("block.qr.platform_5_and_6_left", "Platform 5-6 Left");
        add("block.qr.platform_5_and_6_right", "Platform 5-6 Right");
        add("block.qr.platform_6", "Platform 6");
        add("block.qr.platform_6_and_7", "Platform 6-7");
        add("block.qr.platform_6_and_7_left", "Platform 6-7 Left");
        add("block.qr.platform_6_and_7_right", "Platform 6-7 Right");
        add("block.qr.platform_7", "Platform 7");
        add("block.qr.platform_7_and_8", "Platform 7-8");
        add("block.qr.platform_7_and_8_left", "Platform 7-8 Left");
        add("block.qr.platform_7_and_8_right", "Platform 7-8 Right");
        add("block.qr.platform_8", "Platform 8");
        add("block.qr.drinking_water", "Drinking Water");
        add("block.qr.crh_emu_stop", "CRH EMU Stop");
        add("block.qr.crh_fight_location", "CRH Fight Location");

        // Tracks
        add("block.qr.track_standard_38kg", "China Railway 38kg/m Standard Track(1435mm)");
        add("block.qr.track_standard_43kg", "China Railway 43kg/m Standard Track(1435mm)");
        add("item.qr.incomplete_track_standard_38kg", "China Railway 38kg/m Standard Track(1435mm,Incomplete)");
        add("item.qr.incomplete_track_standard_43kg", "China Railway 43kg/m Standard Track(1435mm,Incomplete)");
        add("item.qr.segment_38kg", "38kg/m Segment");
        add("item.qr.segment_43kg", "43kg/m Segment");
        add("item.qr.concrete_tie", "Concrete Tie(Standard)");
        add("block.qr.node_track", "Node Track");

        // Gates
        add("block.qr.arrive_gate_block_right", "Arrive Gate Block Right");
        add("block.qr.depart_gate_block_right", "Depart Gate Block Right");
        add("block.qr.gate_block_left", "Gate Block Left");
        add("block.qr.ticket_machine_block", "Ticket Machine Block");
        add("qr.message.ticket_machine_block", "Purchase a ticket requires at least 3 emeralds");

        // Tickets
        add("item.qr.red_ticket", "Red Ticket");
        add("item.qr.blue_ticket", "Blue Ticket");
        add("item.qr.signboard", "Signboard");
        add("tooltip.qr.red_ticket.description_1", "Hold the ticket in your right hand to pass through the gate");
        add("tooltip.qr.red_ticket.description_2", "Only collected when passing the (Arrive Gate Block Right) in Survival mode");

        // Creative tabs
        add("itemGroup.qr.trains", "Trains");
        add("itemGroup.qr.railway_tools", "Railway Tools");
        add("itemGroup.qr.signs", "Railway Signs");
        add("itemGroup.qr.tracks", "Track");
        add("itemGroup.qr.catenary", "Catenary");

        // Keybinds
        add("key.qr.high_horn", "High Horn");
        add("key.qr.low_horn", "Low Horn");
        add("category.qr.horns", "Train Horns");
    }
}