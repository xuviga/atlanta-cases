package ru.will0376.cases.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import ru.will0376.cases.ColorHelper;
import ru.will0376.cases.Strings;
import ru.will0376.cases.network.PacketsDecoder;
import ru.will0376.cases.network.Recieve;
import ru.will0376.cases.pojo.CaseItem;

import java.awt.*;
import java.util.List;
import java.util.Random;

@OnlyIn(Dist.CLIENT)
public class GuiCaseView extends MPGui {
    float rollMove = 0.0F;
    int counter = 0;
    float gridAnim = 0.0F;
    float animation = 0.0F;
    private final String caseName;
    private boolean isWon = false;
    private List<CaseItem> ROLLING_ITEMS = null;
    private boolean isCaseLoading = false;
    private float caseLoadingRotation = 160.0F;
    private float littleWaiting = 0.0F;
    private float slow = randFloat(9.38F, 9.42F);
    private int randStop = 0;
    private int current = 0;
    private int lastInt = 0;
    private int itemsCount;
    private ItemStack itemStack;
    private int quality;

    public GuiCaseView(String caseName) {
        this.caseName = caseName;
    }

    public static float randFloat(float min, float max) {
        return min + new Random().nextFloat() * (max - min);
    }

    public static int randInt(int min, int max) {
        return new Random().nextInt(max - min + 1) + min;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderBackground(graphics, mouseX, mouseY, partialTick);
        
        int guiX = this.width / 2 - 127;
        int guiY = this.height / 2 - 113;
        
        ResourceLocation mainTexture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexturecw.png");
        graphics.blit(mainTexture, guiX, guiY, 0, 0, 256, 72);
        graphics.blit(mainTexture, guiX, guiY, 0, 0, 256, 255);
        
        this.drawScaledString(Strings.itemsCanDrop, guiX + 12, guiY + 63, 0.85F, MPGui.TextPosition.LEFT);
        
        ResourceLocation buttonTexture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexturel.png");
        
        if (!Recieve.isRolling) {
            if (!this.isCaseLoading) {
                boolean hover = this.isHover(guiX + 65, guiY + 39, 125, 14);
                graphics.blit(buttonTexture, guiX + 65, guiY + 39, 0, hover ? 228 : 214, 125, 14);
                
                if (this.isClicked(guiX + 65, guiY + 39, 125, 14)) {
                    this.isCaseLoading = true;
                    minecraft.player.connection.sendCommand("jcases roll " + this.caseName);
                    this.randStop = randInt(12, 21);
                    super.isClicked = false;
                }
                
                this.draw3DCase(guiX + 101, guiY + 13, "case" + this.caseName, 160.0F);
                this.drawScaledString(Strings.openPrice(), guiX + 128, guiY + 42, 0.92F, MPGui.TextPosition.CENTER);
            } else {
                this.draw3DCase(guiX + 101, guiY + 13, "case" + this.caseName, this.caseLoadingRotation);
                this.caseLoadingRotation += super.delta * 2.0F;
                graphics.blit(buttonTexture, guiX + 65, guiY + 39, 0, 242, 125, 14);
                this.drawScaledString(Strings.opening, guiX + 81, guiY + 42, 0.92F, MPGui.TextPosition.LEFT);
            }
        } else {
            if (this.ROLLING_ITEMS == null) {
                this.ROLLING_ITEMS = PacketsDecoder.getRandomItemsForRoll();
            }
            
            graphics.blit(buttonTexture, guiX + 65, guiY + 39, 0, 242, 125, 14);
            this.drawScaledString(Strings.opening, guiX + 81, guiY + 42, 0.92F, MPGui.TextPosition.LEFT);
            this.drawRollingItems(graphics, guiX, guiY);
        }
        
        this.drawItemsGrid(graphics, mouseX, mouseY, guiX + 8, guiY + 73);
        
        if (this.isWon) {
            this.drawWonScreen(graphics, mouseX, mouseY, partialTick);
        }
    }

    @Override
    public void removed() {
        Recieve.isRolling = false;
    }

