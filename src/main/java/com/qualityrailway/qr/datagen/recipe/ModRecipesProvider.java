package com.qualityrailway.qr.datagen.recipe;

import com.qualityrailway.qr.items.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

public class ModRecipesProvider extends RecipeProvider {

    public ModRecipesProvider(PackOutput output) {
        super(output);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> w) {
        ItemLike steel = ModItems.steel_plate.get();
        ItemLike red = Items.RED_DYE;
        ItemLike black = Items.BLACK_DYE;
        ItemLike gray = Items.GRAY_DYE;
        ItemLike white = Items.WHITE_DYE;
        ItemLike lightBlue = Items.LIGHT_BLUE_DYE;
        ItemLike blue = Items.BLUE_DYE;
        ItemLike green = Items.GREEN_DYE;
        ItemLike redstone = Items.REDSTONE;
        ItemLike glassPane = Items.GLASS_PANE;
        ItemLike planks = Items.OAK_PLANKS;

        // ===== 工具 / 基础 =====
        shaped(w, ModItems.steel_plate.get(), RecipeCategory.MISC,
                new String[]{" S ", "SSS", " S "},
                'S', Items.IRON_INGOT);

        shaped(w, ModItems.bell.get(), RecipeCategory.REDSTONE,
                new String[]{" T ", "SSS", " T "},
                'S', Items.COBBLESTONE, 'T', redstone);
        // ===== C70 =====
        shaped(w, ModItems.c70_door.get(), RecipeCategory.MISC,
                new String[]{" S ", "SSS", " ST"},
                'S', steel, 'T', black);
        shaped(w, ModItems.c70_floor.get(), RecipeCategory.MISC,
                new String[]{"TS ", "SSS", " S "},
                'S', steel, 'T', black);
        shaped(w, ModItems.c70_front_board.get(), RecipeCategory.MISC,
                new String[]{" S ", "SSS", "TST"},
                'S', steel, 'T', black);
        shaped(w, ModItems.c70_left_board.get(), RecipeCategory.MISC,
                new String[]{"TS ", "SSS", " ST"},
                'S', steel, 'T', black);
        shaped(w, ModItems.c70_left_end_board.get(), RecipeCategory.MISC,
                new String[]{"TS ", "SSS", "TS "},
                'S', steel, 'T', black);
        shaped(w, ModItems.c70_right_end_board.get(), RecipeCategory.MISC,
                new String[]{" ST", "SSS", " ST"},
                'S', steel, 'T', black);

        // ===== GQ70 =====
        shaped(w, ModItems.gq70_end_tank.get(), RecipeCategory.MISC,
                new String[]{"SSS", "S S", "R T"},
                'S', steel, 'T', white, 'R', red);
        shaped(w, ModItems.gq70_tank_a.get(), RecipeCategory.MISC,
                new String[]{"S S", "S S", "R T"},
                'S', steel, 'T', white, 'R', red);
        shaped(w, ModItems.gq70_tank_b.get(), RecipeCategory.MISC,
                new String[]{"SSS", "S S", "T R"},
                'S', steel, 'T', white, 'R', red);
        shaped(w, ModItems.gq70_tank_c.get(), RecipeCategory.MISC,
                new String[]{"SSS", "SSS", "R T"},
                'S', steel, 'T', white, 'R', red);

        // ===== DF7G =====
        shaped(w, ModItems.df7g_cab.get(), RecipeCategory.MISC,
                new String[]{"S S", "RRR", "SSS"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_cowcatcher_a.get(), RecipeCategory.MISC,
                new String[]{"S S", "RSR", "SRS"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_cowcatcher_b.get(), RecipeCategory.MISC,
                new String[]{"SRS", "RSR", "S S"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_a.get(), RecipeCategory.MISC,
                new String[]{"SS ", "RS ", "SS "},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_b.get(), RecipeCategory.MISC,
                new String[]{"SSS", "SSR", "SSR"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_c.get(), RecipeCategory.MISC,
                new String[]{"SR ", "SR ", "SR "},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_d.get(), RecipeCategory.MISC,
                new String[]{"SRS", "SRS", "SRS"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_e.get(), RecipeCategory.MISC,
                new String[]{"SR ", "SRS", "SRS"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_f.get(), RecipeCategory.MISC,
                new String[]{"SRR", "SRR", "SRR"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_enclosure_end.get(), RecipeCategory.MISC,
                new String[]{"RRR", "SSS", "RSR"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df7g_floor_a.get(), RecipeCategory.MISC,
                new String[]{" R ", " T ", "S S"},
                'S', steel, 'R', red, 'T', gray);
        shaped(w, ModItems.df7g_floor_b.get(), RecipeCategory.MISC,
                new String[]{"R R", " T ", "S S"},
                'S', steel, 'R', red, 'T', gray);
        shaped(w, ModItems.df7g_floor_c.get(), RecipeCategory.MISC,
                new String[]{"RRS", " T ", "S S"},
                'S', steel, 'R', red, 'T', gray);
        shaped(w, ModItems.df7g_floor_d.get(), RecipeCategory.MISC,
                new String[]{"S S", " T ", "RRS"},
                'S', steel, 'R', red, 'T', gray);
        shaped(w, ModItems.df7g_floor_e.get(), RecipeCategory.MISC,
                new String[]{"SRR", " T ", "SSS"},
                'S', steel, 'R', red, 'T', gray);
        shaped(w, ModItems.df7g_floor_f.get(), RecipeCategory.MISC,
                new String[]{"SSS", " T ", "SRR"},
                'S', steel, 'R', red, 'T', gray);

        // ===== DF4D =====
        shaped(w, ModItems.df4d_cab.get(), RecipeCategory.MISC,
                new String[]{"S S", "BSB", "RSR"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_cab_door_a.get(), RecipeCategory.MISC,
                new String[]{"S S", "SBB", "BRR"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_cab_door_b.get(), RecipeCategory.MISC,
                new String[]{"S S", "BBS", "RRB"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_chimney_a.get(), RecipeCategory.MISC,
                new String[]{" T ", "SSS", "GGG"},
                'S', steel, 'T', black, 'G', gray);
        shaped(w, ModItems.df4d_floor_a.get(), RecipeCategory.MISC,
                new String[]{"   ", "SSS", "GGG"},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_floor_b.get(), RecipeCategory.MISC,
                new String[]{"   ", "SGS", "GGG"},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_floor_c.get(), RecipeCategory.MISC,
                new String[]{"   ", "SBS", "GGG"},
                'S', steel, 'B', lightBlue, 'G', gray);
        shaped(w, ModItems.df4d_floor_d.get(), RecipeCategory.MISC,
                new String[]{"   ", "SGS", "SSS"},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_left_board_a.get(), RecipeCategory.MISC,
                new String[]{"SSS", "SB ", "SRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_left_board_b.get(), RecipeCategory.MISC,
                new String[]{"SSS", "BB ", "BRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_left_board_c.get(), RecipeCategory.MISC,
                new String[]{" SS", " BB", " RR"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_left_board_d.get(), RecipeCategory.MISC,
                new String[]{"SSS", "BBB", "RRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_left_board_e.get(), RecipeCategory.MISC,
                new String[]{"SSS", " BB", "SRB"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_left_board_f.get(), RecipeCategory.MISC,
                new String[]{"SSS", " SS", "SRB"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_left_board_g.get(), RecipeCategory.MISC,
                new String[]{"SSS", "BS ", "SRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_middle_door.get(), RecipeCategory.MISC,
                new String[]{"SSS", "B B", "SRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_radiator_a.get(), RecipeCategory.MISC,
                new String[]{"SSS", "R R", "S S"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df4d_radiator_b.get(), RecipeCategory.MISC,
                new String[]{" S ", "R R", "S S"},
                'S', steel, 'R', red);
        shaped(w, ModItems.df4d_right_board_a.get(), RecipeCategory.MISC,
                new String[]{"SSS", " BS", "SRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_right_board_b.get(), RecipeCategory.MISC,
                new String[]{"SSS", " BB", "SRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_right_board_c.get(), RecipeCategory.MISC,
                new String[]{"SS ", "BB ", "RR "},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_right_board_d.get(), RecipeCategory.MISC,
                new String[]{"SSS", "BBB", "SRR"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_right_board_e.get(), RecipeCategory.MISC,
                new String[]{"SSS", "BB ", "BRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_right_board_f.get(), RecipeCategory.MISC,
                new String[]{"SSS", "SS ", "BRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_right_board_g.get(), RecipeCategory.MISC,
                new String[]{"SSS", " SB", "SRS"},
                'S', steel, 'B', lightBlue, 'R', red);
        shaped(w, ModItems.df4d_roof_a.get(), RecipeCategory.MISC,
                new String[]{" G ", "SS ", "   "},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_roof_b.get(), RecipeCategory.MISC,
                new String[]{" G ", " S ", "   "},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_roof_c.get(), RecipeCategory.MISC,
                new String[]{" G ", " SS", "   "},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_roof_d.get(), RecipeCategory.MISC,
                new String[]{" GG", " SS", "   "},
                'S', steel, 'G', gray);
        shaped(w, ModItems.df4d_roof_e.get(), RecipeCategory.MISC,
                new String[]{"GG ", "SS ", "   "},
                'S', steel, 'G', gray);

        // ===== 闸机 =====
        shaped(w, ModItems.ArriveGateBlockRight.get(), RecipeCategory.REDSTONE,
                new String[]{" T ", "SSS", "UTR"},
                'S', steel, 'T', redstone, 'U', gray, 'R', glassPane);
        shaped(w, ModItems.DepartGateBlockRight.get(), RecipeCategory.REDSTONE,
                new String[]{"UTR", "SSS", " T "},
                'S', steel, 'T', redstone, 'U', gray, 'R', glassPane);
        shaped(w, ModItems.GateBlockLeft.get(), RecipeCategory.REDSTONE,
                new String[]{"UT ", "SSS", " T "},
                'S', steel, 'T', redstone, 'U', gray);
        shaped(w, ModItems.TicketMachineBlock.get(), RecipeCategory.REDSTONE,
                new String[]{" T ", "SRS", " T "},
                'S', steel, 'T', redstone, 'R', glassPane);

        // ===== 站台标识 =====
        shaped(w, ModItems.ticket_check.get(), RecipeCategory.MISC,
                new String[]{" T ", "SSS", " R "},
                'S', blue, 'T', white, 'R', planks);
        shaped(w, ModItems.police.get(), RecipeCategory.MISC,
                new String[]{"T T", "SSS", " R "},
                'S', black, 'T', white, 'R', planks);
        shaped(w, ModItems.information.get(), RecipeCategory.MISC,
                new String[]{" T ", "SSS", " R "},
                'S', black, 'T', white, 'R', planks);
        shaped(w, ModItems.toilet.get(), RecipeCategory.MISC,
                new String[]{"TTT", "SSS", " R "},
                'S', black, 'T', white, 'R', planks);

        // ===== 告示牌（用 Create 的铁片）=====
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SIGNBOARD.get())
                .pattern("###").pattern("###").pattern("###")
                .define('#', com.simibubi.create.AllItems.IRON_SHEET.get())
                .unlockedBy("has_iron_sheet", has(com.simibubi.create.AllItems.IRON_SHEET.get()))
                .save(w);

        // ===== 道砟 / 沙砾 =====
        shaped(w, ModItems.gravel.get(), RecipeCategory.MISC,
                new String[]{"S S"},
                'S', Items.GRAVEL);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.gravel_slab.get())
                .requires(Items.GRAVEL)
                .unlockedBy("has_gravel", has(Items.GRAVEL))
                .save(w);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.railway_ballast.get())
                .requires(ModItems.gravel.get())
                .unlockedBy("has_gravel", has(ModItems.gravel.get()))
                .save(w);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.railway_ballast_slab.get())
                .requires(ModItems.railway_ballast.get())
                .unlockedBy("has_ballast", has(ModItems.railway_ballast.get()))
                .save(w);

        // ===== 石切 =====
        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(Items.LIGHT_GRAY_CONCRETE),
                        RecipeCategory.MISC, ModItems.CONCRETE_TIE.get(), 2)
                .unlockedBy("has_concrete", has(Items.LIGHT_GRAY_CONCRETE))
                .save(w, "concrete_tie_from_light_gray_concrete");

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(Items.IRON_INGOT),
                        RecipeCategory.MISC, ModItems.SEGMENT_38KG.get(), 8)
                .unlockedBy("has_iron", has(Items.IRON_INGOT))
                .save(w, "segment_38kg_from_iron_ingot");

        SingleItemRecipeBuilder.stonecutting(
                        Ingredient.of(Items.IRON_INGOT),
                        RecipeCategory.MISC, ModItems.SEGMENT_43KG.get(), 8)
                .unlockedBy("has_iron", has(Items.IRON_INGOT))
                .save(w, "segment_43kg_from_iron_ingot");
    }

    /** shaped 简化入口：pattern 是字符串数组，keys 是交替的 (字符, 材料)。 */
    private static void shaped(Consumer<FinishedRecipe> w, ItemLike result,
                               RecipeCategory category,
                               String[] pattern, Object... keys) {
        ShapedRecipeBuilder b = ShapedRecipeBuilder.shaped(category, result);
        for (String row : pattern) b.pattern(row);
        for (int i = 0; i < keys.length; i += 2) {
            b.define((Character) keys[i], (ItemLike) keys[i + 1]);
        }
        b.unlockedBy("has_steel", has(ModItems.steel_plate.get()))
                .save(w);
    }
}