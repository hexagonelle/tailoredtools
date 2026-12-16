package net.hexagonelle.tailoredtools.modclasses.compat.emi;

import dev.emi.emi.api.EmiEntrypoint;
import dev.emi.emi.api.EmiPlugin;
import dev.emi.emi.api.EmiRegistry;
import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModAnvilCraftingRecipeProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Supplier;

import static net.hexagonelle.tailoredtools.modclasses.compat.emi.TailoredToolsEmiRecipeCategories.ANVIL_CRAFTING;

@EmiEntrypoint
public class TailoredToolsPlugin implements EmiPlugin {

    static{
        ANVIL_CRAFTING = new EmiRecipeCategory(
            ResourceLocation.tryBuild(
                "tailoredtools",
                "anvil_crafting"),
            EmiStack.of(Items.ANVIL)
        );
    }
    @Override
    public void register(EmiRegistry registry) {
        registry.addCategory(ANVIL_CRAFTING);

        registry.addWorkstation(ANVIL_CRAFTING, EmiStack.of(Items.ANVIL));
        registry.addWorkstation(ANVIL_CRAFTING, EmiStack.of(Items.CHIPPED_ANVIL));
        registry.addWorkstation(ANVIL_CRAFTING, EmiStack.of(Items.DAMAGED_ANVIL));

        ModAnvilCraftingRecipeProvider.buildAnvilCraftingRecipes().forEach(
            (anvilCraftingRecipe) -> {

                Ingredient leftInput = anvilCraftingRecipe.getLeftInputIngredient();
                Ingredient rightInput = anvilCraftingRecipe.getRightInputIngredient();
                ItemStack outputStack = new ItemStack(anvilCraftingRecipe.getOutputItem());

                addRecipeSafe(registry, () -> new EmiAnvilCraftingRecipe(
                    EmiIngredient.of(leftInput),
                    EmiIngredient.of(rightInput),
                    EmiStack.of(outputStack),
                    ResourceLocation.tryParse(anvilCraftingRecipe.getRecipeId())
                ));
            }
        );
    }

    private static void addRecipeSafe(EmiRegistry registry, Supplier<EmiRecipe> supplier) {
        try {
            registry.addRecipe(supplier.get());
        } catch (Throwable e) {
            TailoredTools.LOGGER.warn("Exception thrown when parsing TailoredTools recipe in EMI (no ID available)", e);
        }
    }
}
