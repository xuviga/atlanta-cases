package ru.will0376.cases.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import ru.will0376.cases.model.ModelGuiCase;

@OnlyIn(Dist.CLIENT)
public class GuiCaseWon extends MPGui {
    float animation = 0.0F;
    float mainAnimation = 25.0F;
    ModelGuiCase model = new ModelGuiCase();
    private int itemsCount;
    private ItemStack itemStack;
    private int quality;

    public GuiCaseWon(ItemStack itemStack, int quality) {
        this.quality = quality;
        this.itemsCount = itemStack.getCount();
        this.itemStack = new ItemStack(itemStack.getItem(), 1);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderBackground(graphics, mouseX, mouseY, partialTick);
        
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
        }
        
        this.drawScaledString("Продолжить", guiX + 102, guiY + 113, 0.76F, MPGui.TextPosition.CENTER);
        
        // Draw item
        graphics.renderItem(itemStack, this.width / 2 - 8, this.height / 2 - 8);
        if (itemsCount > 1) {
            graphics.renderItemDecorations(minecraft.font, itemStack, this.width / 2 - 8, this.height / 2 - 8);
        }
        
        if (this.animation >= 360.0F) {
            this.animation = 0.0F;
        }
        
        if (this.mainAnimation > 8.0F) {
            this.mainAnimation -= delta / 6.0F;
        } else {
            this.animation += delta;
        }
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
