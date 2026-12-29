package com.livia.oshaviolations.content.kinetics.alarmbell;

import com.livia.oshaviolations.AllBlockEntities;
import com.livia.oshaviolations.CreateOSHAviolation;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.steamEngine.SteamEngineValueBox;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.INamedIconOptions;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollOptionBehaviour;
import com.simibubi.create.foundation.gui.AllIcons;
import com.simibubi.create.foundation.utility.CreateLang;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.List;

import static com.livia.oshaviolations.content.kinetics.alarmbell.AlarmBellBlock.TOGGLE_MODE;

//My first (mostly) functional kinetic block ^w^
public class AlarmBellBlockEntity extends KineticBlockEntity {
    public AlarmBellBlockEntity(BlockPos pos, BlockState state){
        super(AllBlockEntities.ALARM_BELL.get(),pos,state);
    }
    public int dongCoolDown = 0;

    protected ScrollOptionBehaviour<AlarmMode> alarmMode;

    public enum AlarmMode implements INamedIconOptions {
        TOGGLE,
        IMPULSE;

        @Override
        public AllIcons getIcon() {
            return switch (this) {
                case TOGGLE -> AllIcons.I_CONFIG_LOCKED;
                case IMPULSE -> AllIcons.I_CONFIG_UNLOCKED;
            };
        }

        @Override
        public String getTranslationKey() {
            return "createoshaviolation.alarm_mode." + name().toLowerCase();
        }
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours){
        alarmMode = new ScrollOptionBehaviour<>(
                AlarmMode.class,
                CreateLang.translateDirect("createoshaviolation.alarm_mode"),
                this,
                new AlarmBellValueBox()
        );
        alarmMode.withCallback(value -> onAlarmModeChanged());
        behaviours.add(alarmMode);
    }

    private void onAlarmModeChanged(){
        if (level.isClientSide || level == null)return;

        boolean toggle = alarmMode.get() != AlarmMode.IMPULSE;
        BlockState state = getBlockState();
        if (state.getValue(TOGGLE_MODE) != toggle){
            level.setBlock(
                    worldPosition,
                    state.setValue(TOGGLE_MODE,toggle),
                    AlarmBellBlock.UPDATE_ALL
            );
        }

    }


    public void tick(){
        super.tick();
        BlockState state = getBlockState();
        if (level == null||level.isClientSide)return;
        if (isOverStressed()){
            //CreateOSHAviolation.LOGGER.info("{}",dongCoolDown);
            if (dongCoolDown <= 0) {
                //PLACEHOLDER SOUND
                //CreateOSHAviolation.LOGGER.info("DONG");
                level.playSound(null,getBlockPos(),SoundEvents.BELL_BLOCK,SoundSource.BLOCKS,12,1.1f);
                dongCoolDown = 5;
            } else {
                dongCoolDown--;
            }
            setPowered(true,state);
        } else if (state.getValue(TOGGLE_MODE) == false){
            setPowered(false,state);
        }
    }

    @Override
    public float calculateStressApplied(){
        return 1;
    }

    private void setPowered(boolean powered,BlockState state){
        if (state.getValue(BlockStateProperties.POWERED) == powered)return;
        level.setBlock(worldPosition,state.setValue(BlockStateProperties.POWERED,powered), AlarmBellBlock.UPDATE_ALL);
    }
}
