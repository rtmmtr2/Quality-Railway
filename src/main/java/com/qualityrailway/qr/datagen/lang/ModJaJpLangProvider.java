package com.qualityrailway.qr.datagen.lang;

import com.qualityrailway.qr.qr;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModJaJpLangProvider extends LanguageProvider {
    public ModJaJpLangProvider(PackOutput output) {
        super(output, qr.MODID, "ja_jp");
    }

    @Override
    protected void addTranslations() {
        add("block.qr.c70_left_end_board", "C70 左端面");
        add("block.qr.c70_right_end_board", "C70 右端面");
        add("block.qr.c70_front_board", "C70 正面パネル");
        add("block.qr.c70_left_board", "C70 左側面パネル");
        add("block.qr.c70_door", "C70 扉");
        add("block.qr.c70_floor", "C70 床");
        add("block.qr.gq70_end_tank", "GQ70 端面");
        add("block.qr.gq70_tank_a", "GQ70 タンク A");
        add("block.qr.gq70_tank_b", "GQ70 タンク B");
        add("block.qr.gq70_tank_c", "GQ70 タンク C");
        add("block.qr.df7g_cab", "DF7G 運転室");
        add("block.qr.df7g_cowcatcher_a", "DF7G 前面排障器");
        add("block.qr.df7g_cowcatcher_b", "DF7G 後面排障器");
        add("block.qr.df7g_floor_a", "DF7G 床 A");
        add("block.qr.df7g_floor_b", "DF7G 床 B");
        add("block.qr.df7g_floor_c", "DF7G 床 C");
        add("block.qr.df7g_floor_d", "DF7G 床 D");
        add("block.qr.df7g_floor_e", "DF7G 床 E");
        add("block.qr.df7g_floor_f", "DF7G 床 F");
        add("block.qr.df7g_enclosure_a", "DF7G 外殻 A");
        add("block.qr.df7g_enclosure_b", "DF7G 外殻 B");
        add("block.qr.df7g_enclosure_c", "DF7G 外殻 C");
        add("block.qr.df7g_enclosure_d", "DF7G 外殻 D");
        add("block.qr.df7g_enclosure_e", "DF7G 外殻 E");
        add("block.qr.df7g_enclosure_f", "DF7G 外殻 F");
        add("block.qr.df7g_enclosure_end", "DF7G 外殻 末尾");
        add("block.qr.df4d_cab", "DF4D 運転室");
        add("block.qr.df4d_chimney_a", "DF4D 煙突");
        add("block.qr.df4d_floor_a", "DF4D 床 A");
        add("block.qr.df4d_floor_b", "DF4D 床 B");
        add("block.qr.df4d_floor_c", "DF4D 床 C");
        add("block.qr.df4d_left_board_a", "DF4D 左端面 A");
        add("block.qr.df4d_left_board_b", "DF4D 左端面 B");
        add("block.qr.df4d_left_board_c", "DF4D 左端面 C");
        add("block.qr.df4d_left_board_d", "DF4D 左端面 D");
        add("block.qr.df4d_left_board_e", "DF4D 左端面 E");
        add("block.qr.df4d_left_board_f", "DF4D 左端面 F");
        add("block.qr.df4d_left_board_g", "DF4D 左端面 G");
        add("block.qr.df4d_radiator_a", "DF4D ラジエーター A");
        add("block.qr.df4d_radiator_b", "DF4D ラジエーター B");
        add("block.qr.df4d_right_board_a", "DF4D 右端面 A");
        add("block.qr.df4d_right_board_b", "DF4D 右端面 B");
        add("block.qr.df4d_right_board_c", "DF4D 右端面 C");
        add("block.qr.df4d_right_board_d", "DF4D 右端面 D");
        add("block.qr.df4d_right_board_e", "DF4D 右端面 E");
        add("block.qr.df4d_right_board_f", "DF4D 右端面 F");
        add("block.qr.df4d_right_board_g", "DF4D 右端面 G");
        add("block.qr.df4d_roof_a", "DF4D 屋根 A");
        add("block.qr.df4d_roof_b", "DF4D 屋根 B");
        add("block.qr.df4d_roof_c", "DF4D 屋根 C");
        add("block.qr.df4d_roof_d", "DF4D 屋根 D");
        add("block.qr.df4d_roof_e", "DF4D 屋根 E");
        add("block.qr.df4d_cab_door_a", "DF4D 運転室扉 A");
        add("block.qr.df4d_cab_door_b", "DF4D 運転室扉 B");
        add("block.qr.df4d_middle_door", "DF4D 機械室扉");
        add("block.qr.df4d_floor_d", "DF4D 床 D（扉の下に設置）");

        add("item.qr.steel_plate", "鋼板");
        add("item.qr.qr_item", "QR Item");
        add("item.qr.spanner", "スパナ");

        add("block.qr.bell", "出発ベル");
        add("block.qr.railway_ballast", "バラスト");
        add("block.qr.railway_ballast_slab", "バラストハーフブロック");
        add("block.qr.gravel", "砂利");
        add("block.qr.gravel_slab", "砂利ハーフブロック");

        add("block.qr.ticket_check", "改札");
        add("block.qr.police", "警察詰所");
        add("block.qr.information", "案内所");
        add("block.qr.toilet", "トイレ");
        add("block.qr.sign_post", "標識柱");
        add("block.qr.first_approach_section_sign", "第一接近");
        add("block.qr.second_approach_section_sign", "第二接近");
        add("block.qr.third_approach_section_sign", "第三接近");
        add("block.qr.dual_pantograph_prohibited_sign", "双パンタ禁止");
        add("block.qr.automatic_tickets", "自動券売機");
        add("block.qr.entrance", "鉄道入口");
        add("block.qr.exit", "鉄道出口");
        add("block.qr.railway_tickets", "きっぷうりば");
        add("block.qr.shopping", "売店");
        add("block.qr.vip", "VIP");
        add("block.qr.passengers_stopped", "旅客立入禁止");
        add("block.qr.waiting_room", "待合室");
        add("block.qr.china_railway_freight_a", "中国鉄道貨物 A");
        add("block.qr.china_railway_freight_b", "中国鉄道貨物 B");
        add("block.qr.catenary_end", "架線終端");
        add("block.qr.communication_switching", "通信切替");
        add("block.qr.derailer", "脱線器");
        add("block.qr.electrified_zone", "有電区");
        add("block.qr.fifty_meters_to_buffer_stop", "車止めまで 50 m");
        add("block.qr.locomotive_stopping_position", "機関車停止位置");
        add("block.qr.no_entry", "進入禁止");
        add("block.qr.no_thoroughfare", "通行禁止");
        add("block.qr.non_electrified_zone", "無電区");
        add("block.qr.prepare_to_lower_pantograph", "パンタ下げ準備");
        add("block.qr.road_rail_vehicle_coordination", "軌陸車連携");
        add("block.qr.track_scale", "軌道秤");

        add("block.qr.platform_1", "ホーム 1");
        add("block.qr.platform_1_and_2", "ホーム 1-2");
        add("block.qr.platform_1_and_2_left", "ホーム 1-2 左");
        add("block.qr.platform_1_and_2_right", "ホーム 1-2 右");
        add("block.qr.platform_1_left", "ホーム 1 左");
        add("block.qr.platform_1_right", "ホーム 1 右");
        add("block.qr.platform_2", "ホーム 2");
        add("block.qr.platform_2_and_3", "ホーム 2-3");
        add("block.qr.platform_2_and_3_left", "ホーム 2-3 左");
        add("block.qr.platform_2_and_3_right", "ホーム 2-3 右");
        add("block.qr.platform_3", "ホーム 3");
        add("block.qr.platform_3_and_4", "ホーム 3-4");
        add("block.qr.platform_3_and_4_left", "ホーム 3-4 左");
        add("block.qr.platform_3_and_4_right", "ホーム 3-4 右");
        add("block.qr.platform_4", "ホーム 4");
        add("block.qr.platform_4_and_5", "ホーム 4-5");
        add("block.qr.platform_4_and_5_left", "ホーム 4-5 左");
        add("block.qr.platform_4_and_5_right", "ホーム 4-5 右");
        add("block.qr.platform_5", "ホーム 5");
        add("block.qr.platform_5_and_6", "ホーム 5-6");
        add("block.qr.platform_5_and_6_left", "ホーム 5-6 左");
        add("block.qr.platform_5_and_6_right", "ホーム 5-6 右");
        add("block.qr.platform_6", "ホーム 6");
        add("block.qr.platform_6_and_7", "ホーム 6-7");
        add("block.qr.platform_6_and_7_left", "ホーム 6-7 左");
        add("block.qr.platform_6_and_7_right", "ホーム 6-7 右");
        add("block.qr.platform_7", "ホーム 7");
        add("block.qr.platform_7_and_8", "ホーム 7-8");
        add("block.qr.platform_7_and_8_left", "ホーム 7-8 左");
        add("block.qr.platform_7_and_8_right", "ホーム 7-8 右");
        add("block.qr.platform_8", "ホーム 8");
        add("block.qr.drinking_water", "飲用水");
        add("block.qr.crh_emu_stop", "CRH 電車停止位置");
        add("block.qr.crh_fight_location", "CRH 喧嘩位置");

        add("block.qr.track_standard_38kg", "中国鉄道 38kg/m 標準軌(1435mm)");
        add("block.qr.track_standard_43kg", "中国鉄道 43kg/m 標準軌(1435mm)");
        add("item.qr.incomplete_track_standard_38kg", "中国鉄道 38kg/m 標準軌(1435mm,半完成)");
        add("item.qr.incomplete_track_standard_43kg", "中国鉄道 43kg/m 標準軌(1435mm,半完成)");
        add("item.qr.segment_38kg", "38kg/m レール");
        add("item.qr.segment_43kg", "43kg/m レール");
        add("item.qr.concrete_tie", "コンクリート枕木(標準)");
        add("block.qr.node_track", "ノードレール");

        add("block.qr.arrive_gate_block_right", "出場改札機 右");
        add("block.qr.depart_gate_block_right", "入場改札機 右");
        add("block.qr.gate_block_left", "改札機 左");
        add("block.qr.ticket_machine_block", "券売機");
        add("qr.message.ticket_machine_block", "切符の購入にはエメラルドが 3 個以上必要です");

        add("item.qr.red_ticket", "赤い切符");
        add("item.qr.blue_ticket", "青い切符");
        add("item.qr.signboard", "標識板");
        add("tooltip.qr.red_ticket.description_1", "切符を右手に持って改札を通る");
        add("tooltip.qr.red_ticket.description_2", "サバイバルモードでのみ（出場改札機 右）で回収される");

        add("itemGroup.qr.trains", "鉄道車両");
        add("itemGroup.qr.railway_tools", "鉄道ツール");
        add("itemGroup.qr.signs", "鉄道標識");
        add("itemGroup.qr.tracks", "鉄道線路");
        add("itemGroup.qr.catenary", "架線");

        add("key.qr.high_horn", "高音ホーン");
        add("key.qr.low_horn", "低音ホーン");
        add("category.qr.horns", "機関車ホーン");
    }
}