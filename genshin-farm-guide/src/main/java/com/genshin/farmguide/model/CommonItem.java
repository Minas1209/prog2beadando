package com.genshin.farmguide.model;

public class CommonItem extends Item {
    public CommonItem(String name, int rarity) {
        super(name, rarity);
    }

    @Override
    public String getCategoryLabel() {
        return "Common / Simple List";
    }

    @Override
    public String getStorageCode() {
        return "COMMON:" + getName();
    }
}