    private void drawRollingItems(GuiGraphics graphics, int guiX, int guiY) {
        if (ROLLING_ITEMS == null) return;
        
        for (int i = 0; i < this.ROLLING_ITEMS.size(); ++i) {
            CaseItem caseItem = this.ROLLING_ITEMS.get(i);
            int itemX = (int)(guiX + this.rollMove + 66.0F + 40.0F * i);
            int itemY = guiY + 8;
            
            if (itemX > guiX + 66 && itemX < guiX + 189) {
                // Draw item slot
                ResourceLocation slotTexture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexturel.png");
                graphics.blit(slotTexture, itemX, itemY, 127, 0, 38, 28);
                
                // Draw item
                ItemStack is = caseItem.getItemStack();
                this.draw3DGuiItem(is, itemX + 11, itemY + 4, 30.0F);
            }
        }
        
        if (this.rollMove >= (float) (-((this.ROLLING_ITEMS.size() - 4) * 40) + this.randStop)) {
            this.rollMove -= super.delta * this.slow;
            if (this.slow >= 0.05F) {
                this.slow -= super.delta / 50.0F;
            }
        } else if (this.littleWaiting < 6.0F) {
            this.littleWaiting += super.delta * this.slow;
        } else {
            if (ROLLING_ITEMS.size() > 57) {
                this.itemStack = this.ROLLING_ITEMS.get(57).getItemStack().copy();
                this.itemsCount = this.itemStack.getCount();
                this.quality = this.ROLLING_ITEMS.get(57).getRarity();
                this.isWon = true;
            }
        }
    }

    private void drawItemsGrid(GuiGraphics graphics, int mouseX, int mouseY, int x, int y) {
        List<CaseItem> items = PacketsDecoder.getCaseItemsList();
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexturel.png");
        
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 5; ++j) {
                if (this.counter < (int) this.gridAnim && this.counter < items.size()) {
                    int itemX = x + 3 + 47 * j;
                    int itemY = y + 2 + 48 * i;
                    
                    graphics.blit(texture, itemX, itemY, 82, 0, 45, 45);
                    
                    CaseItem caseItem = items.get(this.counter);
                    ItemStack is = caseItem.getItemStack();
                    
                    this.draw3DGuiItem(is, itemX + 14, itemY + 14, 38.0F);
                    
                    String name = is.getHoverName().getString();
                    if (caseItem.getRarity() == 5) {
                        name = "✦ " + name + " ✦";
                    }
                    
                    if (name.length() > 14) {
                        this.drawScaledString(name.substring(0, 13) + "...", itemX + 2, itemY + 36, 0.5F, MPGui.TextPosition.LEFT);
                    } else {
                        this.drawScaledString(name, itemX + 2, itemY + 36, 0.5F, MPGui.TextPosition.LEFT);
                    }
                    
                    ++this.counter;
                }
            }
        }
        
        if (this.gridAnim < items.size()) {
            this.gridAnim += super.delta / 2.0F;
        }
        
        if (this.gridAnim > items.size()) {
            this.gridAnim = items.size();
        }
        
        this.counter = 0;
    }

    private void drawWonScreen(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        int panX = 205;
        int panY = 105;
        int guiX = this.width / 2 - panX / 2;
        int guiY = this.height / 2 - panY / 2;
        
        ResourceLocation texture = ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/opctexture.png");
        graphics.blit(texture, guiX - 7, guiY - 16, 0, 0, 219, 146);
        
        graphics.drawCenteredString(minecraft.font, itemStack.getHoverName(), this.width / 2, guiY - 12, 0xFFFFFF);
        
        boolean hover = this.isHover(guiX + 60, guiY + 108, 85, 17);
        graphics.blit(texture, guiX + 60, guiY + 108, 0, hover ? 164 : 146, 85, 17);
        
        if (this.isClicked(guiX + 60, guiY + 108, 85, 17)) {
            minecraft.setScreen(null);
            this.isWon = false;
            super.isClicked = false;
        }
        
        this.drawScaledString(Strings.continueOK, guiX + 102, guiY + 113, 0.76F, MPGui.TextPosition.CENTER);
        
        // Draw 3D animated item
        float animationAngle = this.animation;
        ru.will0376.cases.client.RenderHelper.render3DItem(
            graphics, itemStack, 
            this.width / 2, this.height / 2 - 20,
            2.5F,  // Larger scale
            8.0F,  // Slight tilt
            animationAngle + 90.0F,  // Rotation
            180.0F  // Flip
        );
        
        // Draw item count
        if (itemsCount > 1) {
            graphics.drawString(minecraft.font, "x" + itemsCount, 
                this.width / 2 + 20, this.height / 2 + 10, 0xFFFFFF);
        }
        
        // Update animation
        if (this.animation >= 360.0F) {
            this.animation = 0.0F;
        } else {
            this.animation += delta;
        }
    }
}
