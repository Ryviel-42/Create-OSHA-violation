package com.livia.oshaviolations.content.contraptions.actors.harvester;

import com.livia.oshaviolations.AllDamageSources;
import com.simibubi.create.content.kinetics.base.BlockBreakingMovementBehaviour;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.Level;

public class HarvesterDamageBehaviour extends BlockBreakingMovementBehaviour {
    @Override
    protected DamageSource getDamageSource(Level level){
        return level.damageSources().source(AllDamageSources.HARVESTER);
    }
}
