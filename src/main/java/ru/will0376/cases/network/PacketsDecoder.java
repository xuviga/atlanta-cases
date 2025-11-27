package ru.will0376.cases.network;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import ru.will0376.cases.pojo.Case;
import ru.will0376.cases.pojo.CaseItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PacketsDecoder {
    public static List<Case> getCases() {
        ArrayList<Case> cases = new ArrayList<>();
        String[] decode = Recieve.CASES_LIST.split(",");

        for (int i = 0; i < decode.length / 3; ++i) {
            String name = decode[i * 3];
            int price = Integer.parseInt(decode[i * 3 + 1]);
            String texture = decode[i * 3 + 2];
            cases.add(new Case(name, price, texture));
        }

        return cases;
    }

    public static List<CaseItem> getCaseItemsList() {
        ArrayList<CaseItem> items = new ArrayList<>();
        String[] decode = Recieve.CURRENT_CASE_ITEMS_LIST.split(",");

        for (int i = 0; i < decode.length / 3; ++i) {
            int id = Integer.parseInt(decode[i * 3]);
            // meta is ignored in modern versions
            int meta = Integer.parseInt(decode[i * 3 + 1]);
            int rarity = Integer.parseInt(decode[i * 3 + 2]);
            Item item = BuiltInRegistries.ITEM.byId(id);
            ItemStack is = new ItemStack(item);
            items.add(new CaseItem(is, rarity));
        }

        return items;
    }

    public static List<CaseItem> getRandomItemsForRoll() {
        ArrayList<CaseItem> itemsFin = new ArrayList<>();
        ArrayList<CaseItem> items1 = new ArrayList<>();
        ArrayList<CaseItem> items2 = new ArrayList<>();
        ArrayList<CaseItem> items3 = new ArrayList<>();
        ArrayList<CaseItem> items4 = new ArrayList<>();
        ArrayList<CaseItem> items5 = new ArrayList<>();

        for (CaseItem caseItem : getCaseItemsList()) {
            switch (caseItem.getRarity()) {
                case 1 -> items1.add(caseItem);
                case 2 -> items2.add(caseItem);
                case 3 -> items3.add(caseItem);
                case 4 -> items4.add(caseItem);
                case 5 -> items5.add(caseItem);
            }
        }

        for (int i = 0; i < 47; ++i) {
            if (!items1.isEmpty()) {
                itemsFin.add(items1.get(randInt(0, items1.size() - 1)));
            }
        }

        for (int i = 0; i < 7; ++i) {
            if (!items2.isEmpty()) {
                itemsFin.add(items2.get(randInt(0, items2.size() - 1)));
            }
        }

        for (int i = 0; i < 3; ++i) {
            if (!items3.isEmpty()) {
                itemsFin.add(items3.get(randInt(0, items3.size() - 1)));
            }
        }

        for (int i = 0; i < 1; ++i) {
            if (!items4.isEmpty()) {
                itemsFin.add(items4.get(randInt(0, items4.size() - 1)));
            }
        }

        for (int i = 0; i < 1; ++i) {
            if (!items5.isEmpty()) {
                itemsFin.add(items5.get(randInt(0, items5.size() - 1)));
            }
        }

        Collections.shuffle(itemsFin);
        String[] wonData = Recieve.WON_ITEM.split(",");
        Item item = BuiltInRegistries.ITEM.byId(Integer.parseInt(wonData[0]));
        ItemStack is = new ItemStack(item, Integer.parseInt(wonData[2]));
        itemsFin.add(57, new CaseItem(is, Integer.parseInt(wonData[3])));
        return itemsFin;
    }

    public static int randInt(int min, int max) {
        return new Random().nextInt(max - min + 1) + min;
    }

    public static float randFloat(float min, float max) {
        return min + new Random().nextFloat() * (max - min);
    }
}
