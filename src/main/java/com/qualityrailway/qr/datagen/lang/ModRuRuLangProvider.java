package com.qualityrailway.qr.datagen.lang;

import com.qualityrailway.qr.qr;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModRuRuLangProvider extends LanguageProvider {
    public ModRuRuLangProvider(PackOutput output) {
        super(output, qr.MODID, "ru_ru");
    }

    @Override
    protected void addTranslations() {
        add("block.qr.c70_left_end_board", "C70 левая торцевая стенка");
        add("block.qr.c70_right_end_board", "C70 правая торцевая стенка");
        add("block.qr.c70_front_board", "C70 передняя панель");
        add("block.qr.c70_left_board", "C70 левая боковая панель");
        add("block.qr.c70_door", "C70 дверь");
        add("block.qr.c70_floor", "C70 пол");
        add("block.qr.gq70_end_tank", "GQ70 торцевая стенка");
        add("block.qr.gq70_tank_a", "GQ70 цистерна A");
        add("block.qr.gq70_tank_b", "GQ70 цистерна B");
        add("block.qr.gq70_tank_c", "GQ70 цистерна C");
        add("block.qr.df7g_cab", "DF7G кабина");
        add("block.qr.df7g_cowcatcher_a", "DF7G передний путеочиститель");
        add("block.qr.df7g_cowcatcher_b", "DF7G задний путеочиститель");
        add("block.qr.df7g_floor_a", "DF7G пол A");
        add("block.qr.df7g_floor_b", "DF7G пол B");
        add("block.qr.df7g_floor_c", "DF7G пол C");
        add("block.qr.df7g_floor_d", "DF7G пол D");
        add("block.qr.df7g_floor_e", "DF7G пол E");
        add("block.qr.df7g_floor_f", "DF7G пол F");
        add("block.qr.df7g_enclosure_a", "DF7G корпус A");
        add("block.qr.df7g_enclosure_b", "DF7G корпус B");
        add("block.qr.df7g_enclosure_c", "DF7G корпус C");
        add("block.qr.df7g_enclosure_d", "DF7G корпус D");
        add("block.qr.df7g_enclosure_e", "DF7G корпус E");
        add("block.qr.df7g_enclosure_f", "DF7G корпус F");
        add("block.qr.df7g_enclosure_end", "DF7G корпус (хвост)");
        add("block.qr.df4d_cab", "DF4D кабина");
        add("block.qr.df4d_chimney_a", "DF4D дымовая труба");
        add("block.qr.df4d_floor_a", "DF4D пол A");
        add("block.qr.df4d_floor_b", "DF4D пол B");
        add("block.qr.df4d_floor_c", "DF4D пол C");
        add("block.qr.df4d_left_board_a", "DF4D левая торцевая стенка A");
        add("block.qr.df4d_left_board_b", "DF4D левая торцевая стенка B");
        add("block.qr.df4d_left_board_c", "DF4D левая торцевая стенка C");
        add("block.qr.df4d_left_board_d", "DF4D левая торцевая стенка D");
        add("block.qr.df4d_left_board_e", "DF4D левая торцевая стенка E");
        add("block.qr.df4d_left_board_f", "DF4D левая торцевая стенка F");
        add("block.qr.df4d_left_board_g", "DF4D левая торцевая стенка G");
        add("block.qr.df4d_radiator_a", "DF4D радиатор A");
        add("block.qr.df4d_radiator_b", "DF4D радиатор B");
        add("block.qr.df4d_right_board_a", "DF4D правая торцевая стенка A");
        add("block.qr.df4d_right_board_b", "DF4D правая торцевая стенка B");
        add("block.qr.df4d_right_board_c", "DF4D правая торцевая стенка C");
        add("block.qr.df4d_right_board_d", "DF4D правая торцевая стенка D");
        add("block.qr.df4d_right_board_e", "DF4D правая торцевая стенка E");
        add("block.qr.df4d_right_board_f", "DF4D правая торцевая стенка F");
        add("block.qr.df4d_right_board_g", "DF4D правая торцевая стенка G");
        add("block.qr.df4d_roof_a", "DF4D крыша A");
        add("block.qr.df4d_roof_b", "DF4D крыша B");
        add("block.qr.df4d_roof_c", "DF4D крыша C");
        add("block.qr.df4d_roof_d", "DF4D крыша D");
        add("block.qr.df4d_roof_e", "DF4D крыша E");
        add("block.qr.df4d_cab_door_a", "DF4D дверь кабины A");
        add("block.qr.df4d_cab_door_b", "DF4D дверь кабины B");
        add("block.qr.df4d_middle_door", "DF4D дверь машинного отделения");
        add("block.qr.df4d_floor_d", "DF4D пол D (под дверь)");

        add("item.qr.steel_plate", "Стальная плита");
        add("item.qr.qr_item", "QR Item");
        add("item.qr.spanner", "Гаечный ключ");

        add("block.qr.bell", "Колокол отправления");
        add("block.qr.railway_ballast", "Балласт");
        add("block.qr.railway_ballast_slab", "Плита балласта");
        add("block.qr.gravel", "Гравий");
        add("block.qr.gravel_slab", "Плита гравия");

        add("block.qr.ticket_check", "Контроль билетов");
        add("block.qr.police", "Полиция");
        add("block.qr.information", "Справочная");
        add("block.qr.toilet", "Туалет");
        add("block.qr.sign_post", "Столб для знаков");
        add("block.qr.first_approach_section_sign", "Первый участок приближения");
        add("block.qr.second_approach_section_sign", "Второй участок приближения");
        add("block.qr.third_approach_section_sign", "Третий участок приближения");
        add("block.qr.dual_pantograph_prohibited_sign", "Два токоприёмника запрещены");
        add("block.qr.automatic_tickets", "Билетный автомат");
        add("block.qr.entrance", "Вход на ЖД");
        add("block.qr.exit", "Выход с ЖД");
        add("block.qr.railway_tickets", "Касса");
        add("block.qr.shopping", "Магазин");
        add("block.qr.vip", "VIP");
        add("block.qr.passengers_stopped", "Проход пассажирам запрещён");
        add("block.qr.waiting_room", "Зал ожидания");
        add("block.qr.china_railway_freight_a", "Китайская ЖД грузовой A");
        add("block.qr.china_railway_freight_b", "Китайская ЖД грузовой B");
        add("block.qr.catenary_end", "Конец контактной сети");
        add("block.qr.communication_switching", "Коммутационный переход");
        add("block.qr.derailer", "Сбрасыватель");
        add("block.qr.electrified_zone", "Электрифицированный участок");
        add("block.qr.fifty_meters_to_buffer_stop", "50 м до упора");
        add("block.qr.locomotive_stopping_position", "Место остановки локомотива");
        add("block.qr.no_entry", "Вход запрещён");
        add("block.qr.no_thoroughfare", "Проезд запрещён");
        add("block.qr.non_electrified_zone", "Неэлектрифицированный участок");
        add("block.qr.prepare_to_lower_pantograph", "Подготовка к опусканию токоприёмника");
        add("block.qr.road_rail_vehicle_coordination", "Взаимодействие с автодрезиной");
        add("block.qr.track_scale", "Вагонные весы");

        add("block.qr.platform_1", "Платформа 1");
        add("block.qr.platform_1_and_2", "Платформа 1-2");
        add("block.qr.platform_1_and_2_left", "Платформа 1-2 лево");
        add("block.qr.platform_1_and_2_right", "Платформа 1-2 право");
        add("block.qr.platform_1_left", "Платформа 1 лево");
        add("block.qr.platform_1_right", "Платформа 1 право");
        add("block.qr.platform_2", "Платформа 2");
        add("block.qr.platform_2_and_3", "Платформа 2-3");
        add("block.qr.platform_2_and_3_left", "Платформа 2-3 лево");
        add("block.qr.platform_2_and_3_right", "Платформа 2-3 право");
        add("block.qr.platform_3", "Платформа 3");
        add("block.qr.platform_3_and_4", "Платформа 3-4");
        add("block.qr.platform_3_and_4_left", "Платформа 3-4 лево");
        add("block.qr.platform_3_and_4_right", "Платформа 3-4 право");
        add("block.qr.platform_4", "Платформа 4");
        add("block.qr.platform_4_and_5", "Платформа 4-5");
        add("block.qr.platform_4_and_5_left", "Платформа 4-5 лево");
        add("block.qr.platform_4_and_5_right", "Платформа 4-5 право");
        add("block.qr.platform_5", "Платформа 5");
        add("block.qr.platform_5_and_6", "Платформа 5-6");
        add("block.qr.platform_5_and_6_left", "Платформа 5-6 лево");
        add("block.qr.platform_5_and_6_right", "Платформа 5-6 право");
        add("block.qr.platform_6", "Платформа 6");
        add("block.qr.platform_6_and_7", "Платформа 6-7");
        add("block.qr.platform_6_and_7_left", "Платформа 6-7 лево");
        add("block.qr.platform_6_and_7_right", "Платформа 6-7 право");
        add("block.qr.platform_7", "Платформа 7");
        add("block.qr.platform_7_and_8", "Платформа 7-8");
        add("block.qr.platform_7_and_8_left", "Платформа 7-8 лево");
        add("block.qr.platform_7_and_8_right", "Платформа 7-8 право");
        add("block.qr.platform_8", "Платформа 8");
        add("block.qr.drinking_water", "Питьевая вода");
        add("block.qr.crh_emu_stop", "Место остановки CRH");
        add("block.qr.crh_fight_location", "Место драки CRH");

        add("block.qr.track_standard_38kg", "Китайская ЖД, рельс 38кг/м (1435мм)");
        add("block.qr.track_standard_43kg", "Китайская ЖД, рельс 43кг/м (1435мм)");
        add("item.qr.incomplete_track_standard_38kg", "Китайская ЖД, рельс 38кг/м (1435мм, не готов)");
        add("item.qr.incomplete_track_standard_43kg", "Китайская ЖД, рельс 43кг/м (1435мм, не готов)");
        add("item.qr.segment_38kg", "Рельс 38кг/м");
        add("item.qr.segment_43kg", "Рельс 43кг/м");
        add("item.qr.concrete_tie", "Бетонная шпала (стандарт)");
        add("block.qr.node_track", "Узловой путь");

        add("block.qr.arrive_gate_block_right", "Турникет на выход (справа)");
        add("block.qr.depart_gate_block_right", "Турникет на вход (справа)");
        add("block.qr.gate_block_left", "Турникет (слева)");
        add("block.qr.ticket_machine_block", "Билетный автомат");
        add("qr.message.ticket_machine_block", "Для покупки билета нужно минимум 3 изумруда");

        add("item.qr.red_ticket", "Красный билет");
        add("item.qr.blue_ticket", "Синий билет");
        add("item.qr.signboard", "Табличка");
        add("tooltip.qr.red_ticket.description_1", "Держите билет в правой руке, чтобы пройти турникет");
        add("tooltip.qr.red_ticket.description_2", "Возвращается только в режиме выживания (турникет на выход, справа)");

        add("itemGroup.qr.trains", "Подвижной состав");
        add("itemGroup.qr.railway_tools", "ЖД инструменты");
        add("itemGroup.qr.signs", "ЖД знаки");
        add("itemGroup.qr.tracks", "ЖД пути");
        add("itemGroup.qr.catenary", "Контактная сеть");

        add("key.qr.high_horn", "Высокий гудок");
        add("key.qr.low_horn", "Низкий гудок");
        add("category.qr.horns", "Гудки локомотива");
    }
}