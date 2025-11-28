package ru.will0376.cases.gui;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import ru.will0376.cases.Rolling;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class MPGui extends Screen {
    private static Map<String, ResourceLocation> images = new HashMap<>();
    protected boolean isClicked = false;
    float delta = 0.0F;
    long lastTime = System.nanoTime();
    private int MX = 0;
    private int MY = 0;
    protected GuiGraphics guiGraphics;

    protected MPGui() {
        super(Component.empty());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.guiGraphics = graphics;
        this.MX = mouseX;
        this.MY = mouseY;
        
        double ns = 1.6666666666666666E7D;
        long now = System.nanoTime();
        this.delta = (float) ((double) (now - this.lastTime) / ns);
        this.lastTime = now;
        
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    protected void drawScaledString(String text, float x, float y, float scale, TextPosition textPosition) {
        if (guiGraphics == null) return;
        
        // Modern rendering uses GuiGraphics which handles transformations differently
        // This is a simplified version
        int posX = (int) x;
        int posY = (int) y;
        
        if (textPosition == TextPosition.CENTER) {
            posX -= minecraft.font.width(text) / 2;
        } else if (textPosition == TextPosition.RIGHT) {
            posX -= minecraft.font.width(text);
        }
        
        guiGraphics.drawString(minecraft.font, text, posX, posY, 0xFFFFFF);
    }

    public boolean isHover(int xx, int yy, int xx1, int yy1) {
        return MX >= xx && MX < xx1 + xx && MY >= yy && MY < yy1 + yy;
    }

    public boolean isClicked(int xx, int yy, int xx1, int yy1) {
        return MX >= xx && MX < xx1 + xx && MY >= yy && MY < yy1 + yy && this.isClicked;
    }

    protected void draw3DCase(int x, int y, String textureName, float rotation) {
        // Use the modern rendering helper
        ResourceLocation texture = getCaseTexture(textureName);
        if (texture != null && guiGraphics != null) {
            ru.will0376.cases.client.RenderHelper.renderCaseModel(
                guiGraphics, x, y, rotation, texture);
        }
    }
    
    private ResourceLocation getCaseTexture(String textureName) {
        // For now, use a default texture. In production, this would load from URL or cache
        return ResourceLocation.fromNamespaceAndPath("cases", "textures/gui/caseshoptexture.png");
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        this.isClicked = true;
        new Thread(() -> {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            this.isClicked = false;
        }).start();
        return super.mouseClicked(mouseX, mouseY, button);
    }

    protected void draw3DGuiItem(ItemStack itemStack, float x, float y, float scale) {
        if (guiGraphics == null || itemStack.isEmpty()) return;
        
        // Use 3D rendering with rotation for better visual effect
        ru.will0376.cases.client.RenderHelper.render3DItem(
            guiGraphics, itemStack, (int)x, (int)y, scale,
            -11.0F,  // Slight tilt down
            160.0F,  // Rotation around Y axis
            180.0F   // Flip upside down then back
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    protected void playSound(String name) {
        if (minecraft != null && minecraft.player != null && Rolling.ROLLING_SOUND != null) {
            minecraft.player.playSound(Rolling.ROLLING_SOUND, 1.0F, 1.0F);
        }
    }

    public void addTex(String name, String imageUrl) {
        // In modern Minecraft, dynamic texture loading works differently
        // This is a placeholder - would need proper implementation
        try {
            // Load texture asynchronously
            new Thread(() -> {
                try {
                    ImageIO.read(new URL(imageUrl));
                    // Store reference
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    enum TextPosition {
        LEFT,
        CENTER,
        RIGHT
    }
}
