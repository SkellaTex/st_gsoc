package net.skellatex.st_gsoc.registry;

import java.util.function.Supplier;

import com.simibubi.create.AllCreativeModeTabs;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.skellatex.st_gsoc.GSOC;

import static net.skellatex.st_gsoc.ModCompat.*;

@EventBusSubscriber(modid = GSOC.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class ModTabs {

    @SubscribeEvent
    public static void buildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tab = event.getTabKey();

        if (tab == CreativeModeTabs.NATURAL_BLOCKS) {

            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                putBefore(event, Blocks.RAW_GOLD_BLOCK, ModBlocks.ROUGH_SPINEL_BLOCK);
                putAfter(event, Blocks.DEEPSLATE_DIAMOND_ORE, ModBlocks.ANDESITE_SPINEL_ORE);
                putAfter(event, ModBlocks.ANDESITE_SPINEL_ORE.get(), ModBlocks.DIORITE_SPINEL_ORE);
                putAfter(event, ModBlocks.DIORITE_SPINEL_ORE.get(), ModBlocks.GRANITE_SPINEL_ORE);
                putAfter(event, ModBlocks.GRANITE_SPINEL_ORE.get(), ModBlocks.TUFF_SPINEL_ORE);
                putAfter(event, ModBlocks.TUFF_SPINEL_ORE.get(), ModBlocks.ANDESITE_TIN_ORE);
                putAfter(event, ModBlocks.ANDESITE_TIN_ORE.get(), ModBlocks.DIORITE_TIN_ORE);
                putAfter(event, ModBlocks.DIORITE_TIN_ORE.get(), ModBlocks.GRANITE_TIN_ORE);
                putAfter(event, ModBlocks.GRANITE_TIN_ORE.get(), ModBlocks.TUFF_TIN_ORE);
            }
            if (ModList.get().isLoaded(GALOSPHERE_ID) &&  ModList.get().isLoaded(SPELUNKERY_ID)) {
                putAfter(event, Blocks.DEEPSLATE_DIAMOND_ORE, ModBlocks.ANDESITE_PALLADIUM_ORE);
                putAfter(event, ModBlocks.ANDESITE_PALLADIUM_ORE.get(), ModBlocks.DIORITE_PALLADIUM_ORE);
                putAfter(event, ModBlocks.DIORITE_PALLADIUM_ORE.get(), ModBlocks.GRANITE_PALLADIUM_ORE);
                putAfter(event, ModBlocks.GRANITE_PALLADIUM_ORE.get(), ModBlocks.TUFF_PALLADIUM_ORE);
            }
        }

        if (tab == CreativeModeTabs.INGREDIENTS) {

            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                putBefore(event, Items.COAL, ModItems.ROUGH_SPINEL_SHARD);
                putAfter(event, ModItems.ROUGH_SPINEL_SHARD.get(), ModItems.RAW_TIN_NUGGET);
                putAfter(event, Items.GOLD_NUGGET, ModItems.SPINEL_SHARD);
                putAfter(event, Items.RAW_GOLD, ModItems.ROUGH_SPINEL);
            }
            if (ModList.get().isLoaded(GALOSPHERE_ID) && ModList.get().isLoaded(SPELUNKERY_ID)) {
                putBefore(event, Items.COAL, ModItems.RAW_PALLADIUM_NUGGET);
            }
        }
        if (ModList.get().isLoaded(CREATE_ID) && ModList.get().isLoaded(GALOSPHERE_ID)) {
            if (event.getTabKey().equals(AllCreativeModeTabs.BASE_CREATIVE_TAB.getKey())) {
                event.accept(ModItems.CRUSHED_RAW_PALLADIUM);
            }
        }
    }


    @SafeVarargs
    private static void putAfter(BuildCreativeModeTabContentsEvent event, ItemLike after, Supplier<? extends ItemLike>... supplier) {
        for (int i = supplier.length - 1; i >= 0; i--) {
            ItemLike key = supplier[i].get();
            event.insertAfter(new ItemStack(after), new ItemStack(key), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    @SafeVarargs
    private static void putBefore(BuildCreativeModeTabContentsEvent event, ItemLike before, Supplier<? extends ItemLike>... supplier) {
        for (Supplier<? extends ItemLike> supplier1 : supplier) {
            ItemLike key = supplier1.get();
            event.insertBefore(new ItemStack(before), new ItemStack(key), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

}
