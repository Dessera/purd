package com.dessera.purd.defs;

import com.dessera.purd.Purd;
import com.dessera.purd.content.RandomLampBlock;
import com.dessera.purd.utils.PropGen;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.BlockEntry;
import net.neoforged.bus.api.IEventBus;

public class PurdBlocks {
    public static final Registrate REGISTRATE = Purd.registrate();

    public static final BlockEntry<RandomLampBlock> RANDOM_LAMP =
            REGISTRATE.block("random_lamp", RandomLampBlock::new)
                    .properties(PropGen::dynamicLightLevel).item()
                    .tab(PurdCreativeTabs.FUNCTIONAL_ITEMS_TAB.getKey())
                    .tab(PurdCreativeTabs.DECORATIVE_ITEMS_TAB.getKey()).build()
                    .register();

    public static void register(IEventBus bus) {}
}
