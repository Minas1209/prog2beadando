package com.genshin.farmguide.model;

import java.time.DayOfWeek;
import java.util.Set;

public class WeaponItem extends NationBasedItem {
    public WeaponItem(String name, int rarity, String nation, String domainName, Set<DayOfWeek> farmDays) {
        super(name, rarity, nation, domainName, farmDays);
    }

    @Override
    public String getCategoryLabel() {
        return "Weapon Material - " + getNation() + " (" + getDomainName() + ")";
    }

    @Override
    public String getStorageCode() {
        return "WEAPON:" + getName();
    }
}
