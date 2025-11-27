# Minecraft Cases Mod - Port to 1.21.1 Forge

## Summary
Successfully ported the Cases mod from Minecraft 1.12.2 to Minecraft 1.21.1 Forge. The mod compiles successfully and is ready for testing.

## Major Changes Made

### 1. Build System
- **Updated Gradle**: From Gradle 4.9 to Gradle 8.8
- **Updated ForgeGradle**: From ForgeGradle 2.x to ForgeGradle 6.x
- **Updated Java**: From Java 8 to Java 21
- **Updated Forge**: From 1.12.2-14.23.5.2847 to 1.21.1-52.0.28
- **Created settings.gradle**: Added proper plugin management for ForgeGradle

### 2. Mod Configuration
- **Removed**: `mcmod.info`
- **Created**: `META-INF/mods.toml` (new mod metadata format)
- **Updated**: `gradle.properties` with new version information

### 3. Core Mod Class (Cases.java)
- **Removed**: Old `@Mod.EventHandler` annotations
- **Added**: Modern event bus system with `IEventBus`
- **Updated**: Network registration using new `ChannelBuilder` API
- **Added**: Proper client and common setup methods
- **Removed**: Cutter dependency (replaced with vanilla Forge APIs)

### 4. Networking System
- **Removed**: `SimpleNetworkWrapper` (deprecated)
- **Added**: Modern `SimpleChannel` with `ChannelBuilder`
- **Updated**: Packet handlers to use `CustomPayloadEvent.Context`
- **Changed**: Packet registration from `registerMessage()` to `messageBuilder()` pattern
- **Updated**: All 3 packet classes: `CasesMainPacket`, `CasesListPacket`, `CasesViewPacket`

### 5. Commands System
- **Removed**: `CommandBase` (removed in modern Minecraft)
- **Created**: `CasesCommand.java` using Brigadier command system
- **Added**: Command suggestions and tab completion
- **Updated**: Permissions system to use modern permission levels
- **Changed**: All command logic to use `CommandContext` and `CommandSourceStack`

### 6. Event System
- **Updated**: `Events.java` to use `@Mod.EventBusSubscriber`
- **Changed**: Key input handling to use modern input events
- **Updated**: Sound registration to use `RegisterEvent`
- **Added**: Proper mod and forge event bus separation

### 7. Server-Side Classes
- **Updated**: `JCases.java` - Removed Cutter annotations, updated file I/O
- **Updated**: `JCase.java` - Removed Guava dependencies where possible
- **Updated**: `JCaseItem.java` - Updated item registry access, removed metadata
- **Updated**: `ItemStackBuilder.java` - Complete rewrite for modern component system
- **Updated**: JSON adapters - Updated for new item system

### 8. GUI System
- **Major Rewrite**: All GUI classes updated for modern rendering
- **Changed**: `GuiScreen` → `Screen`
- **Changed**: Rendering system to use `GuiGraphics`
- **Updated**: Mouse and keyboard input handling
- **Simplified**: Model rendering (placeholder implementation)
- **Updated**: `GuiCasesShop`, `GuiCaseView`, `GuiCaseWon` classes

### 9. Model System
- **Simplified**: `ModelItemCase` and `ModelGuiCase`
- **Note**: Custom models now use JSON format - old code is placeholder
- **Requires**: Future implementation of proper modern model rendering

### 10. Client-Side Setup
- **Created**: `ClientSetup.java` for client-only initialization
- **Updated**: Key binding registration using `KeyMapping`
- **Changed**: LWJGL2 key codes to GLFW key codes

### 11. Sound System
- **Updated**: Sound registration to use `RegisterEvent`
- **Changed**: `SoundEvent` creation to use `createVariableRangeEvent()`
- **Simplified**: `Rolling.java` sound holder class

### 12. Item System
- **Removed**: Item metadata/damage values (no longer exist)
- **Updated**: Item stack creation to use component system
- **Changed**: Enchantment system to use `DataComponents`
- **Updated**: Item registry access to use `BuiltInRegistries`

## Files Created
- `src/main/resources/META-INF/mods.toml`
- `src/main/java/ru/will0376/cases/ClientSetup.java`
- `src/main/java/ru/will0376/cases/server/CasesCommand.java`
- `settings.gradle`
- `PORT_SUMMARY.md` (this file)

## Files Deleted
- `src/main/resources/mcmod.info`
- `src/main/java/ru/will0376/cases/server/Comma.java` (replaced by CasesCommand)

## Files Significantly Modified
- `build.gradle` - Complete rewrite
- `gradle.properties` - Updated versions
- `Cases.java` - Major refactoring
- `Events.java` - Rewritten for modern event system
- All networking classes - New packet system
- All GUI classes - Modern rendering
- All server classes - Updated APIs
- Model classes - Simplified (need proper implementation)

## Known Limitations & TODO

### 1. 3D Model Rendering
The custom 3D models (`ModelItemCase`, `ModelGuiCase`) are currently placeholders. Modern Minecraft uses:
- JSON model format
- Different rendering pipeline
- Entity rendering system changes

**Action Required**: Implement proper model rendering or convert models to JSON format.

### 2. Dynamic Texture Loading
The `MPGui.addTex()` method for loading textures from URLs needs proper implementation for modern texture management.

### 3. Item Metadata
Item metadata no longer exists. All item variants are now separate items. The config format may need updating to use item IDs instead of id:meta format.

### 4. OpenGL Rendering
Some direct OpenGL calls may not work properly. Consider using:
- `GuiGraphics` methods
- Modern rendering utilities
- `RenderSystem` for OpenGL state management

### 5. Testing Required
- Test all commands
- Test GUI rendering
- Test network packet handling
- Test case rolling mechanics
- Test configuration loading
- Verify sound playback
- Test key bindings

### 6. Configuration Format
Consider updating the JSON configuration format to:
- Remove "meta" field (no longer used)
- Use full item resource locations
- Update enchantment format to use resource locations

## Build Output
The mod successfully compiles to: `build/libs/cases-3.0.0-1.21.1.jar`

## Next Steps
1. Test the mod in a Minecraft 1.21.1 client/server
2. Fix any runtime errors
3. Implement proper 3D model rendering
4. Update configuration examples
5. Test all features thoroughly
6. Update documentation for users

## Compatibility Notes
- **Minecraft Version**: 1.21.1
- **Forge Version**: 52.0.28 (or higher in 52.x range)
- **Java Version**: 21 (required)
- **Gradle Version**: 8.8

## Credits
- Original mod by XuViGaN (will0376)
- Ported to 1.21.1 by AI Assistant
