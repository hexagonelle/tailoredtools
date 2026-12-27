package net.hexagonelle.tailoredtools.modclasses.compat.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiInfoRecipe;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import net.hexagonelle.tailoredtools.Const;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModAnvilCraftingRecipeProvider;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModGrindstoneCraftingRecipeProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.modclasses.compat.emi.TailoredToolsEmiRecipeCategories.ANVIL_CRAFTING;
import static net.hexagonelle.tailoredtools.modclasses.compat.emi.TailoredToolsEmiRecipeCategories.GRINDSTONE_CRAFTING;

@EmiEntrypoint
public class TailoredToolsPlugin implements EmiPlugin {

    public static void addToolInfoRecipe(
        EmiRegistry registry, String toolType){
        List<EmiIngredient> toolList = new ArrayList<>(List.of());
        Const.toolTierPrefixMap.forEach(
            (Tier toolTier, String toolPrefix) ->
                toolList.add(EmiIngredient.of(Ingredient.of(
                    ItemRegistry.getTailoredToolsItem(toolPrefix + "_" + toolType)
                )))
        );

        addRecipeSafe(registry, () -> new EmiInfoRecipe(
            toolList,
            List.of( Component.translatable("emi.info.tailored_" + toolType)),
            ResourceLocation.tryParse("/tailored_" + toolType)
        ));
    }

    public static void addTierInfoRecipe(
        EmiRegistry registry, Tier toolTier){

        String materialName = Const.toolTierMaterialMap.get(toolTier);

        List<EmiIngredient> toolList = new ArrayList<>(List.of());
        Const.tieredVanillaTools.forEach(
            (String toolType) -> {
                String toolPrefix = Const.toolTierPrefixMap.get(toolTier);
                toolList.add(EmiIngredient.of(Ingredient.of(
                    ItemRegistry.getItem("minecraft",toolPrefix + "_" + toolType)
                )));
            }
        );

        addRecipeSafe(registry, () -> new EmiInfoRecipe(
            toolList,
            List.of( Component.translatable("emi.info.tailored_" + materialName)),
            ResourceLocation.tryParse("/tailored_" + materialName)
        ));
    }

    static {
        ANVIL_CRAFTING = new EmiRecipeCategory(
            ResourceLocation.tryBuild(
                "tailoredtools",
                "anvil_crafting"),
            EmiStack.of(Items.ANVIL)
        );

        GRINDSTONE_CRAFTING = new EmiRecipeCategory(
            ResourceLocation.tryBuild(
                "tailoredtools",
                "grindstone_crafting"),
            EmiStack.of(Items.GRINDSTONE)
        );
    }

    @Override
    public void register(EmiRegistry registry) {
        registry.addCategory(ANVIL_CRAFTING);
        registry.addCategory(GRINDSTONE_CRAFTING);

        registry.addWorkstation(ANVIL_CRAFTING, EmiStack.of(Items.ANVIL));
        registry.addWorkstation(ANVIL_CRAFTING, EmiStack.of(Items.CHIPPED_ANVIL));
        registry.addWorkstation(ANVIL_CRAFTING, EmiStack.of(Items.DAMAGED_ANVIL));
        registry.addWorkstation(GRINDSTONE_CRAFTING, EmiStack.of(Items.GRINDSTONE));

        ModAnvilCraftingRecipeProvider.buildAnvilCraftingRecipes().forEach(
            (anvilCraftingRecipe) -> {

                Ingredient leftInput = anvilCraftingRecipe.getLeftInputIngredient();
                Ingredient rightInput = anvilCraftingRecipe.getRightInputIngredient();
                ItemStack outputStack = anvilCraftingRecipe.getOutputStack();

                addRecipeSafe(registry, () -> new EmiAnvilCraftingRecipe(
                    EmiIngredient.of(leftInput),
                    EmiIngredient.of(rightInput),
                    EmiStack.of(outputStack),
                    ResourceLocation.tryParse(anvilCraftingRecipe.getRecipeId())
                ));
            }
        );

        ModGrindstoneCraftingRecipeProvider.buildGrindstoneCraftingRecipes().forEach(
            (grindstoneCraftingRecipe) -> {
                Ingredient topInput = grindstoneCraftingRecipe.getTopInputIngredient();
                Ingredient bottomInput = grindstoneCraftingRecipe.getBottomInputIngredient();
                ItemStack outputStack = grindstoneCraftingRecipe.getOutputStack();


                addRecipeSafe(registry, () -> new EmiGrindstoneCraftingRecipe(
                    EmiIngredient.of(topInput),
                    EmiIngredient.of(bottomInput),
                    EmiStack.of(outputStack),
                    ResourceLocation.tryParse(grindstoneCraftingRecipe.getRecipeId())
                ));
            }
        );

        addToolInfoRecipe(registry,"backsword");
        addToolInfoRecipe(registry,"paxel");
        addToolInfoRecipe(registry,"mattock");
        addToolInfoRecipe(registry,"hammer");
        addToolInfoRecipe(registry,"unearther");
        addToolInfoRecipe(registry,"felling_axe");
        addToolInfoRecipe(registry,"sickle");
        addToolInfoRecipe(registry,"drill");
        addTierInfoRecipe(registry, Tiers.GOLD);
    }

    private static void addRecipeSafe(EmiRegistry registry, Supplier<EmiRecipe> supplier) {
        try {
            registry.addRecipe(supplier.get());
        } catch (Throwable e) {
            TailoredTools.LOGGER.warn("Exception thrown when parsing TailoredTools recipe in EMI (no ID available)", e);
        }
    }
}
