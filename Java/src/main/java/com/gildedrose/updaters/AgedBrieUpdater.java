package com.gildedrose.updaters;

import com.gildedrose.Item;

public class AgedBrieUpdater implements ItemUpdater {
    @Override
    public void updateQuality(Item item) {
        if(item.quality < 50) {
            item.quality ++;
            if(item.sellIn <= 0) {
                item.quality ++;
            }
        }
        item.sellIn --;
    }
}
