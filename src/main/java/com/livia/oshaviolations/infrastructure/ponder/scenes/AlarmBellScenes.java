package com.livia.oshaviolations.infrastructure.ponder.scenes;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;
import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;
import net.createmod.ponder.api.scene.Selection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class AlarmBellScenes {
    public static void alarmBellIntro(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);
        scene.title("intro", "Detecting Overstress with alarm bell");
        scene.configureBasePlate(0, 0, 5);
        scene.world().showSection(util.select().layer(0), Direction.UP);
        scene.world().showSection(
                util.select().fromTo(0, 1, 0, 3, 1, 3),
                Direction.DOWN
        );
        scene.world().showSection(util.select().fromTo(0, 2, 0, 3, 2, 3),Direction.DOWN);
        scene.idle(20);
        scene.overlay().showText(60)
                .text("Alarm bells emit a redstone signal on overstress")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(80);
        scene.world().setKineticSpeed(util.select().everywhere(), 0);
        scene.world().toggleRedstonePower(util.select().everywhere());
        scene.idle(40);
        scene.overlay().showText(40)
                .text("They have two modes")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(60);
        scene.overlay().showText(80)
                .text("Impulse, which turns off redstone when stress returns")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(100);
        scene.world().setKineticSpeed(util.select().everywhere(), 16);
        scene.world().toggleRedstonePower(util.select().everywhere());
        scene.idle(40);
        scene.world().setKineticSpeed(util.select().everywhere(), 0);
        scene.world().toggleRedstonePower(util.select().everywhere());
        scene.overlay().showText(80)
                .text("And Toggle, which needs a wrench click to turn off")
                .attachKeyFrame()
                .placeNearTarget()
                .pointAt(util.vector().blockSurface(util.grid().at(3, 1, 4), Direction.WEST));
        scene.idle(100);
        scene.world().setKineticSpeed(util.select().everywhere(), 16);
    }
}
