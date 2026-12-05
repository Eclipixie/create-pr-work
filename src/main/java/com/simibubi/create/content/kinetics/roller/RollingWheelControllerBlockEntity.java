package com.simibubi.create.content.kinetics.roller;

import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.generic.largerolling.GenericLargeRollerControllerBlockEntity;
import com.simibubi.create.content.kinetics.press.PressingRecipe;

import com.simibubi.create.foundation.sound.SoundScapes;
import com.simibubi.create.foundation.sound.SoundScapes.AmbienceGroup;

import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.item.crafting.RecipeHolder;

import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import java.util.Optional;

public class RollingWheelControllerBlockEntity extends GenericLargeRollerControllerBlockEntity<PressingRecipe> {
	public RollingWheelControllerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
		super(type, pos, state);
	}

	public static void registerCapabilities(RegisterCapabilitiesEvent event) {
		event.registerBlockEntity(
			Capabilities.ItemHandler.BLOCK,
			AllBlockEntityTypes.ROLLING_WHEEL_CONTROLLER.get(),
			(be, context) -> be.inventory
		);
	}

	@Override
	public Optional<RecipeHolder<PressingRecipe>> findRecipe() {
		return AllRecipeTypes.PRESSING.find(new SingleRecipeInput(inventory.getStackInSlot(0)), level);
	}
}
