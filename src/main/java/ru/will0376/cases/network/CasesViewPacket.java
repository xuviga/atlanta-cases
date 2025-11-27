package ru.will0376.cases.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.network.CustomPayloadEvent;

public class CasesViewPacket {
    private final String text;
    
    public CasesViewPacket(String text) {
        this.text = text;
    }
    
    public static void encode(CasesViewPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.text);
    }
    
    public static CasesViewPacket decode(FriendlyByteBuf buf) {
        return new CasesViewPacket(buf.readUtf());
    }
    
    public static void handle(CasesViewPacket msg, CustomPayloadEvent.Context ctx) {
        ctx.enqueueWork(() -> handlePacket(msg));
        ctx.setPacketHandled(true);
    }
    
    @OnlyIn(Dist.CLIENT)
    private static void handlePacket(CasesViewPacket message) {
        if (Recieve.CURRENT_CASE_ITEMS_LIST.isEmpty()) {
            Recieve.CURRENT_CASE_ITEMS_LIST = message.text;
        } else {
            Recieve.CURRENT_CASE_ITEMS_LIST = Recieve.CURRENT_CASE_ITEMS_LIST + "," + message.text;
        }
    }
}
