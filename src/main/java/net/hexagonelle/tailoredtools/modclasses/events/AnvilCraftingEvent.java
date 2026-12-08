package net.hexagonelle.tailoredtools.modclasses.events;

import com.ibm.icu.impl.Pair;
import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.AnvilUpdateEvent;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

@EventBusSubscriber(modid = TailoredTools.MODID)
public class AnvilCraftingEvent {

	private static List<Object> anvilRecipeList(
		Pair<String,Boolean> leftItemPair,
		Pair<String,Boolean> rightItemPair,
		Pair<String,Boolean> outputItemPair
	){
		Item leftItem = ItemRegistry.getItem(leftItemPair);
		Item rightItem = ItemRegistry.getItem(rightItemPair);
		Item outputItem = ItemRegistry.getItem(outputItemPair);

		return List.of(leftItem,rightItem,outputItem);
	}

	private static List<Object> anvilRecipeList(
		String leftItemId,
		String rightItemId,
		Pair<String,Boolean> outputItemPair
	){
		DeferredItem<Item> leftItem = ItemRegistry.getModdedDeferred(leftItemId);
		DeferredItem<Item> rightItem = ItemRegistry.getModdedDeferred(rightItemId);
		Item outputItem = ItemRegistry.getItem(outputItemPair);

		return List.of(leftItem,rightItem,outputItem);
	}

	private static List<Object> anvilRecipeList(
		Pair<String,Boolean> leftItemPair,
		Pair<String,Boolean> rightItemPair,
		String outputItemId
	){
		Item leftItem = ItemRegistry.getItem(leftItemPair);
		Item  rightItem = ItemRegistry.getItem(rightItemPair);
		DeferredItem<Item> outputItem= ItemRegistry.getModdedDeferred(outputItemId);

		return List.of(leftItem,rightItem,outputItem);
	}

	private static List<Object> anvilRecipeList(
		String leftItemId,
		String rightItemId,
		String outputItemId
	){
		DeferredItem<Item> leftItem = ItemRegistry.getModdedDeferred(leftItemId);
		DeferredItem<Item> rightItem = ItemRegistry.getModdedDeferred(rightItemId);
		DeferredItem<Item> outputItem = ItemRegistry.getModdedDeferred(outputItemId);

		return List.of(leftItem,rightItem,outputItem);
	}

	private static Item parseDeferred(Object object){
		if(object instanceof DeferredItem<?> deferredItem){
			return deferredItem.get();
		} else if (object instanceof Item item){
			return item;
		}
		return null;
	}

	private static boolean recipeChecker(List<Object> recipeList, AnvilUpdateEvent event){
		Item recipeItemLeft = parseDeferred(recipeList.get(0));
		Item recipeItemRight = parseDeferred(recipeList.get(1));
		boolean checkLeft = event.getLeft().is(recipeItemLeft);
		boolean checkRight = event.getRight().is(recipeItemRight);

		return checkLeft && checkRight;
	}

	private static List<Object> makeDrillRecipe(
		String drillMaterial
	){
		return anvilRecipeList(
			drillMaterial + "_hammer",
			drillMaterial + "_unearther",
			drillMaterial + "_drill"
		);
	}

	private static List<Object> makeScytheRecipe(
		String drillMaterial
	){
		return anvilRecipeList(
			drillMaterial + "_felling_axe",
			drillMaterial + "_sickle",
			drillMaterial + "_scythe"
		);
	}

	private static final List<Object> hardenedStoneRecipe = anvilRecipeList(
		Pair.of("cobblestone",true),
		Pair.of("cobblestone",true),
		"hardened_stone"
	);

	private static final List<Object> hardenedIronRecipe = anvilRecipeList(
		Pair.of("iron_ingot",true),
		Pair.of("iron_ingot",true),
		"hardened_iron"
	);

	private static final List<Object> hardenedGoldRecipe = anvilRecipeList(
		Pair.of("gold_ingot",true),
		Pair.of("gold_ingot",true),
		"hardened_gold"
	);

	private static final List<Object> hardenedDiamondRecipe = anvilRecipeList(
		Pair.of("diamond",true),
		Pair.of("diamond",true),
		"hardened_diamond"
	);

	private static final List<Object> woodenDrillRecipe = makeDrillRecipe("wooden");
	private static final List<Object> stoneDrillRecipe = makeDrillRecipe("stone");
	private static final List<Object> ironDrillRecipe = makeDrillRecipe("iron");
	private static final List<Object> goldenDrillRecipe = makeDrillRecipe("golden");
	private static final List<Object> diamondDrillRecipe = makeDrillRecipe("diamond");

	private static final List<Object> woodenScytheRecipe = makeScytheRecipe("wooden");
	private static final List<Object> stoneScytheRecipe = makeScytheRecipe("stone");
	private static final List<Object> ironScytheRecipe = makeScytheRecipe("iron");
	private static final List<Object> goldenScytheRecipe = makeScytheRecipe("golden");
	private static final List<Object> diamondScytheRecipe = makeScytheRecipe("diamond");

	private static final List<List<Object>> recipesList =
		List.of(
			hardenedStoneRecipe,
			hardenedIronRecipe,
			hardenedGoldRecipe,
			hardenedDiamondRecipe,
			woodenDrillRecipe,
			stoneDrillRecipe,
			ironDrillRecipe,
			goldenDrillRecipe,
			diamondDrillRecipe,
			woodenScytheRecipe,
			stoneScytheRecipe,
			ironScytheRecipe,
			goldenScytheRecipe,
			diamondScytheRecipe
		);

	@SubscribeEvent
	public static void onItemsInAnvil(AnvilUpdateEvent event) {
		for(List<Object> recipe : recipesList){
			Item recipeItem = parseDeferred(recipe.get(2));
			if(recipeChecker(recipe,event) && recipeItem !=null){
				int outputAmount = Math.min(event.getLeft().getCount(),event.getRight().getCount());
				float multiplier = (float) outputAmount;
				float level1XP = 7.0F;

				int cost;
				if(outputAmount<17.0F){
					cost = Mth.floor(Math.sqrt(level1XP*multiplier + 9.0F) - 3.0F);
				} else if (outputAmount<32){
					cost = Mth.floor(Math.sqrt(0.4*(level1XP*multiplier + 195.975F) + 8.1F));
				} else {
					cost = Mth.floor(Math.sqrt(2.0F*(level1XP*multiplier + 195.975F)/0.9F + 54215.0F/72.0F));
				}

				ItemStack recipeOutputStack = new ItemStack(recipeItem,outputAmount);
				event.setOutput(recipeOutputStack);
				event.setCost(cost);
			}
		}
	}



}
