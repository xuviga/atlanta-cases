package ru.will0376.cases.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.event.network.CustomPayloadEvent;
import ru.will0376.cases.gui.GuiCaseView;
import ru.will0376.cases.gui.GuiCasesShop;

public class CasesMainPacket {
    private final String text;
    
    public CasesMainPacket(String text) {
        this.text = text;
    }
    
    public static void encode(CasesMainPacket msg, FriendlyByteBuf buf) {
        buf.writeUtf(msg.text);
    }
    
    public static CasesMainPacket decode(FriendlyByteBuf buf) {
        return new CasesMainPacket(buf.readUtf());
    }
    
    public static void handle(CasesMainPacket msg, CustomPayloadEvent.Context ctx) {
        ctx.enqueueWork(() -> handlePacket(msg));
        ctx.setPacketHandled(true);
    }
    
    @OnlyIn(Dist.CLIENT)
    private static void handlePacket(CasesMainPacket message) {
        if (message.text.equals("Clear")) {
            Recieve.CASES_LIST = "";
            Recieve.CURRENT_CASE_ITEMS_LIST = "";
            Recieve.WON_ITEM = "";
        }
        
        if (message.text.equals("ClearLast")) {
            Recieve.CURRENT_CASE_ITEMS_LIST = "";
        }
        
        if (message.text.equals("Open")) {
            Minecraft.getInstance().execute(() -> 
                Minecraft.getInstance().setScreen(new GuiCasesShop()));
        }
        
        String[] args = message.text.split(",");
        if (args[0].equals("View")) {
            Minecraft.getInstance().execute(() -> 
                Minecraft.getInstance().setScreen(new GuiCaseView(args[1])));
        }
        
        if (args[0].equals("SetWon")) {
            Recieve.WON_ITEM = args[1] + "," + args[2] + "," + args[3] + "," + args[4];
        }
        
        if (message.text.equals("RollCase")) {
            Recieve.isRolling = true;
        }
        
        if (message.text.equals("CloseGui")) {
            Minecraft.getInstance().execute(() -> 
                Minecraft.getInstance().setScreen(null));
        }
    }
}
