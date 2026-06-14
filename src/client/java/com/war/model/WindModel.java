package com.war.model;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.util.Mth;

import javax.swing.text.html.parser.Entity;

// Made with Blockbench 5.0.2
// Exported for Minecraft version 1.17+ for Yarn
// Paste this class into your mod and generate all required imports
@Environment(EnvType.CLIENT)
public class WindModel extends EntityModel<EntityRenderState> {
    private static final int ROTATION_SPEED = 16;
    private final ModelPart bone;
    private final ModelPart bone2;

    public WindModel(ModelPart modelPart) {
        super(modelPart, RenderType::entityTranslucent);
        this.bone = modelPart.getChild("bone");
        this.bone2 = modelPart.getChild("bone2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition partDefinition = meshDefinition.getRoot();

        // Bone (Root)
        PartDefinition bone = partDefinition.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 3.0F));

        // Bone Cuboids (Wings/Leaves)
        bone.addOrReplaceChild("cube_r1", CubeListBuilder.create()
                        .texOffs(0, 4).addBox(-2.0F, 2.0F, -8.0F, 4.0F, 1.0F, 1.0F)
                        .texOffs(0, 2).addBox(-4.0F, 2.0F, -7.0F, 8.0F, 1.0F, 1.0F)
                        .texOffs(0, 0).addBox(-5.0F, 2.0F, -6.0F, 10.0F, 1.0F, 1.0F)
                        .texOffs(0, 6).addBox(-6.0F, 2.0F, -5.0F, 4.0F, 1.0F, 1.0F)
                        .texOffs(0, 8).addBox(2.0F, 2.0F, -5.0F, 4.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        // Bone2 (Child of Root)
        PartDefinition bone2 = partDefinition.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 3.0F));

        // Bone2 Cuboids
        bone2.addOrReplaceChild("cube_r2", CubeListBuilder.create()
                        .texOffs(1, 11).addBox(4.0F, 2.0F, -4.0F, 2.0F, 1.0F, 1.0F)
                        .texOffs(11, 5).addBox(-6.0F, 2.0F, -4.0F, 2.0F, 1.0F, 1.0F)
                        .texOffs(10, 7).addBox(5.0F, 2.0F, -2.0F, 1.0F, 1.0F, 1.0F)
                        .texOffs(8, 10).addBox(-6.0F, 2.0F, -2.0F, 1.0F, 1.0F, 1.0F),
                PartPose.offset(0.0F, 0.0F, 0.0F));

        return LayerDefinition.create(meshDefinition, 32, 32);
    }

    @Override
    public void setupAnim(EntityRenderState windRenderState) {
        super.setupAnim(windRenderState);
        this.bone.setPos(0.0F, -5F, 0F);
        this.bone2.setPos(0.0F, -5F, 0F);
    }
}