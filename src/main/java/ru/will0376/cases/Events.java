package ru.will0376.cases;

import net.minecraft.client.Minecraft;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;

@Mod.EventBusSubscriber(modid = Cases.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class Events {
    
    @OnlyIn(Dist.CLIENT)
    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        Minecraft mc = Minecraft.getInstance();
        if (ClientSetup.keyOpenCases != null && ClientSetup.keyOpenCases.consumeClick() && mc.player != null) {
            mc.player.connection.sendCommand("jcases list");
        }
    }
    
    @Mod.EventBusSubscriber(modid = Cases.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
    public static class ModEvents {
        @SubscribeEvent
        public static void onRegisterSounds(RegisterEvent event) {
            event.register(Registries.SOUND_EVENT, helper -> {
                ResourceLocation rl = ResourceLocation.fromNamespaceAndPath(Cases.MOD_ID, "rolling");
                SoundEvent soundEvent = SoundEvent.createVariableRangeEvent(rl);
                helper.register(rl, soundEvent);
                Rolling.ROLLING_SOUND = soundEvent;
            });
        }
    }
}
