package ru.will0376.cases.server;

import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.core.Holder;
import ru.will0376.cases.server.json.Enchants;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemStackBuilder {
    private final Item item;
    private int amount;
    private String displayName;
    private ArrayList<String> lore = new ArrayList<>();
    private Map<Holder<Enchantment>, Integer> enchants = new HashMap<>();

    public ItemStackBuilder(Item item) {
        this.amount = 1;
        this.item = item;
    }

    public ItemStackBuilder(ItemStack stack) {
        this(stack.getItem());
        this.amount = stack.getCount();
    }

    public ItemStackBuilder withAmount(int amount) {
        this.amount = amount;
        return this;
    }

    public ItemStackBuilder withLore(String... lore) {
        this.lore = new ArrayList<>(List.of(lore));
        return this;
    }

    public ItemStackBuilder withLore(ArrayList<String> lore) {
        this.lore = lore;
        return this;
    }

    public ItemStackBuilder withEnchant(Holder<Enchantment> enchant, int level) {
        if (this.enchants == null) {
            this.enchants = new HashMap<>();
        }
        this.enchants.put(enchant, level);
        return this;
    }

    public ItemStackBuilder withEnchants(Map<Holder<Enchantment>, Integer> enchants) {
        this.enchants = enchants;
        return this;
    }

    public ItemStackBuilder withEnchant(ArrayList<Enchants> enchants) {
        if (enchants != null && !enchants.isEmpty()) {
            // Note: Enchantments by ID are deprecated in modern versions
            // This would need a proper enchantment registry lookup
            // For now, we'll skip this or handle it differently
        }
        return this;
    }

    public ItemStackBuilder withName(String displayName) {
        this.displayName = displayName;
        return this;
    }

    public ItemStack build() {
        ItemStack itemStack = new ItemStack(item, amount);

        // Add enchantments
        if (enchants != null && !enchants.isEmpty()) {
            ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
            enchants.forEach(mutable::set);
            itemStack.set(DataComponents.ENCHANTMENTS, mutable.toImmutable());
        }

        // Add custom name
        if (displayName != null) {
            itemStack.set(DataComponents.CUSTOM_NAME, Component.literal(displayName));
        }

        // Add lore
        if (lore != null && !lore.isEmpty()) {
            List<Component> loreComponents = new ArrayList<>();
            for (String line : lore) {
                loreComponents.add(Component.literal(line));
            }
            itemStack.set(DataComponents.LORE, new ItemLore(loreComponents));
        }

        return itemStack;
    }
}
