package com.marbledhubb.fragile_ice.event;

import com.marbledhubb.fragile_ice.world.level.block.ModBlocks;
import com.marbledhubb.fragile_ice.world.level.block.custom.CrackedIceBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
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
        LivingEntity entity = event.getEntity();
        Level level = entity.level();
        if (!(level instanceof ServerLevel serverLevel)) return;

        BlockPos pos = entity.getOnPos();
        BlockState state = level.getBlockState(pos);
        if (!state.is(Blocks.ICE)) return;

        if (entity.getItemBySlot(EquipmentSlot.FEET).canWalkOnPowderedSnow(entity)) return;
        if (entity.isSteppingCarefully()) return;

        playIceCrackSound(level, pos);
        level.setBlock(pos, ModBlocks.CRACKED_ICE.get().defaultBlockState(), 3);
        serverLevel.scheduleTick(pos, ModBlocks.CRACKED_ICE.get(), CrackedIceBlock.TICK_DELAY);
    }

    @SubscribeEvent
    public static void jumpIceCracking(LivingFallEvent event) {
//        BlockState state = event.getEntity().getBlockStateOn();
//        LivingEntity entity = event.getEntity();
//        Level level = event.getEntity().getCommandSenderWorld();
//        BlockPos pos = event.getEntity().getOnPos();
//
//        if (state.is(Blocks.ICE)) {
//            if (event.getDistance() > 4) {
//                playIceCrackSound(level, pos);
//                level.setBlock(pos, ModBlocks.CRACKED_ICE.get().defaultBlockState(), 2);
//
//            } else if (event.getDistance() < 4 && !entity.isSteppingCarefully()) {
//                level.destroyBlock(pos, false);
//            }
//        }
    }
}

