package net.hexagonelle.tailoredtools.content.registers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.ModRecipeSerializers;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairItemRecipe;
//import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairRecipeBuilder;
//import net.hexagonelle.tailoredtools.modclasses.serializers.ModRepairRecipeSerializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SimpleCraftingRecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

public class RecipeSerializerRegistry {

    // CREATE RECIPE SERIALIZER REGISTRY //

    // Creates the register that holds the recipe serializers
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER,TailoredTools.MODID);

    // A method that will register the DeferredRegister<Block> to the mod event bus
    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }

    // Creates a hashmap so that we can refer to a RegistryObject by a string
    public static final HashMap<String, DeferredHolder<RecipeSerializer<?>,RecipeSerializer<?>>>
        RECIPE_SERIALIZER_MAP = new LinkedHashMap<>();

    // This method will register all the blocks listed in ModBlocks
    static {
//        ModRecipeSerializers.init();
    }

    // METHODS TO REGISTER RECIPE SERIALIZERS //

//    public static void registerRecipeSerializer(
//        String recipeSerializerId
//    ){
//        DeferredHolder<RecipeSerializer<?>, RecipeSerializer<?>> deferredRecipeSerializer =
//          RECIPE_SERIALIZERS.register(
//            recipeSerializerId,
//            ModRepairRecipeSerializer::new
//            );
//        RECIPE_SERIALIZER_MAP.put(recipeSerializerId,deferredRecipeSerializer);
//    }
}
