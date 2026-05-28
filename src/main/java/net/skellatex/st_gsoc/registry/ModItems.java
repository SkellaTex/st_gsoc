package net.skellatex.st_gsoc.registry;

import net.minecraft.world.item.*;
import net.skellatex.st_gsoc.GSOC;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, GSOC.MOD_ID);

    public static final RegistryObject<Item> ROUGH_SPINEL = ITEMS.register("rough_spinel",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ROUGH_SPINEL_SHARD = ITEMS.register("rough_spinel_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SPINEL_SHARD = ITEMS.register("spinel_shard",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_TIN_NUGGET = ITEMS.register("raw_tin_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_PALLADIUM_NUGGET = ITEMS.register("raw_palladium_nugget",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CRUSHED_RAW_PALLADIUM = ITEMS.register("crushed_raw_palladium",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}