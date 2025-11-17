package com.dessera.purd.defs;

import com.dessera.purd.Purd;
import com.dessera.purd.content.random.RandomLampBlock;
import com.dessera.purd.utils.PropGen;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;

public class PurdBlocks {
    public static final Registrate REGISTRATE = Purd.registrate();

    public static final BlockEntry<RandomLampBlock> RANDOM_LAMP =
            REGISTRATE.block("random_lamp", RandomLampBlock::new)
                    .initialProperties(() -> Blocks.REDSTONE_LAMP)
                    .properties(PropGen::dynamicLightLevel).item()
                    .tab(PurdCreativeTabs.FUNCTIONAL_KEY)
                    .tab(PurdCreativeTabs.DECORATIVE_KEY).build().register();

    public static void register(IEventBus bus) {}
}
