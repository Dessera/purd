package com.dessera.purd.defs;

import com.dessera.purd.Purd;
import com.dessera.purd.content.random.Dice;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.entry.ItemEntry;
import net.neoforged.bus.api.IEventBus;

public class PurdItems {
    public static final Registrate REGISTRATE = Purd.registrate();

    public static final ItemEntry<Dice> DICE =
            REGISTRATE.item("dice", Dice::new)
                    .tab(PurdCreativeTabs.FUNCTIONAL_KEY).register();

    public static void register(IEventBus bus) {}
}
