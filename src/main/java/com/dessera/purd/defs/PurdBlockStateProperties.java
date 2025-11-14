package com.dessera.purd.defs;

import net.minecraft.world.level.block.state.properties.IntegerProperty;

public class PurdBlockStateProperties {
    public static final IntegerProperty LIGHT_LEVEL =
            IntegerProperty.create("light_level", 0, 15);
}
