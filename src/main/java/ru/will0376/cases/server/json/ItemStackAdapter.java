package ru.will0376.cases.server.json;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import net.minecraft.world.item.ItemStack;
import ru.will0376.cases.server.ItemStackBuilder;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ItemStackAdapter implements JsonSerializer<ItemStack>, JsonDeserializer<ItemStack> {
    @Override
    public ItemStack deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) 
            throws JsonParseException {
        JsonObject object = json.getAsJsonObject();
        ItemStack material = object.has("material") ? 
            context.deserialize(object.get("material"), MaterialData.class) : null;
        
        if (material == null) {
            return ItemStack.EMPTY;
        }
        
        int amount = object.has("amount") ? object.getAsJsonPrimitive("amount").getAsInt() : 1;
        String displayName = object.has("displayName") ? 
            object.getAsJsonPrimitive("displayName").getAsString() : null;
        ArrayList<Enchants> enchants = object.has("enchants") ? 
            new Gson().fromJson(object.get("enchants"), new TypeToken<List<Enchants>>() {}.getType()) : 
            new ArrayList<>();
        ArrayList<String> lore = object.has("lore") ? 
            convert(object.get("lore").getAsJsonArray()) : new ArrayList<>();
        
        if (displayName != null) {
            displayName = displayName.replace('&', '\u00a7');
        }
        
        // Process lore with color codes
        for (int i = 0; i < lore.size(); i++) {
            lore.set(i, lore.get(i).replace('&', '\u00a7'));
        }

        return new ItemStackBuilder(material.getItem())
            .withAmount(amount)
            .withName(displayName)
            .withEnchant(enchants)
            .withLore(lore)
            .build();
    }

    @Override
    public JsonElement serialize(ItemStack itemStack, Type typeOfSrc, JsonSerializationContext context) {
        final JsonObject object = new JsonObject();
        object.add("material", context.serialize(itemStack));
        object.addProperty("amount", itemStack.getCount());
        object.addProperty("displayName", itemStack.getHoverName().getString());
        return object;
    }
    
    private ArrayList<String> convert(JsonArray ja) {
        ArrayList<String> listdata = new ArrayList<>();
        if (ja != null) {
            for (int i = 0; i < ja.size(); i++) {
                listdata.add(ja.get(i).getAsString());
            }
        }
        return listdata;
    }
}
