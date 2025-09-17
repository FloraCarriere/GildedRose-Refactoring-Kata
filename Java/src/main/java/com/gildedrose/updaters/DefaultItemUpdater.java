package com.gildedrose.updaters;

import com.gildedrose.Item;

public class DefaultItemUpdater implements ItemUpdater {
    @Override
    public void updateQuality(Item item) {
        if(item.quality > 0) {
            if(item.sellIn > 0) {
                item.quality -= 1;
            }else{
                item.quality -= 2;
            }
        }
        if(item.quality < 0) {
            item.quality = 0;
        }
        item.sellIn--;
    }
}
