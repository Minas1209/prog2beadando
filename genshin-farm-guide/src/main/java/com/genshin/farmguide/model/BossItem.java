package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;

public abstract class BossItem extends Item {
    private final String bossName;

    protected BossItem(String name, int rarity, String bossName) {
        super(name, rarity);
        if (bossName == null || bossName.isBlank()) {
            throw new InvalidFarmingDataException("A boss neve nem lehet üres.");
        }
        this.bossName = bossName.trim();
    }

    public String getBossName() {
        return bossName;
    }
}
