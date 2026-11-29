package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;
import java.util.Objects;

public abstract class Item {
    private final String name;
    private final int rarity;

    protected Item(String name, int rarity) {
        if (name == null || name.isBlank()) {
            throw new InvalidFarmingDataException("Az item neve nem lehet üres.");
        }
        if (rarity < 1 || rarity > 5) {
            throw new InvalidFarmingDataException("Az item ritkasága 1 és 5 között kell legyen: " + rarity);
        }
        this.name = name.trim();
        this.rarity = rarity;
    }

    public String getName() {
        return name;
    }

    public int getRarity() {
        return rarity;
    }

    public abstract String getCategoryLabel();

    public abstract String getStorageCode();

    public String formatDisplay() {
        return "[" + getCategoryLabel() + "] " + name + " (" + rarity + "★)";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item item)) return false;
        return Objects.equals(name.toLowerCase(), item.name.toLowerCase())
                && Objects.equals(getClass(), item.getClass());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), getClass());
    }
}
