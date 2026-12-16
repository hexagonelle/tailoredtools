package net.hexagonelle.tailoredtools.modclasses.events;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModAnvilCraftingRecipe;
import net.hexagonelle.tailoredtools.modclasses.recipes.ModAnvilCraftingRecipeProvider;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;

import java.util.List;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class AnvilCraftingEvent {

	@SubscribeEvent
	public static void onItemsInAnvil(AnvilUpdateEvent event) {
		for(ModAnvilCraftingRecipe recipe : ModAnvilCraftingRecipeProvider.buildAnvilCraftingRecipes()){
			if(recipe.recipeChecker(event.getLeft(),event.getRight()) && recipe.getOutputItem() !=null){
				Player player = event.getPlayer();
				int outputAmount = Math.min(event.getLeft().getCount(),event.getRight().getCount());
				float multiplier = (float) outputAmount;
				float level1XP = player.getXpNeededForNextLevel();

				int cost;
				if(outputAmount<17.0F){
					ExperienceOrb
					cost = Mth.floor(0.5*(Math.sqrt(level1XP*multiplier + 9.0F) - 3.0F))+1;
				} else if (outputAmount<32){
					cost = Mth.floor(0.5*(Math.sqrt(0.4*(level1XP*multiplier + 195.975F) + 8.1F)))+1;
				} else {
					cost = Mth.floor(0.5*(Math.sqrt(2.0F*(level1XP*multiplier - 54215.0F/72.0F)/9.0F + 325.0F/18.0F)))+1;
				}

				ItemStack recipeOutputStack = new ItemStack(recipe.getOutputItem(),outputAmount);
				event.setOutput(recipeOutputStack);
				event.setCost(cost);
			}
		}
	}



}
