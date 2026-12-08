package com.marbledhubb.fragile_ice.world.item;

import com.marbledhubb.fragile_ice.FragileIce;
import com.marbledhubb.fragile_ice.world.level.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static DeferredRegister.Items ITEMS = DeferredRegister.createItems(FragileIce.MOD_ID);

    public static final DeferredItem<Item> CRACKED_ICE = ITEMS.register("cracked_ice", () -> new BlockItem(ModBlocks.CRACKED_ICE.get(), new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
