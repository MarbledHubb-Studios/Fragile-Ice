package com.marbledhubb.fragile_ice;

import com.marbledhubb.fragile_ice.world.item.ModItems;
import com.marbledhubb.fragile_ice.world.level.block.ModBlocks;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegistryObject;

@Mod(FragileIce.MOD_ID)
public class FragileIce
{
    public static final String MOD_ID = "fragile_ice";

    // Who's brittle now, Mojang?

    public FragileIce(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();
        MinecraftForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::onCreativeModeTab);

        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
    }

    @SubscribeEvent
    public void onCreativeModeTab(BuildCreativeModeTabContentsEvent event)
    {
        if(event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS)
        {
            addCreativeModeTabEntry(event, ModItems.CRACKED_ICE);
        }
    }

    private void addCreativeModeTabEntry(BuildCreativeModeTabContentsEvent event, RegistryObject<Item> item)
    {
        ItemStack itemStack = item.get().getDefaultInstance();
        event.getEntries().putAfter(Items.ICE.getDefaultInstance(),itemStack,event.getEntries().get(Items.ICE.getDefaultInstance()));
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {

    }
}
