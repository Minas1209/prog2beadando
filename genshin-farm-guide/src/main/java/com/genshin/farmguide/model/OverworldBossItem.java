package com.genshin.farmguide.model;

public class OverworldBossItem extends BossItem {
    public OverworldBossItem(String name, int rarity, String bossName) {
        super(name, rarity, bossName);
    }

    @Override
    public String getCategoryLabel() {
        return "Overworld Boss - " + getBossName();
    }

    @Override
    public String getStorageCode() {
        return "BOSS_OVERWORLD:" + getName() + "|" + getBossName();
    }
}
