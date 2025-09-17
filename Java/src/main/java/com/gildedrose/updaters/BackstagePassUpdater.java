package com.gildedrose.updaters;

import com.gildedrose.Item;

public class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void updateQuality(Item item) {
        if(item.sellIn < 0){
            item.quality = 0;
        }else if(item.sellIn <= 5){
            item.quality = item.quality + 3;
        }else if(item.sellIn <= 10){
            item.quality = item.quality + 2;
        }else {
            item.quality ++;
        }
        item.sellIn --;
        if(item.quality > 50){
            item.quality = 50;
        }
    }
}
