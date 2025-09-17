package com.gildedrose.updaters;

import com.gildedrose.Item;

import java.util.HashMap;
import java.util.Map;

public class ItemUpdaterMapper {

    Map<String, ItemUpdater> updaterMap = new HashMap<>();

    public ItemUpdaterMapper() {
        updaterMap.put("Aged Brie", new AgedBrieUpdater());
        updaterMap.put("Backstage passes to a TAFKAL80ETC concert", new BackstagePassUpdater());
        updaterMap.put("Sulfuras, Hand of Ragnaros", new SulfurasUpdater());
        updaterMap.put("Conjured Mana Cake", new ConjuredItemUpdater());
    }

    public ItemUpdater findUpdater(Item item) {
        if (updaterMap.containsKey(item.name)) {
            return updaterMap.get(item.name);
        } else {
            return new DefaultItemUpdater();
        }
    }
}
