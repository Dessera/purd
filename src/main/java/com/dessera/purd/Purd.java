package com.dessera.purd;

import org.slf4j.Logger;
import com.dessera.purd.defs.PurdCreativeTabs;
import com.dessera.purd.defs.PurdItems;
import com.dessera.purd.defs.PurdBlocks;
import com.mojang.logging.LogUtils;
import com.tterrag.registrate.Registrate;
import com.tterrag.registrate.util.nullness.NonNullSupplier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;

@Mod(Purd.MODID)
public class Purd {
    public static final String MODID = "purd";
    public static final String MODNAME = "Purd";
    public static final String MODVER = "1.0.0";

    public static final Logger LOGGER = LogUtils.getLogger();

    private static final NonNullSupplier<Registrate> REGISTRATE =
            NonNullSupplier.lazy(() -> createRegistrate());

    public Purd(IEventBus modEventBus, ModContainer modContainer) {
        PurdBlocks.register(modEventBus);
        PurdItems.register(modEventBus);
        PurdCreativeTabs.register(modEventBus);

        Config.register(modContainer);
    }

    public static Registrate registrate() {
        return REGISTRATE.get();
    }

    private static Registrate createRegistrate() {
        var ret = Registrate.create(MODID);
        ret.defaultCreativeTab((ResourceKey<CreativeModeTab>) null);
        return ret;
    }
}
