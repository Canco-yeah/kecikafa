package com.korku.kecikafa.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class GoatStalkerModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart head, jaw, rightArm, leftArm, rightLeg, leftLeg;

    public GoatStalkerModel(ModelPart root) {
        super(root);
        head = root.getChild("head");
        jaw = head.getChild("jaw");
        rightArm = root.getChild("right_arm");
        leftArm = root.getChild("left_arm");
        rightLeg = root.getChild("right_leg");
        leftLeg = root.getChild("left_leg");
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5, -15, -4, 10, 9, 8)
                .texOffs(36, 0).addBox(-4, -6, -3, 8, 5, 6)
                .texOffs(64, 0).addBox(-3, -1, -2, 6, 3, 5),
                PartPose.offset(-4, 14, 2));
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-2, -8, -3, 5, 5, 5)
                .texOffs(106, 0).addBox(-1, -10, -4, 5, 5, 5)
                .texOffs(126, 0).addBox(1, -12, -5, 5, 5, 5)
                .texOffs(146, 0).addBox(4, -13, -6, 5, 5, 5)
                .texOffs(166, 0).addBox(-2, -5, -2, 5, 7, 5)
                .texOffs(186, 0).addBox(9, -12, -8, 5, 5, 5),
                PartPose.offset(-4, 0, 2));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(206, 0).addBox(-5, -4, -5, 11, 9, 8)
                .texOffs(0, 17).addBox(-4, 5, -6, 9, 3, 6)
                .texOffs(30, 17).addBox(-5, -9, -2, 3, 5, 3)
                .texOffs(42, 17).addBox(-5, -13, -2, 3, 4, 3)
                .texOffs(54, 17).addBox(-6, -16, -2, 3, 3, 3)
                .texOffs(66, 17).addBox(-8, -17, -2, 3, 3, 3)
                .texOffs(78, 17).addBox(-9, -16, -2, 2, 3, 2)
                .texOffs(86, 17).addBox(-10, -14, -2, 2, 5, 2)
                .texOffs(94, 17).addBox(-9, -9, -2, 1, 3, 1)
                .texOffs(98, 17).addBox(3, -9, -2, 3, 5, 3)
                .texOffs(110, 17).addBox(3, -13, -2, 3, 4, 3)
                .texOffs(122, 17).addBox(4, -16, -2, 3, 3, 3)
                .texOffs(134, 17).addBox(6, -17, -2, 3, 3, 3)
                .texOffs(146, 17).addBox(8, -16, -2, 2, 3, 2)
                .texOffs(154, 17).addBox(9, -14, -2, 2, 5, 2)
                .texOffs(162, 17).addBox(9, -9, -2, 1, 3, 1),
                PartPose.offset(7, -9, -5));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(166, 17).addBox(-4, 1, -2, 2, 9, 3)
                .texOffs(176, 17).addBox(3, 1, -2, 2, 9, 3)
                .texOffs(186, 17).addBox(-2, 0, -1, 5, 11, 1)
                .texOffs(198, 17).addBox(-3, 10, -3, 7, 3, 4)
                .texOffs(220, 17).addBox(-2, 13, -3, 5, 3, 3),
                PartPose.offset(0, 7, -1));
        PartDefinition right_arm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(236, 17).addBox(-2, -1, -1, 3, 12, 3)
                .texOffs(0, 32).addBox(-3, 10, -3, 3, 12, 3)
                .texOffs(12, 32).addBox(-4, 20, -6, 5, 2, 4),
                PartPose.offset(-10, 2, 0));
        PartDefinition left_arm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(30, 32).addBox(-1, 0, -2, 3, 11, 3)
                .texOffs(42, 32).addBox(1, 10, -4, 3, 12, 3)
                .texOffs(54, 32).addBox(0, 20, -7, 5, 2, 4),
                PartPose.offset(1, 2, -1));
        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(72, 32).addBox(-2, 0, -2, 4, 10, 4),
                PartPose.offset(-6, 14, 4));
        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(88, 32).addBox(-2, 0, -2, 4, 10, 4),
                PartPose.offset(-1, 14, 4));
        return LayerDefinition.create(mesh, 256, 128);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);
        head.yRot = Mth.clamp(state.yRot, -30.0F, 30.0F) * Mth.DEG_TO_RAD;
        head.xRot = Mth.clamp(state.xRot, -20.0F, 20.0F) * Mth.DEG_TO_RAD;
        head.zRot = Mth.sin(state.ageInTicks * 0.07F) * 0.08F;
        jaw.xRot = -Math.abs(Mth.sin(state.ageInTicks * 0.12F)) * 0.18F;
        float swing = Mth.cos(state.walkAnimationPos * 0.5F) * state.walkAnimationSpeed;
        rightArm.xRot = swing * 0.8F;
        leftArm.xRot = -swing * 0.8F;
        rightLeg.xRot = -swing;
        leftLeg.xRot = swing;
    }
}
