package com.marbledhubb.fragile_ice.event;

import com.marbledhubb.fragile_ice.world.level.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class IceCrackingEvent {

    private static void playIceCrackSound(Level level, BlockPos pos) {
        level.playSound(null, pos, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 0.7F, 0.9F + level.random.nextFloat() * 0.2F);
    }

    @SubscribeEvent
    public static void iceCracking(LivingEvent.LivingTickEvent event) {
        BlockState state = event.getEntity().getBlockStateOn();
        LivingEntity entity = event.getEntity();
        Level level = event.getEntity().getCommandSenderWorld();
        BlockPos pos = event.getEntity().getOnPos();

//        if (!entity.getItemBySlot(EquipmentSlot.FEET).canWalkOnPowderedSnow(entity)) {
//            if (!entity.isSteppingCarefully()) {
//
//            }
//        }
    }

    @SubscribeEvent
    public static void jumpIceCracking(LivingFallEvent event) {
        BlockState state = event.getEntity().getBlockStateOn();
        LivingEntity entity = event.getEntity();
        Level level = event.getEntity().getCommandSenderWorld();
        BlockPos pos = event.getEntity().getOnPos();

        if (state.is(Blocks.ICE) || state.is(ModBlocks.IMPACTED_ICE.get())) {
            if (event.getDistance() > 6) {
                playIceCrackSound(level, pos);
                level.setBlock(pos, ModBlocks.FRACTURED_ICE.get().defaultBlockState(), 1);
            } else if (event.getDistance() < 6 && !entity.isSteppingCarefully()) {
                playIceCrackSound(level, pos);
                level.setBlock(pos, ModBlocks.IMPACTED_ICE.get().defaultBlockState(), 1);
            }
        }

        if (!entity.isSteppingCarefully()) {
            if (state.is(ModBlocks.IMPACTED_ICE.get())) {
                playIceCrackSound(level, pos);
                level.setBlock(pos, ModBlocks.CRACKED_ICE.get().defaultBlockState(), 1);

            }
            if (state.is(ModBlocks.CRACKED_ICE.get())) {
                playIceCrackSound(level, pos);
                level.setBlock(pos, ModBlocks.FRACTURED_ICE.get().defaultBlockState(), 1);

            }
            if (state.is(ModBlocks.FRACTURED_ICE.get())) {
                level.destroyBlock(pos, true);

            }
        }
    }
}

