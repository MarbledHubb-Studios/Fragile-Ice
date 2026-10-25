package com.marbledhubb.fragile_ice.world.level.block;

import com.marbledhubb.fragile_ice.FragileIce;
import com.marbledhubb.fragile_ice.world.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, FragileIce.MOD_ID);

    public static final RegistryObject<Block> IMPACTED_ICE = registerBlock("impacted_ice", () -> new IceBlock(BlockBehaviour.Properties.copy(Blocks.ICE).noOcclusion().randomTicks()));
    public static final RegistryObject<Block> CRACKED_ICE = registerBlock("cracked_ice", () -> new IceBlock(BlockBehaviour.Properties.copy(Blocks.ICE).noOcclusion().randomTicks()));
    public static final RegistryObject<Block> FRACTURED_ICE = registerBlock("fractured_ice", () -> new IceBlock(BlockBehaviour.Properties.copy(Blocks.ICE).noOcclusion().randomTicks()));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
