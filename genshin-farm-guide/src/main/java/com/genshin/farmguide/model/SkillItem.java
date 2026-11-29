package com.genshin.farmguide.model;

import java.time.DayOfWeek;
import java.util.Set;

public class SkillItem extends NationBasedItem {
    public SkillItem(String name, int rarity, String nation, String domainName, Set<DayOfWeek> farmDays) {
        super(name, rarity, nation, domainName, farmDays);
    }

    @Override
    public String getCategoryLabel() {
        return "Skill Book - " + getNation() + " (" + getDomainName() + ")";
    }

    @Override
    public String getStorageCode() {
        return "SKILL:" + getName();
    }
}
