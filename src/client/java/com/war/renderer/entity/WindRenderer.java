package com.war.renderer.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.war.War;
import com.war.entity.Wind;
import com.war.model.WindModel;
import com.war.model.geom.ModModelLayers;
import com.war.renderer.entity.state.WindRenderState;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.MethodsReturnNonnullByDefault;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.projectile.Projectile;
import org.jetbrains.annotations.NotNull;

@Environment(EnvType.CLIENT)
public  class WindRenderer extends EntityRenderer<Wind, WindRenderState> {

    private static final ResourceLocation TEXTURE_LOCATION = ResourceLocation.fromNamespaceAndPath(War.MOD_ID, "textures/entity/wind.png");
    private final WindModel model;
    public WindRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new WindModel(context.bakeLayer(ModModelLayers.WIND));
    }

    public void render(WindRenderState windRenderState, PoseStack poseStack, MultiBufferSource multiBufferSource, int i) {

        //应用旋转
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(windRenderState.yRot /*- 90.0F*/));
        poseStack.mulPose(Axis.XP.rotationDegrees(windRenderState.xRot));

        //获取顶点缓冲区
        VertexConsumer vertexConsumer = multiBufferSource.getBuffer(RenderType.entityCutout(TEXTURE_LOCATION));

        //设置模型动画（如果有的话）
        this.model.setupAnim(windRenderState);

        //将模型渲染到缓冲区
        this.model.renderToBuffer(poseStack, vertexConsumer, i, OverlayTexture.NO_OVERLAY);

        poseStack.popPose();

        super.render(windRenderState, poseStack, multiBufferSource, i);
    }

    public void extractRenderState(Wind wind, WindRenderState windRenderState, float f) {
        super.extractRenderState(wind, windRenderState, f);
        windRenderState.xRot = wind.getXRot() - 180f;
        windRenderState.yRot = -wind.getYRot();
    }

    public @NotNull WindRenderState createRenderState() {
        return new WindRenderState();
    }

}
