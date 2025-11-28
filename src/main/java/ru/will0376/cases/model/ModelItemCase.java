package ru.will0376.cases.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ModelItemCase {
    private final ModelPart casingMiddle01;
    private final ModelPart casingMiddleLeft;
    private final ModelPart casingMiddleRight;
    private final ModelPart casingVert01;
    private final ModelPart casingVert02;
    private final ModelPart casingVert03;
    private final ModelPart casingVert04;
    private final ModelPart caseMain;
    private final ModelPart casingLock01;
    private final ModelPart casingLock02;
    private final ModelPart handles;
    
    public ModelItemCase(ModelPart root) {
        this.casingMiddle01 = root.getChild("casing_middle_01");
        this.casingMiddleLeft = root.getChild("casing_middle_left");
        this.casingMiddleRight = root.getChild("casing_middle_right");
        this.casingVert01 = root.getChild("casing_vert_01");
        this.casingVert02 = root.getChild("casing_vert_02");
        this.casingVert03 = root.getChild("casing_vert_03");
        this.casingVert04 = root.getChild("casing_vert_04");
        this.caseMain = root.getChild("case_main");
        this.casingLock01 = root.getChild("casing_lock_01");
        this.casingLock02 = root.getChild("casing_lock_02");
        this.handles = root.getChild("handles");
    }
    
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        
        // Casing middle 01
        partdefinition.addOrReplaceChild("casing_middle_01",
            CubeListBuilder.create()
                .texOffs(72, 110)
                .addBox(-5.5F, -0.5F, -8.5F, 11, 1, 17),
            PartPose.offset(0.0F, 13.0F, 0.0F));
        
        // Casing middle left
        partdefinition.addOrReplaceChild("casing_middle_left",
            CubeListBuilder.create()
                .texOffs(1, 72)
                .addBox(-2.5F, -0.5F, -8.5F, 5, 1, 17),
            PartPose.offset(13.0F, 13.0F, 0.0F));
        
        // Casing middle right
        partdefinition.addOrReplaceChild("casing_middle_right",
            CubeListBuilder.create()
                .texOffs(0, 94)
                .addBox(-2.5F, -0.5F, -8.5F, 5, 1, 17),
            PartPose.offset(-13.0F, 13.0F, 0.0F));
        
        // Casing vert 01
        partdefinition.addOrReplaceChild("casing_vert_01",
            CubeListBuilder.create()
                .texOffs(1, 1)
                .addBox(-0.5F, -6.5F, -8.5F, 1, 13, 17),
            PartPose.offset(10.0F, 18.0F, 0.0F));
        
        // Casing vert 02
        partdefinition.addOrReplaceChild("casing_vert_02",
            CubeListBuilder.create()
                .texOffs(81, 1)
                .addBox(-0.5F, -6.5F, -8.5F, 1, 13, 17),
            PartPose.offset(-10.0F, 18.0F, 0.0F));
        
        // Casing vert 03
        partdefinition.addOrReplaceChild("casing_vert_03",
            CubeListBuilder.create()
                .texOffs(41, 1)
                .addBox(-0.5F, -6.5F, -8.5F, 1, 13, 17),
            PartPose.offset(6.0F, 18.0F, 0.0F));
        
        // Casing vert 04
        partdefinition.addOrReplaceChild("casing_vert_04",
            CubeListBuilder.create()
                .texOffs(79, 53)
                .addBox(-0.5F, -6.5F, -8.5F, 1, 13, 17),
            PartPose.offset(-6.0F, 18.0F, 0.0F));
        
        // Main case body
        partdefinition.addOrReplaceChild("case_main",
            CubeListBuilder.create()
                .texOffs(0, 35)
                .addBox(-15.0F, -7.0F, -8.0F, 30, 14, 16),
            PartPose.offset(0.0F, 18.0F, 0.0F));
        
        // Lock 01
        partdefinition.addOrReplaceChild("casing_lock_01",
            CubeListBuilder.create()
                .texOffs(49, 92)
                .addBox(-1.0F, -1.5F, -8.5F, 2, 3, 17),
            PartPose.offset(8.0F, 14.0F, 0.0F));
        
        // Lock 02
        partdefinition.addOrReplaceChild("casing_lock_02",
            CubeListBuilder.create()
                .texOffs(49, 70)
                .addBox(-1.0F, -1.5F, -8.5F, 2, 3, 17),
            PartPose.offset(-8.0F, 14.0F, 0.0F));
        
        // Handles
        partdefinition.addOrReplaceChild("handles",
            CubeListBuilder.create()
                .texOffs(1, 118)
                .addBox(-15.5F, -1.0F, -2.5F, 31, 2, 5),
            PartPose.offset(0.0F, 15.0F, 0.0F));
        
        return LayerDefinition.create(meshdefinition, 128, 128);
    }
    
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, 
                               int color) {
        this.casingMiddle01.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingMiddleLeft.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingMiddleRight.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingVert01.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingVert02.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingVert03.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingVert04.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.caseMain.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingLock01.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.casingLock02.render(poseStack, buffer, packedLight, packedOverlay, color);
        this.handles.render(poseStack, buffer, packedLight, packedOverlay, color);
    }
}
