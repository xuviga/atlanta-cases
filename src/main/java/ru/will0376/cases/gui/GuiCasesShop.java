package ru.will0376.cases.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import ru.will0376.cases.Strings;
import ru.will0376.cases.network.PacketsDecoder;
import ru.will0376.cases.pojo.Case;

import java.util.List;

@OnlyIn(Dist.CLIENT)
public class GuiCasesShop extends MPGui {
    int move = 0;
    int maxMove = 0;

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderBackground(graphics, mouseX, mouseY, partialTick);
        
        int guiX = this.width / 2 - 127;
        int guiY = this.height / 2 - 113;
        
        // Draw main GUI texture
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexture.png");
        graphics.blit(texture, guiX, guiY, 0, 0, 256, 255);
        
        List<Case> cases = PacketsDecoder.getCases();
        int itemsCount = cases.size();
        byte colsCount = 3;
        int rowsCount = (int) Math.ceil((float) itemsCount / (float) colsCount);
        
        this.maxMove = rowsCount * 80 - 208;
        if (this.move >= 0) {
            this.move = 0;
        }
        
        if (rowsCount > 3) {
            if (this.move <= -this.maxMove) {
                this.move = -this.maxMove;
            }
        } else {
            this.move = 0;
        }
        
        int counter = 0;
        
        for (int row = 0; row < rowsCount; ++row) {
            for (int col = 0; col < colsCount; ++col) {
                if (counter < itemsCount) {
                    int x = guiX + 10 + col * 78;
                    int y = guiY + 10 + 80 * row + this.move;
                    
                    // Draw case slot
                    ResourceLocation slotTexture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexturel.png");
                    graphics.blit(slotTexture, x, y, 0, 0, 76, 78);
                    
                    // Draw view button
                    boolean hover = this.isHover(x + 1, y + 63, 74, 14);
                    graphics.blit(slotTexture, x + 1, y + 63, 0, hover ? 92 : 78, 74, 14);
                    
                    if (this.isClicked(x + 1, y + 63, 74, 14)) {
                        Case currentCase = cases.get(counter);
                        minecraft.player.connection.sendCommand("jcases view " + currentCase.getName());
                        super.isClicked = false;
                    }
                    
                    Case currentCase = cases.get(counter);
                    this.drawScaledString(currentCase.getName(), x + 2, y + 4, 0.85F, MPGui.TextPosition.LEFT);
                    this.drawScaledString(Strings.available + currentCase.getAvailable(), x + 2, y + 53, 0.85F, MPGui.TextPosition.LEFT);
                    this.drawScaledString(Strings.view, x + 37, y + 66, 0.8F, MPGui.TextPosition.CENTER);
                    
                    // Draw 3D case model (simplified)
                    this.draw3DCase(x + 11, y + 22, "case" + currentCase.getName(), 160.0F);
                    
                    ++counter;
                }
            }
        }
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double scrollX, double scrollY) {
        this.move += (int)(scrollY * 4);
        return super.mouseScrolled(mouseX, mouseY, scrollX, scrollY);
    }

    @Override
    public void init() {
        for (Case aCase : PacketsDecoder.getCases()) {
            String id = "case" + aCase.getName();
            String texture = aCase.getTexture();
            this.addTex(id, texture);
        }
    }
}
