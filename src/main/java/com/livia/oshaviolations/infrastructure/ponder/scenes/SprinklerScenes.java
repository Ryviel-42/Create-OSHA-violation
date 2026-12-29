package com.livia.oshaviolations.infrastructure.ponder.scenes;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.POWERED;

public class SprinklerScenes {
    public static void sprinklerUse(SceneBuilder builder, SceneBuildingUtil util){
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("sprinkleruse","Using the sprinkler");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.world().showSection(
                util.select().fromTo(0, 1, 0, 3, 1, 3),
                Direction.DOWN
        );
        scene.overlay().showText(60)
                .text("Sometimes fires break out in your factory")
                .attachKeyFrame()
                .pointAt(new Vec3(3,1,3));
        scene.idle(60);
        scene.world().showSection(util.select().fromTo(0,2,0,3,3,3),Direction.DOWN);
        scene.overlay().showText(60)
                .text("In this case you set up a sprinkler")
                .placeNearTarget()
                .attachKeyFrame()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(70);
        scene.overlay().showText(60)
                .text("When powered and the tank above supplied with fluid")
                .placeNearTarget()
                .attachKeyFrame()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(60);
        scene.world().setBlocks(util.select().position(2, 3, 1), Blocks.LEVER.defaultBlockState().setValue(BlockStateProperties.POWERED, true), false);
        scene.idle(5);
        scene.world().setBlocks(util.select().fromTo(0,1,0,3,1,3),Blocks.AIR.defaultBlockState(),false);
        scene.overlay().showText(60)
                .text("It sprays particles to put out fire")
                .placeNearTarget()
                .attachKeyFrame()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(70);
        scene.overlay().showText(60)
                .text("Just make sure theres water in the tank...")
                .placeNearTarget()
                .attachKeyFrame()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(70);
    }
}
