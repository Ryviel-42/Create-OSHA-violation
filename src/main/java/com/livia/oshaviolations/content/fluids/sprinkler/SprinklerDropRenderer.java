package com.livia.oshaviolations.content.fluids.sprinkler;

import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.NoopRenderer;

public class SprinklerDropRenderer extends NoopRenderer<SprinklerDropEntity> {
    public SprinklerDropRenderer(EntityRendererProvider.Context context) {
        super(context);
    }
}
