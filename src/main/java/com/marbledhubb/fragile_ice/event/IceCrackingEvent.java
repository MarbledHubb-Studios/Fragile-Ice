package com.marbledhubb.fragile_ice.event;

import com.marbledhubb.fragile_ice.world.level.block.ModBlocks;
import com.marbledhubb.fragile_ice.world.level.block.custom.CrackedIceBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber
public class IceCrackingEvent {

    private static void playIceCrackSound(Level level, BlockPos pos) {
        level.playSound(null, pos, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 0.7F, 0.9F + level.random.nextFloat() * 0.2F);
    }

    @SubscribeEvent
    public static void iceCracking(EntityTickEvent.Pre event) {


        Entity livingEntity = event.getEntity();
        if (livingEntity instanceof LivingEntity) return;

        Level level = livingEntity.level();
        if (!(level instanceof ServerLevel serverLevel)) return;

        BlockPos pos = livingEntity.getOnPos();
        BlockState state = level.getBlockState(pos);
        if (!state.is(Blocks.ICE)) return;

        //TODO see fragile ice task post in discord for more info. Trying to check with if (livingEntity instanceof LivingEntity) return; but it doesnt work as livingEntity.getItemBySlot() searches in the normal entity class, not LivingEntity
        //if (livingEntity.getItemBySlot(EquipmentSlot.FEET).canWalkOnPowderedSnow(livingEntity)) return;
        if (livingEntity.isSteppingCarefully()) return;

        playIceCrackSound(level, pos);
        level.setBlock(pos, ModBlocks.CRACKED_ICE.get().defaultBlockState(), 3);
        serverLevel.scheduleTick(pos, ModBlocks.CRACKED_ICE.get(), CrackedIceBlock.TICK_DELAY);
    }
}

