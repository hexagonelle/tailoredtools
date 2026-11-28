package net.hexagonelle.tailoredtools.content.registers;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.ModRecipeTypes;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModRepairItemRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

public class RecipeTypeRegistry {

    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES =
        DeferredRegister.create(Registries.RECIPE_TYPE, TailoredTools.MODID);

    // A method that will register the DeferredRegister<RecipeType<?>> to the mod event bus
    public static void register(IEventBus eventBus) {
        RECIPE_TYPES.register(eventBus);
    }

    // Creates a hashmap so that we can refer to a RegistryObject by a string
    public static final HashMap<String, DeferredHolder<RecipeType<?>,RecipeType<?>>> RECIPE_TYPE_MAP =
            new LinkedHashMap<>();

    // This method will register all the blocks listed in ModBlocks
    static {
        ModRecipeTypes.init();
    }

    public static final Supplier<RecipeType<ModRepairItemRecipe>> CRAFTING_REPAIR =
      RECIPE_TYPES.register(
        "new_crafting_repair",
        () -> RecipeType.simple(
          ResourceLocation.fromNamespaceAndPath(TailoredTools.MODID, "new_crafting_repair")
        )
      );

    public static void registerRecipeType(
            String recipeTypeId,
            Supplier<RecipeType<?>> recipeTypeSupplier
    ){
        RECIPE_TYPE_MAP.put(recipeTypeId, RECIPE_TYPES.register(
          recipeTypeId,
          recipeTypeSupplier
        ));

    }

//    public static final Supplier<RecipeType<ModRepairItemRecipe>> RIGHT_CLICK_BLOCK_TYPE =
//        RECIPE_TYPES.register(
//            "right_click_block",
//            registryName ->
//                new RecipeType<ModRepairItemRecipe>(){
//                    @Override
//                    public String toString() {
//                        return registryName.toString();
//                    }
//                }
//        );
}
