package ru.will0376.cases.server.json;

import com.google.gson.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.lang.reflect.Type;

public class MaterialData implements JsonSerializer<ItemStack>, JsonDeserializer<ItemStack> {
    @Override
    public ItemStack deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) 
            throws JsonParseException {
        JsonObject object = json.getAsJsonObject();
        
        Item item = Items.AIR;
        if (object.has("item")) {
            String itemName = object.get("item").getAsString();
            ResourceLocation resourceLocation = ResourceLocation.tryParse(itemName);
            if (resourceLocation != null) {
                item = BuiltInRegistries.ITEM.get(resourceLocation);
            }
        }
        
        // Meta is ignored in modern versions - variants are separate items now
        // int meta = object.has("meta") ? object.get("meta").getAsInt() : 0;
        
        if (item == Items.AIR) {
            System.err.println("Check config! Item not found: " + 
                (object.has("item") ? object.get("item").getAsString() : "unknown"));
        }
        
        return new ItemStack(item, 1);
    }

    @Override
    public JsonElement serialize(ItemStack src, Type typeOfSrc, JsonSerializationContext context) {
        final JsonObject object = new JsonObject();
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(src.getItem());
        object.addProperty("item", itemId.toString());
        object.addProperty("meta", 0); // Keep for backwards compatibility
        return object;
    }
}
