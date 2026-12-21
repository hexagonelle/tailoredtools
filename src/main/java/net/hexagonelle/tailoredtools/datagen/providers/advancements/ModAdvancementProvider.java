package net.hexagonelle.tailoredtools.datagen.providers.advancements;

import net.hexagonelle.tailoredtools.TailoredTools;
import net.hexagonelle.tailoredtools.content.ModItemTags;
import net.hexagonelle.tailoredtools.content.registers.ItemRegistry;
import net.minecraft.advancements.*;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends AdvancementProvider {
	public ModAdvancementProvider(
		PackOutput output,
		CompletableFuture<HolderLookup.Provider> registries,
		ExistingFileHelper existingFileHelper
	){
		super(output, registries, existingFileHelper, List.of(new MyAdvancementGenerator()));
	}

	private static final class MyAdvancementGenerator implements AdvancementGenerator {
		@Override
		public void generate(
			HolderLookup.@NotNull Provider registries,
			@NotNull Consumer<AdvancementHolder> saver,
			@NotNull ExistingFileHelper existingFileHelper)
		{

			ItemPredicate.Builder hammerPredicateBuilder = ItemPredicate.Builder.item().of(ModItemTags.TAILORED_HAMMERS);
			ItemPredicate.Builder sicklePredicateBuilder = ItemPredicate.Builder.item().of(ModItemTags.TAILORED_SICKLES);

			Criterion<?> hammerCriterion = InventoryChangeTrigger.TriggerInstance.hasItems(hammerPredicateBuilder);
			Criterion<?> sickleCriterion = InventoryChangeTrigger.TriggerInstance.hasItems(sicklePredicateBuilder);

			// Generate your advancements here.

			Advancement.Builder tailoredtoolsRootAdvancementBuilder = buildAdvancement(
				"tailoredtools_root",
				"tailoredtools:stone_paxel",
				AdvancementType.TASK,
				false,
				false,
				false
			)
				.addCriterion("tailoredtools_root_criterion",
					ItemDurabilityTrigger.TriggerInstance.changedDurability(
						Optional.of(ItemPredicate.Builder.item().of(ItemTags.PICKAXES).build()),
						MinMaxBounds.Ints.atLeast(1)
					)
				);

			tailoredtoolsRootAdvancementBuilder.save(saver,
				ResourceLocation.fromNamespaceAndPath(
					TailoredTools.MODID,
					TailoredTools.MODID + "/tailoredtools_root"
				),
				existingFileHelper
			);

			Advancement.Builder communismAdvancementBuilder = buildAdvancement(
				"communism",
				"tailoredtools:communism_item",
				AdvancementType.GOAL,
				true,
				true,
				true
			)
				.addCriterion("hammer_criterion", hammerCriterion)
				.addCriterion("sickle_criterion", sickleCriterion);


			communismAdvancementBuilder.requirements(
				AdvancementRequirements.allOf(
					List.of("hammer_criterion","sickle_criterion")
				)
			);

			communismAdvancementBuilder.parent(AdvancementSubProvider.createPlaceholder(
				TailoredTools.MODID + ":" + TailoredTools.MODID + "/tailoredtools_root"
			));

			communismAdvancementBuilder.save(saver,
				ResourceLocation.fromNamespaceAndPath(
					TailoredTools.MODID,
					TailoredTools.MODID + "/communism"
				),
				existingFileHelper
			);

			ResourceLocation wastefulMattockLocation =
				ResourceLocation.fromNamespaceAndPath(TailoredTools.MODID, "wasteful_mattock_craft");

			Advancement.Builder wastedMattockAdvancementBuilder = buildAdvancement(
				"wasteful_mattock",
				"tailoredtools:wooden_mattock",
				AdvancementType.CHALLENGE,
				true,
				true,
				false
			).addCriterion(
				"wasteful_mattock_criterion",
				RecipeCraftedTrigger.TriggerInstance.craftedItem(wastefulMattockLocation)
			);

			wastedMattockAdvancementBuilder.parent(AdvancementSubProvider.createPlaceholder(
				TailoredTools.MODID + ":" + TailoredTools.MODID + "/tailoredtools_root"
			));

			wastedMattockAdvancementBuilder.save(saver,
				ResourceLocation.fromNamespaceAndPath(
					TailoredTools.MODID,
					TailoredTools.MODID + "/wasteful_mattock"
				),
				existingFileHelper
			);

		}

		@Override
		public @NotNull AdvancementSubProvider toSubProvider(@NotNull ExistingFileHelper existingFileHelper) {
			return AdvancementGenerator.super.toSubProvider(existingFileHelper);
		}
	}

	private static Advancement.Builder buildAdvancement(
		String advancementId,
		String advancementIconId,
		AdvancementType advancementType,
		boolean showToast,
		boolean announceInChat,
		boolean isHidden
	){
		// Using #advancement() automatically enables telemetry events. If you do not want this,
		// #recipeAdvancement() can be used instead, there are no other functional differences.
		Advancement.Builder builder = Advancement.Builder.advancement();
		builder.display(
			new ItemStack(ItemRegistry.getItem(advancementIconId)),
			// The advancement title and description. Don't forget to add translations for these!
			Component.translatable("advancements." + TailoredTools.MODID + "." + advancementId + ".title"),
			Component.translatable("advancements." + TailoredTools.MODID + "." + advancementId + ".description"),
			// The background texture. Use null if you don't want a background texture (for non-root advancements).
			ResourceLocation.fromNamespaceAndPath("minecraft","textures/block/stone.png"),
			// The frame type. Valid values are AdvancementType.TASK, CHALLENGE, or GOAL.
			advancementType,
			showToast,
			announceInChat,
			isHidden
		);

		return builder;
	}

	private static void addReward(
		Advancement.Builder builder,
		int xpRewardValue,
		String lootTableNamespace,
		String lootTablePath,
		String recipeRewardNamespace,
		String recipeRewardPath,
		String functionRewardNamespace,
		String functionRewardPath
	){
		// Use addExperience() to add to an existing builder, or loot(), recipe(), or function() to create a new builder
		builder.rewards(
			AdvancementRewards.Builder
				.experience(xpRewardValue)
				.addLootTable(ResourceKey.create(
					Registries.LOOT_TABLE,
					ResourceLocation.fromNamespaceAndPath(lootTableNamespace, lootTablePath)
				))
				.addRecipe(ResourceLocation.fromNamespaceAndPath(recipeRewardNamespace, recipeRewardPath))
				.runs(ResourceLocation.fromNamespaceAndPath(functionRewardNamespace, functionRewardPath))
			);
	}
}
