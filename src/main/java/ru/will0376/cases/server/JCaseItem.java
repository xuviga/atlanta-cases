package ru.will0376.cases.server;

import com.google.gson.annotations.SerializedName;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;

public class JCaseItem {
    @SerializedName("stack")
    private ItemStack itemStack;
    @SerializedName("rarity")
    private int rarity;
    @SerializedName("chance")
    private double chance;

    public int getId() {
        return BuiltInRegistries.ITEM.getId(itemStack.getItem());
    }

    public int getMeta() {
        // Meta/damage doesn't exist in modern versions, return 0
        return 0;
    }

    public int getAmount() {
        return this.itemStack.getCount();
    }

    public String getName() {
        return this.itemStack.getHoverName().getString();
    }

    public int getRarity() {
        return this.rarity;
    }

    public double getChance() {
        return this.chance;
    }

    public ItemStack getItemStack() {
        return this.itemStack.copy();
    }

    public String format() {
        return String.format("%s,%s,%s", this.getId(), this.getMeta(), this.getRarity());
    }

    public String winFormat() {
        return String.format("%s,%s,%s,%s", this.getId(), this.getMeta(), this.getAmount(), this.rarity);
    }
}
