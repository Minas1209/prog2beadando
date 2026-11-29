package com.genshin.farmguide.model;

public class WeeklyBossItem extends BossItem {
    public WeeklyBossItem(String name, int rarity, String bossName) {
        super(name, rarity, bossName);
    }

    @Override
    public String getCategoryLabel() {
        return "Weekly Boss - " + getBossName();
    }

    @Override
    public String getStorageCode() {
        return "BOSS_WEEKLY:" + getName() + "|" + getBossName();
    }
}
