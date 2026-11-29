package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;

public class ElementBasedItem extends Item {
    private final String element;

    public ElementBasedItem(String name, int rarity, String element) {
        super(name, rarity);
        if (element == null || element.isBlank()) {
            throw new InvalidFarmingDataException("Az element nem lehet üres.");
        }
        this.element = element.trim();
    }

    public String getElement() {
        return element;
    }

    @Override
    public String getCategoryLabel() {
        return "Element Gem - " + element;
    }

    @Override
    public String getStorageCode() {
        return "ELEMENT:" + getName();
    }
}
