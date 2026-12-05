package com.simibubi.create.content.kinetics.roller;

import com.mojang.serialization.MapCodec;
import com.simibubi.create.AllBlockEntityTypes;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.content.kinetics.generic.largerolling.GenericLargeRollerBlock;
import com.simibubi.create.content.kinetics.generic.largerolling.GenericLargeRollerControllerBlock;
import com.tterrag.registrate.util.entry.BlockEntry;

import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class RollingWheelControllerBlock extends GenericLargeRollerControllerBlock<RollingWheelControllerBlockEntity> {
	public RollingWheelControllerBlock(Properties p_i48440_1_) {
		super(p_i48440_1_);
	}

	public static final MapCodec<RollingWheelControllerBlock> CODEC = simpleCodec(RollingWheelControllerBlock::new);

	@Override
	public Class<RollingWheelControllerBlockEntity> getBlockEntityClass() {
		return RollingWheelControllerBlockEntity.class;
	}

	@Override
	public BlockEntityType<? extends RollingWheelControllerBlockEntity> getBlockEntityType() {
		return AllBlockEntityTypes.ROLLING_WHEEL_CONTROLLER.get();
	}

	@Override
	protected <C extends GenericLargeRollerBlock> BlockEntry<C> wheelEntry() {
		return (BlockEntry<C>) AllBlocks.ROLLING_WHEEL;
	}

	@Override
	protected MapCodec<? extends DirectionalBlock> codec() {
		return CODEC;
	}
}
