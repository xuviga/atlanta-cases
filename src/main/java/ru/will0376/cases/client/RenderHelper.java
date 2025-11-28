package ru.will0376.cases.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.joml.Quaternionf;
import ru.will0376.cases.model.ModelGuiCase;
import ru.will0376.cases.model.ModelItemCase;

@OnlyIn(Dist.CLIENT)
public class RenderHelper {
    
    private static ModelItemCase itemCaseModel;
    private static ModelGuiCase guiCaseModel;
    
    public static void initModels() {
        Minecraft minecraft = Minecraft.getInstance();
        if (itemCaseModel == null) {
            itemCaseModel = new ModelItemCase(
                minecraft.getEntityModels().bakeLayer(ModModelLayers.ITEM_CASE));
        }
        if (guiCaseModel == null) {
            guiCaseModel = new ModelGuiCase(
                minecraft.getEntityModels().bakeLayer(ModModelLayers.GUI_CASE));
        }
    }
    
    /**
     * Render 3D case model in GUI
     */
    public static void renderCaseModel(GuiGraphics graphics, int x, int y, float rotation, 
                                       ResourceLocation texture) {
        initModels();
        
        PoseStack poseStack = graphics.pose();
        poseStack.pushPose();
        
        // Position and scale
        poseStack.translate(x + 27, y - 12, 100);
        poseStack.scale(20.0F, -20.0F, 20.0F);
        
        // Rotation
        poseStack.mulPose(new Quaternionf().rotateXYZ(
            (float) Math.toRadians(-8), 
            (float) Math.toRadians(rotation), 
            0.0F));
        
        // Render
        MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance()
            .renderBuffers().bufferSource();
        RenderType renderType = RenderType.entityCutout(texture);
        VertexConsumer vertexConsumer = bufferSource.getBuffer(renderType);
        
        itemCaseModel.renderToBuffer(poseStack, vertexConsumer, 15728880, 655360, -1);
        
        bufferSource.endBatch();
        poseStack.popPose();
    }
    
    /**
     * Render GUI case model with animation
     */
    public static void renderGuiCaseModel(PoseStack poseStack, ResourceLocation texture,
                                         float fenceOffset, float numOffset) {
        initModels();
        
        poseStack.pushPose();
        
        MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance()
            .renderBuffers().bufferSource();
        RenderType renderType = RenderType.entityCutout(texture);
        VertexConsumer vertexConsumer = bufferSource.getBuffer(renderType);
        
        guiCaseModel.renderToBuffer(poseStack, vertexConsumer, 15728880, 655360, 
                                   fenceOffset, numOffset);
        
        bufferSource.endBatch();
        poseStack.popPose();
    }
    
    /**
     * Render 3D item in GUI with rotation
     */
    public static void render3DItem(GuiGraphics graphics, ItemStack itemStack, int x, int y, 
                                    float scale, float rotationX, float rotationY, float rotationZ) {
        PoseStack poseStack = graphics.pose();
        poseStack.pushPose();
        
        // Position and transformations
        poseStack.translate(x, y, 100);
        poseStack.scale(scale, -scale, scale);
        
        // Rotations
        poseStack.mulPose(new Quaternionf().rotateXYZ(
            (float) Math.toRadians(rotationX),
            (float) Math.toRadians(rotationY),
            (float) Math.toRadians(rotationZ)));
        
        // Enable lighting
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        
        // Render item
        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        MultiBufferSource.BufferSource bufferSource = Minecraft.getInstance()
            .renderBuffers().bufferSource();
        
        itemRenderer.renderStatic(itemStack, net.minecraft.world.item.ItemDisplayContext.GUI,
            15728880, 655360, poseStack, bufferSource, Minecraft.getInstance().level, 0);
        
        bufferSource.endBatch();
        RenderSystem.disableBlend();
        
        poseStack.popPose();
    }
}
