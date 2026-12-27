package net.hexagonelle.tailoredtools.modclasses.compat.emi;

import dev.emi.emi.api.recipe.EmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static net.hexagonelle.tailoredtools.modclasses.compat.emi.TailoredToolsEmiRecipeCategories.GRINDSTONE_CRAFTING;

public class EmiGrindstoneCraftingRecipe implements EmiRecipe {
	private final EmiIngredient topInput;
	private final EmiIngredient bottomInput;
	private final EmiStack output;
	private final ResourceLocation id;

	public EmiGrindstoneCraftingRecipe(
		EmiIngredient topInput,
		EmiIngredient bottomInput,
		EmiStack output,
		ResourceLocation id
	){
		this.topInput = topInput;
		this.bottomInput = bottomInput;
		this.output = output;
		this.id = id;
	}

	@Override
	public EmiRecipeCategory getCategory() {
		return GRINDSTONE_CRAFTING;
	}

	@Override
	public @Nullable ResourceLocation getId() {
		return this.id;
	}

	@Override
	public List<EmiIngredient> getInputs() {
		return List.of(topInput, bottomInput);
	}

	@Override
	public List<EmiStack> getOutputs() {
		return List.of(this.output);
	}

	@Override
	public boolean supportsRecipeTree() {
		return true;
	}

	@Override
	public int getDisplayWidth() {
		return 125;
	}

	@Override
	public int getDisplayHeight() {
		return 18;
	}

	@Override
	public void addWidgets(WidgetHolder widgets) {
		widgets.addTexture(EmiTexture.PLUS, 27, 3);
		widgets.addTexture(EmiTexture.EMPTY_ARROW, 75, 1);
		widgets.addSlot(getInputs().getFirst(), 0, 0);
		widgets.addSlot(getInputs().getLast(), 49, 0);
		widgets.addSlot(getOutputs().getFirst(), 107, 0).recipeContext(this);
	}
}