package net.skellatex.st_gsoc;

import java.util.function.Supplier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.util.MutableHashedLinkedMap;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.skellatex.st_gsoc.registry.ModBlocks;
import net.skellatex.st_gsoc.registry.ModItems;

import static net.skellatex.st_gsoc.ModCompat.CAVERNS_AND_CHASMS_ID;

@EventBusSubscriber(modid = GSOC.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class ModTabs {

    @SubscribeEvent
    public static void buildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        ResourceKey<CreativeModeTab> tab = event.getTabKey();
        MutableHashedLinkedMap<ItemStack, CreativeModeTab.TabVisibility> entries = event.getEntries();

        if (tab == CreativeModeTabs.NATURAL_BLOCKS) {

            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID)) {
                putBefore(entries, Blocks.RAW_GOLD_BLOCK, ModBlocks.ROUGH_SPINEL_BLOCK);
                putAfter(entries, Blocks.DEEPSLATE_DIAMOND_ORE, ModBlocks.ANDESITE_SPINEL_ORE);
                putAfter(entries, ModBlocks.ANDESITE_SPINEL_ORE.get(), ModBlocks.DIORITE_SPINEL_ORE);
                putAfter(entries, ModBlocks.DIORITE_SPINEL_ORE.get(), ModBlocks.GRANITE_SPINEL_ORE);
                putAfter(entries, ModBlocks.GRANITE_SPINEL_ORE.get(), ModBlocks.TUFF_SPINEL_ORE);
            }
        }

        if (tab == CreativeModeTabs.INGREDIENTS) {

            if (ModList.get().isLoaded(CAVERNS_AND_CHASMS_ID)) {
                putBefore(entries, Items.COAL, ModItems.ROUGH_SPINEL_SHARD);
                putAfter(entries, Items.GOLD_NUGGET, ModItems.SPINEL_SHARD);
                putAfter(entries, Items.RAW_GOLD, ModItems.ROUGH_SPINEL);
            }
        }

    }

    private static void putAfter(MutableHashedLinkedMap<ItemStack, CreativeModeTab.TabVisibility> entries, ItemLike after, Supplier<? extends ItemLike> supplier) {
        ItemLike key = supplier.get();
        if (!entries.contains(new ItemStack(after))) return;
        entries.putAfter(new ItemStack(after), new ItemStack(key), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }

    private static void putBefore(MutableHashedLinkedMap<ItemStack, CreativeModeTab.TabVisibility> entries, ItemLike before, Supplier<? extends ItemLike> supplier) {
        ItemLike key = supplier.get();
        if (!entries.contains(new ItemStack(before))) return;
        entries.putBefore(new ItemStack(before), new ItemStack(key), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }

}
