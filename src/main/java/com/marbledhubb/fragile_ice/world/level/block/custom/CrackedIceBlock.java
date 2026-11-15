package com.marbledhubb.fragile_ice.world.level.block.custom;

import com.marbledhubb.fragile_ice.world.level.block.state.properties.ModBlockStateProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HalfTransparentBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;

public class CrackedIceBlock extends HalfTransparentBlock {
    private static final int TICK_DELAY = 24;
    public static final IntegerProperty CRACKED_STAGE = ModBlockStateProperties.CRACKED_STAGE;

    public CrackedIceBlock(final Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(CRACKED_STAGE, 0));
    }

    @Override
    public void stepOn(final Level level, final BlockPos pos, final BlockState onState, final Entity entity) {
        LivingEntity livingEntity = (LivingEntity) entity;

        if (level instanceof ServerLevel serverLevel && !serverLevel.getBlockTicks().hasScheduledTick(pos, this)) {

            if (!livingEntity.getItemBySlot(EquipmentSlot.FEET).canWalkOnPowderedSnow(livingEntity)) {
                if (!entity.isSteppingCarefully()) {
                    this.slightlyCrack(onState, serverLevel, pos);

                    serverLevel.scheduleTick(pos, this, this.getTickDelay(serverLevel.getRandom()));
                }
            }
        }
    }

    protected void slightlyCrack(final BlockState state, final Level level, final BlockPos pos) {
        int cracked_stage = (Integer)state.getValue(CRACKED_STAGE);
        if (cracked_stage < 2) {
            level.setBlock(pos, (BlockState)state.setValue(CRACKED_STAGE, cracked_stage + 1), 2);
            SoundEvent crackingSound = this.getCrackingIceSound();

            this.playCrackingIceParticle(state, level, pos);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(state));
        } else {
            level.destroyBlock(pos, false);
        }
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CRACKED_STAGE);
    }

    private int getTickDelay(final RandomSource random) {
        return 24;
    }

    protected void playCrackingIceParticle(final BlockState state, final Level level, final BlockPos pos) {
        int cracked_stage = (Integer)state.getValue(CRACKED_STAGE);
        if (cracked_stage == 0) {
            level.levelEvent(2014, pos, getId(state));
        }
    }

    protected SoundEvent getCrackingIceSound() {
        return SoundEvents.GLASS_BREAK;
    }
}
