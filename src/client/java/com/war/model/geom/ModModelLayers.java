package com.war.model.geom;

import com.war.model.WindModel;
import com.war.model.WindModel2;
import com.war.registry.ModEntities;
import com.war.renderer.entity.WindRenderer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;

@Environment(EnvType.CLIENT)
public class ModModelLayers {

    public static final ModelLayerLocation WIND = register("wind");

    //原版史山
    private static ModelLayerLocation register(String string) {
        return register(string, "main");
    }
    private static ModelLayerLocation register(String string, String string2) {
        ModelLayerLocation modelLayerLocation = createLocation(string, string2);
        return modelLayerLocation;
    }
    private static ModelLayerLocation createLocation(String string, String string2) {
        return new ModelLayerLocation(ResourceLocation.withDefaultNamespace(string), string2);
    }
    //原版史山

    public static void initialize(){
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.WIND, WindModel::createBodyLayer);
        EntityRendererRegistry.register(ModEntities.WIND, WindRenderer::new);
    }
}
