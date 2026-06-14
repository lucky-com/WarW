package com.war.renderer.entity.state;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.entity.state.EntityRenderState;

@Environment(EnvType.CLIENT)
public class WindRenderState extends EntityRenderState {
    public float xRot;
    public float yRot;
    public float shake;
}
