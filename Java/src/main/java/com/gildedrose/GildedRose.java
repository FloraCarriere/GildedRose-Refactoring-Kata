package com.gildedrose;

import com.gildedrose.updaters.ItemUpdater;
import com.gildedrose.updaters.ItemUpdaterMapper;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        ItemUpdaterMapper itemUpdaterMapper = new ItemUpdaterMapper();
        for (Item item : items) {
            ItemUpdater updater = itemUpdaterMapper.findUpdater(item);
            updater.updateQuality(item);
        }
    }
}
