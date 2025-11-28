package ru.will0376.cases.client;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.will0376.cases.Cases;
import ru.will0376.cases.model.ModelGuiCase;
import ru.will0376.cases.model.ModelItemCase;

@OnlyIn(Dist.CLIENT)
@Mod.EventBusSubscriber(modid = Cases.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModelRegistry {
    
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.ITEM_CASE, ModelItemCase::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.GUI_CASE, ModelGuiCase::createBodyLayer);
    }
}
