package com.marbledhubb.fragile_ice.world.level.block;

import com.marbledhubb.fragile_ice.FragileIce;
import com.marbledhubb.fragile_ice.world.level.block.custom.CrackedIceBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {
    public static DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FragileIce.MOD_ID);

    public static final DeferredBlock<CrackedIceBlock> CRACKED_ICE = BLOCKS.registerBlock("cracked_ice", CrackedIceBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.ICE).noOcclusion().randomTicks());

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
