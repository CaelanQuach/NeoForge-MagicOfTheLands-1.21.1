package com.lpcodes.magicofthelands.item;

import com.lpcodes.magicofthelands.MagicOfTheLands;
import com.lpcodes.magicofthelands.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MagicOfTheLands.MODID);


    public static final Supplier<CreativeModeTab> MAGIC_OF_THE_LANDS_ITEMS = CREATIVE_MODE_TAB.register("magic_of_the_lands_items_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DECKBOX.get()))
                    .title(Component.translatable("creativetab.magicofthelands.items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.DECKBOX);
                        output.accept(ModItems.EMPTYCARD);
                    }).build());
    public static final Supplier<CreativeModeTab> MAGIC_OF_THE_LANDS_BLOCKS = CREATIVE_MODE_TAB.register("magic_of_the_lands_blocks_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModBlocks.PAPER_BLOCK.get()))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(MagicOfTheLands.MODID, "magic_of_the_lands_items_tab"))
                    .title(Component.translatable("creativetab.magicofthelands.blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.MANA_BLOCK);
                        output.accept(ModBlocks.PAPER_BLOCK);
                    }).build());


    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
