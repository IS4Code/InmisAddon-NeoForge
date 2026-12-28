package net.inmisaddon.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;

public class BackpackModel extends Model {

    private final ModelPart base;

    public BackpackModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.base = root.getChild("base");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition meshDefinition = new MeshDefinition();
        PartDefinition root = meshDefinition.getRoot();
        PartDefinition base = root.addOrReplaceChild("base", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));
        base.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(50, 0).mirror().addBox(-5.0F, -5.0F, -4.0F, 5.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
                PartPose.offsetAndRotation(-1.0F, -5.0F, -1.0F, -3.1416F, -1.3963F, 3.1416F));
        base.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(50, 0).mirror().addBox(-7.0F, -5.0F, 0.0F, 5.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false),
                PartPose.offsetAndRotation(-1.0F, -5.0F, 1.0F, 0.0F, -1.3963F, 0.0F));
        base.addOrReplaceChild("cube_r3",
                CubeListBuilder.create().texOffs(38, 0).addBox(0.0F, -5.0F, 3.0F, 5.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(38, 0).addBox(0.0F, -5.0F, -2.0F, 5.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.0F, -11.0F, -2.5F, -1.5708F, -0.7854F, 1.5708F));
        base.addOrReplaceChild("cube_r4",
                CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, -4.0F, -5.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).texOffs(0, 0).mirror()
                        .addBox(-1.0F, -4.0F, 4.0F, 4.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false).texOffs(54, 12).addBox(3.0F, -9.0F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                        .texOffs(0, 14).addBox(3.0F, -5.0F, -3.0F, 2.0F, 5.0F, 6.0F, new CubeDeformation(0.0F)).texOffs(25, 6).mirror()
                        .addBox(-1.0F, -10.0F, -4.0F, 4.0F, 10.0F, 8.0F, new CubeDeformation(0.01F)).mirror(false),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, -1.5708F, 0.0F));
        base.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(1, 0).addBox(-3.75F, -0.25F, -4.0F, 4.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)),
                PartPose.offsetAndRotation(1.0F, -11.0F, 3.5F, -1.5708F, -0.7854F, 1.5708F));
        return LayerDefinition.create(meshDefinition, 64, 64);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, int color) {
        this.base.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
