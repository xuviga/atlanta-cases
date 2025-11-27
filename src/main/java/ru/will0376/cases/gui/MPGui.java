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
import ru.will0376.cases.model.ModelItemCase;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

@OnlyIn(Dist.CLIENT)
public class MPGui extends Screen {
    private static Map<String, ResourceLocation> images = new HashMap<>();
    protected boolean isClicked = false;
    ModelItemCase modelItemCase = new ModelItemCase();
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

    protected void draw3DCase(int x, int y, String texture, float rotation) {
        // Simplified 3D rendering - would need proper model rendering for full functionality
        // This is a placeholder that will work for compilation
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
        if (guiGraphics == null) return;
        // Simplified item rendering
        guiGraphics.renderItem(itemStack, (int)x, (int)y);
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
