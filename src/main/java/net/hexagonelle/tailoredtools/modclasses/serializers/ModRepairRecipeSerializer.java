//package net.hexagonelle.tailoredtools.modclasses.serializers;
//
//import com.mojang.serialization.MapCodec;
//import com.mojang.serialization.codecs.RecordCodecBuilder;
//import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairItemRecipe;
//import net.minecraft.network.RegistryFriendlyByteBuf;
//import net.minecraft.network.codec.StreamCodec;
//import net.minecraft.world.item.crafting.CraftingBookCategory;
//import net.minecraft.world.item.crafting.Ingredient;
//import net.minecraft.world.item.crafting.RecipeSerializer;
//import org.jetbrains.annotations.NotNull;
//
//public class ModRepairRecipeSerializer implements RecipeSerializer<ModRepairItemRecipe> {
//    public static final MapCodec<ModRepairItemRecipe> CODEC =
//            RecordCodecBuilder.mapCodec(inst ->
//                inst.group(
//                    Ingredient.CODEC.fieldOf("toolIngredient").forGetter(ModRepairItemRecipe::getInputTool),
//                    Ingredient.CODEC.fieldOf("repairIngredient").forGetter(ModRepairItemRecipe::getRepairMaterial)
//                ).apply(inst, ModRepairItemRecipe::new)
//            );
//    public static final StreamCodec<RegistryFriendlyByteBuf, ModRepairItemRecipe> STREAM_CODEC =
//        StreamCodec.composite(
//            Ingredient.CONTENTS_STREAM_CODEC, ModRepairItemRecipe::getInputTool,
//            Ingredient.CONTENTS_STREAM_CODEC, ModRepairItemRecipe::getRepairMaterial,
//            ModRepairItemRecipe::new
//        );
//
//    // Return our map codec.
//    @Override
//    public @NotNull MapCodec<ModRepairItemRecipe> codec() {
//        return CODEC;
//    }
//
//    // Return our stream codec.
//    @Override
//    public @NotNull StreamCodec<RegistryFriendlyByteBuf, ModRepairItemRecipe> streamCodec() {
//        return STREAM_CODEC;
//    }
//}
