package com.dessera.purd.defs;

import com.dessera.purd.Purd;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class PurdCreativeTabs {
    private static final DeferredRegister<CreativeModeTab> REGISTER =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Purd.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FUNCTIONAL_ITEMS_TAB =
            REGISTER.register("functional", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.purd_functional"))
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> new ItemStack(Items.AMETHYST_SHARD)).build());

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DECORATIVE_ITEMS_TAB =
            REGISTER.register("decorative", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.purd_decorative"))
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> new ItemStack(Items.EMERALD)).build());

    public static void register(IEventBus bus) {
        REGISTER.register(bus);
    }
}
