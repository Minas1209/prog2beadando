package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;

public class EnemyDropItem extends Item {
    private final String enemyType;

    public EnemyDropItem(String name, int rarity, String enemyType) {
        super(name, rarity);
        if (enemyType == null || enemyType.isBlank()) {
            throw new InvalidFarmingDataException("Az enemy típus nem lehet üres.");
        }
        this.enemyType = enemyType.trim();
    }

    public String getEnemyType() {
        return enemyType;
    }

    @Override
    public String getCategoryLabel() {
        return "Enemy Drop - " + enemyType;
    }

    @Override
    public String getStorageCode() {
        return "ENEMY:" + getName() + "|" + enemyType;
    }
}
