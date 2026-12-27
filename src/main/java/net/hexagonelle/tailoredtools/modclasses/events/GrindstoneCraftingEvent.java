package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModGrindstoneCraftingRecipe;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModGrindstoneCraftingRecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.GrindstoneEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class GrindstoneCraftingEvent {

	@SubscribeEvent
	public static void onItemsInGrindstone(GrindstoneEvent.OnPlaceItem event) {
		for(ModGrindstoneCraftingRecipe recipe : ModGrindstoneCraftingRecipeProvider.buildGrindstoneCraftingRecipes()){
			if(recipe.recipeChecker(event.getTopItem(),event.getBottomItem()) && (recipe.getOutputStack() !=null)){
				ItemStack recipeOutputStack = new ItemStack(recipe.getOutputStack().getItem());
				event.setOutput(recipeOutputStack);
			}
		}
	}

	@SubscribeEvent
	public static void onTakeItemFromGrindstone(GrindstoneEvent.OnTakeItem event) {
		for(ModGrindstoneCraftingRecipe recipe : ModGrindstoneCraftingRecipeProvider.buildGrindstoneCraftingRecipes()){
			if(recipe.recipeChecker(event.getTopItem(),event.getBottomItem()) && recipe.getOutputStack() !=null){
				event.setNewBottomItem(event.getBottomItem());
			}
		}
	}
}
