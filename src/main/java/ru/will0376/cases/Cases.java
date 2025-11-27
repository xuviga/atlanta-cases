package ru.will0376.cases;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.SimpleChannel;
import ru.will0376.cases.network.CasesListPacket;
import ru.will0376.cases.network.CasesMainPacket;
import ru.will0376.cases.network.CasesViewPacket;
import ru.will0376.cases.server.CasesCommand;
import ru.will0376.cases.server.JCases;

import java.io.File;

@Mod(Cases.MOD_ID)
public class Cases {

    public static final String MOD_ID = "cases";
    public static final String MOD_NAME = "Cases";
    public static final String VERSION = "3.0.0";
    
    public static final SimpleChannel NETWORK = ChannelBuilder.named(
        ResourceLocation.fromNamespaceAndPath(MOD_ID, "main"))
        .simpleChannel();
    
    public Cases(IEventBus modEventBus) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::registerKeyBindings);
        
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new Events());
    }
    
    private void registerKeyBindings(net.minecraftforge.client.event.RegisterKeyMappingsEvent event) {
        if (event.getClass().getSimpleName().equals("RegisterKeyMappingsEvent")) {
            ClientSetup.registerKeyBindings();
            event.register(ClientSetup.keyOpenCases);
        }
    }
    
    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            NETWORK.messageBuilder(CasesMainPacket.class)
                .encoder(CasesMainPacket::encode)
                .decoder(CasesMainPacket::decode)
                .consumerMainThread(CasesMainPacket::handle)
                .add();
            NETWORK.messageBuilder(CasesListPacket.class)
                .encoder(CasesListPacket::encode)
                .decoder(CasesListPacket::decode)
                .consumerMainThread(CasesListPacket::handle)
                .add();
            NETWORK.messageBuilder(CasesViewPacket.class)
                .encoder(CasesViewPacket::encode)
                .decoder(CasesViewPacket::decode)
                .consumerMainThread(CasesViewPacket::handle)
                .add();
                
            // Initialize on server side
            File configDir = new File("config");
            JCases.confPath = new File(configDir, "cases");
            JCases.confPath.mkdirs();
            JCases.initCases();
            JCases.initPlayers();
        });
    }
    
    private void clientSetup(final FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ClientSetup.registerKeyBindings();
        });
    }
    
    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        CasesCommand.register(event.getDispatcher());
    }
}
