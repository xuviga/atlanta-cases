package ru.will0376.cases.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.network.CustomPayloadEvent;

public class CasesListPacket {
    private final String text;
    
    public CasesListPacket(String text) {
        this.text = text;
    }
    
    public static void encode(CasesListPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.text);
    }
    
    public static CasesListPacket decode(FriendlyByteBuf buf) {
        return new CasesListPacket(buf.readUtf());
    }
    
    public static void handle(CasesListPacket msg, CustomPayloadEvent.Context ctx) {
        ctx.enqueueWork(() -> handlePacket(msg));
        ctx.setPacketHandled(true);
    }
    
    @OnlyIn(Dist.CLIENT)
    private static void handlePacket(CasesListPacket message) {
        if (Recieve.CASES_LIST.isEmpty()) {
            Recieve.CASES_LIST = message.text;
        } else {
            Recieve.CASES_LIST = Recieve.CASES_LIST + "," + message.text;
        }
    }
}
