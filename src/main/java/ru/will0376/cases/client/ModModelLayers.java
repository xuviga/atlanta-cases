package ru.will0376.cases.client;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import ru.will0376.cases.Cases;

@OnlyIn(Dist.CLIENT)
public class ModModelLayers {
    public static final ModelLayerLocation ITEM_CASE = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath(Cases.MOD_ID, "item_case"), "main");
    
    public static final ModelLayerLocation GUI_CASE = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath(Cases.MOD_ID, "gui_case"), "main");
}
