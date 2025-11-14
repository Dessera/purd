package com.dessera.purd.content;

import javax.annotation.Nullable;
import com.dessera.purd.defs.PurdBlockStateProperties;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class RandomLampBlock extends RedstoneLampBlock {
    public static final IntegerProperty LIGHT_LEVEL =
            PurdBlockStateProperties.LIGHT_LEVEL;

    public RandomLampBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(LIGHT_LEVEL, 0));
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        var rng = context.getLevel().getRandom();
        return defaultBlockState()
                .setValue(LIT,
                        Boolean.valueOf(context.getLevel()
                                .hasNeighborSignal(context.getClickedPos())))
                .setValue(LIGHT_LEVEL, rng.nextIntBetweenInclusive(0, 15));
    }

    @Override
    protected void createBlockStateDefinition(
            StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIGHT_LEVEL);
    }
}
