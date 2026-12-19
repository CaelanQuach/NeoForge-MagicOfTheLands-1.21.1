package com.lpcodes.magicofthelands.item;

import com.lpcodes.magicofthelands.MagicOfTheLands;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MagicOfTheLands.MODID);


    //Item List
    public static final DeferredItem<Item> DECKBOX = ITEMS.register("deck_box",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> EMPTYCARD = ITEMS.register("empty_card",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

}
