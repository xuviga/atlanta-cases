package ru.will0376.cases;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.settings.KeyConflictContext;
import org.lwjgl.glfw.GLFW;

@OnlyIn(Dist.CLIENT)
public class ClientSetup {
    
    public static KeyMapping keyOpenCases;
    
    public static void initKeyBindings() {
        keyOpenCases = new KeyMapping(
            "key.cases.open_menu",
            KeyConflictContext.IN_GAME,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_F8,
            "key.categories.cases"
        );
    }
    
    public static void registerKeyBindings() {
        if (keyOpenCases == null) {
            initKeyBindings();
        }
    }
    
}
