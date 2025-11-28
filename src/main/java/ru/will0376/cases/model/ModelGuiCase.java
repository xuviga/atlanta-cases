package ru.will0376.cases.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class ModelGuiCase {
    private final ModelPart fence;
    private final ModelPart fence1;
    private final ModelPart fence2;
    private final ModelPart fence3;
    private final ModelPart fence4;
    private final ModelPart fence5;
    private final ModelPart fence6;
    private final ModelPart fence7;
    private final ModelPart fence8;
    private final ModelPart fence9;
    private final ModelPart fence10;
    private final ModelPart fence11;
    private final ModelPart fence12;
    private final ModelPart back;
    private final ModelPart back1;
    private final ModelPart back2;
    private final ModelPart back3;
    private final ModelPart back4;
    private final ModelPart stay;
    private final ModelPart stay1;
    private final ModelPart block;
    
    public ModelGuiCase(ModelPart root) {
        this.fence = root.getChild("fence");
        this.fence1 = root.getChild("fence1");
        this.fence2 = root.getChild("fence2");
        this.fence3 = root.getChild("fence3");
        this.fence4 = root.getChild("fence4");
        this.fence5 = root.getChild("fence5");
        this.fence6 = root.getChild("fence6");
        this.fence7 = root.getChild("fence7");
        this.fence8 = root.getChild("fence8");
        this.fence9 = root.getChild("fence9");
        this.fence10 = root.getChild("fence10");
        this.fence11 = root.getChild("fence11");
        this.fence12 = root.getChild("fence12");
        this.back = root.getChild("back");
        this.back1 = root.getChild("back1");
        this.back2 = root.getChild("back2");
        this.back3 = root.getChild("back3");
        this.back4 = root.getChild("back4");
        this.stay = root.getChild("stay");
        this.stay1 = root.getChild("stay1");
        this.block = root.getChild("block");
    }
    
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        
        // Horizontal fences
        partdefinition.addOrReplaceChild("fence",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -0.5F, -16.0F, 1, 1, 32),
            PartPose.offset(0.0F, 23.5F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence1",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -0.5F, -16.0F, 1, 1, 32),
            PartPose.offset(0.0F, 20.5F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence2",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -0.5F, -16.0F, 1, 1, 32),
            PartPose.offset(0.0F, 17.5F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence3",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -0.5F, -16.0F, 1, 1, 32),
            PartPose.offset(0.0F, 14.5F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence4",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -0.5F, -16.0F, 1, 1, 32),
            PartPose.offset(0.0F, 11.5F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence5",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -0.5F, -16.0F, 1, 1, 32),
            PartPose.offset(0.0F, 8.5F, 0.0F));
        
        // Vertical fences
        partdefinition.addOrReplaceChild("fence6",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, -15.5F, -1.5708F, 0.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence7",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, 15.5F, -1.5708F, 0.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence8",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, 0.0F, -1.5708F, 0.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence9",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, 11.0F, -1.5708F, 0.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence10",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, 5.0F, -1.5708F, 0.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence11",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, -11.0F, -1.5708F, 0.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("fence12",
            CubeListBuilder.create()
                .texOffs(17, 17)
                .addBox(-0.5F, -0.5F, -7.5F, 1, 1, 15),
            PartPose.offsetAndRotation(-0.13F, 16.5F, -5.0F, -1.5708F, 0.0F, 0.0F));
        
        // Back panels
        partdefinition.addOrReplaceChild("back",
            CubeListBuilder.create()
                .texOffs(0, 33)
                .addBox(-0.5F, -8.0F, -16.0F, 1, 16, 32),
            PartPose.offset(-17.0F, 16.0F, 0.0F));
        
        partdefinition.addOrReplaceChild("back1",
            CubeListBuilder.create()
                .texOffs(0, 33)
                .addBox(-0.5F, -8.0F, -16.0F, 1, 16, 32),
            PartPose.offsetAndRotation(-8.5F, 23.5F, 0.0F, 0.0F, 0.0F, -1.5708F));
        
        partdefinition.addOrReplaceChild("back2",
            CubeListBuilder.create()
                .texOffs(0, 33)
                .addBox(-0.5F, -8.0F, -16.0F, 1, 16, 32),
            PartPose.offsetAndRotation(-8.5F, 8.5F, 0.0F, 0.0F, 0.0F, 1.5708F));
        
        partdefinition.addOrReplaceChild("back3",
            CubeListBuilder.create()
                .texOffs(15, 64)
                .addBox(-8.0F, -8.0F, -0.5F, 16, 16, 1),
            PartPose.offsetAndRotation(-8.5F, 16.36F, -15.5F, 0.0F, 0.0F, -1.5708F));
        
        partdefinition.addOrReplaceChild("back4",
            CubeListBuilder.create()
                .texOffs(15, 64)
                .addBox(-8.0F, -8.0F, -0.5F, 16, 16, 1),
            PartPose.offsetAndRotation(-8.5F, 16.36F, 15.5F, 0.0F, 3.1416F, -1.5708F));
        
        // Stay/support
        partdefinition.addOrReplaceChild("stay",
            CubeListBuilder.create()
                .texOffs(35, 0)
                .addBox(-3.0F, -0.5F, -11.0F, 6, 1, 22),
            PartPose.offsetAndRotation(-9.0F, 18.0F, 0.6217537F, 0.0F, 0.0F, 0.3157F));
        
        partdefinition.addOrReplaceChild("stay1",
            CubeListBuilder.create()
                .texOffs(71, 4)
                .addBox(-1.0F, -3.5F, -4.5F, 2, 7, 9),
            PartPose.offset(-8.291135F, 22.32676F, 0.6217537F));
        
        // Block (number indicator)
        partdefinition.addOrReplaceChild("block",
            CubeListBuilder.create()
                .texOffs(0, 0)
                .addBox(-0.5F, -2.0F, -1.5F, 1, 4, 3),
            PartPose.offset(-3.0F, 6.0F, -11.0F));
        
        return LayerDefinition.create(meshdefinition, 128, 128);
    }
    
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay,
                               float fenceOffset, float numOffset) {
        // Render fences with offset
        poseStack.pushPose();
        poseStack.translate(0.0F, fenceOffset, 0.0F);
        this.fence.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence1.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence2.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence3.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence4.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence5.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence6.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence7.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence8.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence9.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence10.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence11.render(poseStack, buffer, packedLight, packedOverlay);
        this.fence12.render(poseStack, buffer, packedLight, packedOverlay);
        poseStack.popPose();
        
        // Render back panels
        this.back.render(poseStack, buffer, packedLight, packedOverlay);
        this.back1.render(poseStack, buffer, packedLight, packedOverlay);
        this.back2.render(poseStack, buffer, packedLight, packedOverlay);
        this.back3.render(poseStack, buffer, packedLight, packedOverlay);
        this.back4.render(poseStack, buffer, packedLight, packedOverlay);
        
        // Render stay (support)
        this.stay.render(poseStack, buffer, packedLight, packedOverlay);
        this.stay1.render(poseStack, buffer, packedLight, packedOverlay);
        
        // Render number block with offset
        poseStack.pushPose();
        poseStack.translate(0.0F, numOffset, 0.0F);
        this.block.render(poseStack, buffer, packedLight, packedOverlay);
        poseStack.popPose();
    }
}
