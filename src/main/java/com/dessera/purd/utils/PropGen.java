package com.dessera.purd.utils;

import com.dessera.purd.defs.PurdBlockStateProperties;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

public class PropGen {
    public static BlockBehaviour.Properties dynamicLightLevel(
            BlockBehaviour.Properties properties) {
        return properties.lightLevel(p -> p.getValue(BlockStateProperties.LIT)
                ? p.getValue(PurdBlockStateProperties.LIGHT_LEVEL)
                : 0);
    }
}
