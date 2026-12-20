package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModAnvilCraftingRecipe;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModAnvilCraftingRecipeProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class AnvilCraftingEvent {

	@SubscribeEvent
	public static void onItemsInAnvil(AnvilUpdateEvent event) {
		for(ModAnvilCraftingRecipe recipe : ModAnvilCraftingRecipeProvider.buildAnvilCraftingRecipes()){
			if(recipe.recipeChecker(event.getLeft(),event.getRight()) && recipe.getOutputStack() !=null){
				int outputAmount = Math.min(event.getLeft().getCount(),event.getRight().getCount());
				float multiplier = (float) outputAmount;
				float level1XP = 7.0F;
				float xpCost = multiplier*level1XP;

				int cost;
				if(xpCost<352.0F){
					cost = Mth.floor(Math.sqrt(9.0F+xpCost))-3;
				} else if (outputAmount<1392){
					cost = Mth.floor((1.0F/10.0F)*(81.0F+Math.sqrt(-7839.0F + 40.0F*xpCost)));
				} else {
					cost = Mth.floor((1.0F/18.0F)*(325.0F+Math.sqrt(-54215.0F + 72.0F*xpCost)));
				}

				ItemStack recipeOutputStack = new ItemStack(recipe.getOutputStack().getItem(),outputAmount);
				event.setOutput(recipeOutputStack);
				event.setCost(cost);
			}
		}
	}



}
