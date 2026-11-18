package com.qualityrailway.qr.datagen.lang;

import com.qualityrailway.qr.qr;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModKoKrLangProvider extends LanguageProvider {
    public ModKoKrLangProvider(PackOutput output) {
        super(output, qr.MODID, "ko_kr");
    }

    @Override
    protected void addTranslations() {
        add("block.qr.c70_left_end_board", "C70 좌측 단면");
        add("block.qr.c70_right_end_board", "C70 우측 단면");
        add("block.qr.c70_front_board", "C70 전면 패널");
        add("block.qr.c70_left_board", "C70 좌측 패널");
        add("block.qr.c70_door", "C70 도어");
        add("block.qr.c70_floor", "C70 바닥");
        add("block.qr.gq70_end_tank", "GQ70 단면");
        add("block.qr.gq70_tank_a", "GQ70 탱크 A");
        add("block.qr.gq70_tank_b", "GQ70 탱크 B");
        add("block.qr.gq70_tank_c", "GQ70 탱크 C");
        add("block.qr.df7g_cab", "DF7G 운전실");
        add("block.qr.df7g_cowcatcher_a", "DF7G 전면 배장기");
        add("block.qr.df7g_cowcatcher_b", "DF7G 후면 배장기");
        add("block.qr.df7g_floor_a", "DF7G 바닥 A");
        add("block.qr.df7g_floor_b", "DF7G 바닥 B");
        add("block.qr.df7g_floor_c", "DF7G 바닥 C");
        add("block.qr.df7g_floor_d", "DF7G 바닥 D");
        add("block.qr.df7g_floor_e", "DF7G 바닥 E");
        add("block.qr.df7g_floor_f", "DF7G 바닥 F");
        add("block.qr.df7g_enclosure_a", "DF7G 외장 A");
        add("block.qr.df7g_enclosure_b", "DF7G 외장 B");
        add("block.qr.df7g_enclosure_c", "DF7G 외장 C");
        add("block.qr.df7g_enclosure_d", "DF7G 외장 D");
        add("block.qr.df7g_enclosure_e", "DF7G 외장 E");
        add("block.qr.df7g_enclosure_f", "DF7G 외장 F");
        add("block.qr.df7g_enclosure_end", "DF7G 외장 끝");
        add("block.qr.df4d_cab", "DF4D 운전실");
        add("block.qr.df4d_chimney_a", "DF4D 굴뚝");
        add("block.qr.df4d_floor_a", "DF4D 바닥 A");
        add("block.qr.df4d_floor_b", "DF4D 바닥 B");
        add("block.qr.df4d_floor_c", "DF4D 바닥 C");
        add("block.qr.df4d_left_board_a", "DF4D 좌측 단면 A");
        add("block.qr.df4d_left_board_b", "DF4D 좌측 단면 B");
        add("block.qr.df4d_left_board_c", "DF4D 좌측 단면 C");
        add("block.qr.df4d_left_board_d", "DF4D 좌측 단면 D");
        add("block.qr.df4d_left_board_e", "DF4D 좌측 단면 E");
        add("block.qr.df4d_left_board_f", "DF4D 좌측 단면 F");
        add("block.qr.df4d_left_board_g", "DF4D 좌측 단면 G");
        add("block.qr.df4d_radiator_a", "DF4D 라디에이터 A");
        add("block.qr.df4d_radiator_b", "DF4D 라디에이터 B");
        add("block.qr.df4d_right_board_a", "DF4D 우측 단면 A");
        add("block.qr.df4d_right_board_b", "DF4D 우측 단면 B");
        add("block.qr.df4d_right_board_c", "DF4D 우측 단면 C");
        add("block.qr.df4d_right_board_d", "DF4D 우측 단면 D");
        add("block.qr.df4d_right_board_e", "DF4D 우측 단면 E");
        add("block.qr.df4d_right_board_f", "DF4D 우측 단면 F");
        add("block.qr.df4d_right_board_g", "DF4D 우측 단면 G");
        add("block.qr.df4d_roof_a", "DF4D 지붕 A");
        add("block.qr.df4d_roof_b", "DF4D 지붕 B");
        add("block.qr.df4d_roof_c", "DF4D 지붕 C");
        add("block.qr.df4d_roof_d", "DF4D 지붕 D");
        add("block.qr.df4d_roof_e", "DF4D 지붕 E");
        add("block.qr.df4d_cab_door_a", "DF4D 운전실 문 A");
        add("block.qr.df4d_cab_door_b", "DF4D 운전실 문 B");
        add("block.qr.df4d_middle_door", "DF4D 기관실 문");
        add("block.qr.df4d_floor_d", "DF4D 바닥 D (문 아래에 배치)");

        add("item.qr.steel_plate", "강판");
        add("item.qr.qr_item", "QR Item");
        add("item.qr.spanner", "스패너");

        add("block.qr.bell", "출발 벨");
        add("block.qr.railway_ballast", "밸러스트");
        add("block.qr.railway_ballast_slab", "밸러스트 반 블록");
        add("block.qr.gravel", "자갈");
        add("block.qr.gravel_slab", "자갈 반 블록");

        add("block.qr.ticket_check", "개찰구");
        add("block.qr.police", "경찰실");
        add("block.qr.information", "안내소");
        add("block.qr.toilet", "화장실");
        add("block.qr.sign_post", "표지 기둥");
        add("block.qr.first_approach_section_sign", "제1 접근");
        add("block.qr.second_approach_section_sign", "제2 접근");
        add("block.qr.third_approach_section_sign", "제3 접근");
        add("block.qr.dual_pantograph_prohibited_sign", "쌍 팬터그래프 금지");
        add("block.qr.automatic_tickets", "자동 발권기");
        add("block.qr.entrance", "철도 입구");
        add("block.qr.exit", "철도 출구");
        add("block.qr.railway_tickets", "매표소");
        add("block.qr.shopping", "매점");
        add("block.qr.vip", "VIP");
        add("block.qr.passengers_stopped", "여객 통행 금지");
        add("block.qr.waiting_room", "대합실");
        add("block.qr.china_railway_freight_a", "중국 철도 화물 A");
        add("block.qr.china_railway_freight_b", "중국 철도 화물 B");
        add("block.qr.catenary_end", "전차선 종단");
        add("block.qr.communication_switching", "통신 전환");
        add("block.qr.derailer", "탈선기");
        add("block.qr.electrified_zone", "유전 구간");
        add("block.qr.fifty_meters_to_buffer_stop", "차막이까지 50m");
        add("block.qr.locomotive_stopping_position", "기관차 정차 위치");
        add("block.qr.no_entry", "진입 금지");
        add("block.qr.no_thoroughfare", "통행 금지");
        add("block.qr.non_electrified_zone", "무전 구간");
        add("block.qr.prepare_to_lower_pantograph", "팬터그래프 하강 준비");
        add("block.qr.road_rail_vehicle_coordination", "궤도차량 연동");
        add("block.qr.track_scale", "궤도 저울");

        add("block.qr.platform_1", "승강장 1");
        add("block.qr.platform_1_and_2", "승강장 1-2");
        add("block.qr.platform_1_and_2_left", "승강장 1-2 좌");
        add("block.qr.platform_1_and_2_right", "승강장 1-2 우");
        add("block.qr.platform_1_left", "승강장 1 좌");
        add("block.qr.platform_1_right", "승강장 1 우");
        add("block.qr.platform_2", "승강장 2");
        add("block.qr.platform_2_and_3", "승강장 2-3");
        add("block.qr.platform_2_and_3_left", "승강장 2-3 좌");
        add("block.qr.platform_2_and_3_right", "승강장 2-3 우");
        add("block.qr.platform_3", "승강장 3");
        add("block.qr.platform_3_and_4", "승강장 3-4");
        add("block.qr.platform_3_and_4_left", "승강장 3-4 좌");
        add("block.qr.platform_3_and_4_right", "승강장 3-4 우");
        add("block.qr.platform_4", "승강장 4");
        add("block.qr.platform_4_and_5", "승강장 4-5");
        add("block.qr.platform_4_and_5_left", "승강장 4-5 좌");
        add("block.qr.platform_4_and_5_right", "승강장 4-5 우");
        add("block.qr.platform_5", "승강장 5");
        add("block.qr.platform_5_and_6", "승강장 5-6");
        add("block.qr.platform_5_and_6_left", "승강장 5-6 좌");
        add("block.qr.platform_5_and_6_right", "승강장 5-6 우");
        add("block.qr.platform_6", "승강장 6");
        add("block.qr.platform_6_and_7", "승강장 6-7");
        add("block.qr.platform_6_and_7_left", "승강장 6-7 좌");
        add("block.qr.platform_6_and_7_right", "승강장 6-7 우");
        add("block.qr.platform_7", "승강장 7");
        add("block.qr.platform_7_and_8", "승강장 7-8");
        add("block.qr.platform_7_and_8_left", "승강장 7-8 좌");
        add("block.qr.platform_7_and_8_right", "승강장 7-8 우");
        add("block.qr.platform_8", "승강장 8");
        add("block.qr.drinking_water", "음용수");
        add("block.qr.crh_emu_stop", "CRH 전동차 정차 위치");
        add("block.qr.crh_fight_location", "CRH 싸움 위치");

        add("block.qr.track_standard_38kg", "중국 철도 38kg/m 표준궤(1435mm)");
        add("block.qr.track_standard_43kg", "중국 철도 43kg/m 표준궤(1435mm)");
        add("item.qr.incomplete_track_standard_38kg", "중국 철도 38kg/m 표준궤(1435mm,반제품)");
        add("item.qr.incomplete_track_standard_43kg", "중국 철도 43kg/m 표준궤(1435mm,반제품)");
        add("item.qr.segment_38kg", "38kg/m 레일");
        add("item.qr.segment_43kg", "43kg/m 레일");
        add("item.qr.concrete_tie", "콘크리트 침목(표준)");
        add("block.qr.node_track", "노드 레일");

        add("block.qr.arrive_gate_block_right", "출구 개찰구 우측");
        add("block.qr.depart_gate_block_right", "입구 개찰구 우측");
        add("block.qr.gate_block_left", "개찰구 좌측");
        add("block.qr.ticket_machine_block", "발권기");
        add("qr.message.ticket_machine_block", "승차권 구매에는 에메랄드 3개 이상이 필요합니다");

        add("item.qr.red_ticket", "빨간 승차권");
        add("item.qr.blue_ticket", "파란 승차권");
        add("item.qr.signboard", "표지판");
        add("tooltip.qr.red_ticket.description_1", "오른손에 승차권을 들고 개찰구 통과");
        add("tooltip.qr.red_ticket.description_2", "생존 모드에서만 (출구 개찰구 우측)에서 회수됩니다");

        add("itemGroup.qr.trains", "철도 차량");
        add("itemGroup.qr.railway_tools", "철도 도구");
        add("itemGroup.qr.signs", "철도 표지");
        add("itemGroup.qr.tracks", "철도 선로");
        add("itemGroup.qr.catenary", "전차선");

        add("key.qr.high_horn", "고음 경적");
        add("key.qr.low_horn", "저음 경적");
        add("category.qr.horns", "기관차 경적");
    }
}