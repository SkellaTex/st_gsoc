package net.skellatex.st_gsoc.registry;

import net.minecraft.world.item.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.skellatex.st_gsoc.GSOC;


public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(GSOC.MOD_ID);

    public static final DeferredItem<Item> ROUGH_SPINEL = ITEMS.register("rough_spinel", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ROUGH_SPINEL_SHARD = ITEMS.register("rough_spinel_shard", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> SPINEL_SHARD = ITEMS.register("spinel_shard", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_TIN_NUGGET = ITEMS.register("raw_tin_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_PALLADIUM_NUGGET = ITEMS.register("raw_palladium_nugget", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> CRUSHED_RAW_PALLADIUM = ITEMS.register("crushed_raw_palladium", () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}