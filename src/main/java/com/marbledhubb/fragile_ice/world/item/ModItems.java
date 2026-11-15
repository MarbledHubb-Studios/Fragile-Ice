package com.marbledhubb.fragile_ice.world.item;

import com.marbledhubb.fragile_ice.FragileIce;
import com.marbledhubb.fragile_ice.world.level.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, FragileIce.MOD_ID);

    public static final RegistryObject<Item> CRACKED_ICE = ITEMS.register("cracked_ice", () -> new BlockItem(ModBlocks.CRACKED_ICE.get(), new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
