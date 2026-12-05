package com.simibubi.create.content.kinetics.roller;

import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.kinetics.generic.largerolling.GenericLargeRollerBlock;
import com.simibubi.create.content.kinetics.generic.largerolling.GenericLargeRollerBlockEntity;
import com.simibubi.create.content.kinetics.generic.largerolling.GenericLargeRollerControllerBlock;
import com.tterrag.registrate.util.entry.BlockEntry;

import net.minecraft.world.level.block.entity.BlockEntityType;

public class RollingWheelBlock extends GenericLargeRollerBlock<GenericLargeRollerBlockEntity> {
	public RollingWheelBlock(Properties properties) {
		super(properties);
	}

	@Override
	public Class<GenericLargeRollerBlockEntity> getBlockEntityClass() {
		return GenericLargeRollerBlockEntity.class;
	}

	@Override
	public BlockEntityType<? extends GenericLargeRollerBlockEntity> getBlockEntityType() {
		return AllBlockEntityTypes.ROLLING_WHEEL.get();
	}

	@Override
	protected <C extends GenericLargeRollerControllerBlock> BlockEntry<C> controllerEntry() {
		return (BlockEntry<C>) AllBlocks.ROLLING_WHEEL_CONTROLLER;
	}

	@Override
	protected <C extends GenericLargeRollerBlock> BlockEntry<C> wheelEntry() {
		return (BlockEntry<C>) AllBlocks.ROLLING_WHEEL;
	}
}
