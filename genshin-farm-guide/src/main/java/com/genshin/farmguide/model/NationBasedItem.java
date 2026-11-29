package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;
import java.time.DayOfWeek;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

public abstract class NationBasedItem extends Item {
    private final String nation;
    private final String domainName;
    private final Set<DayOfWeek> farmDays;

    protected NationBasedItem(String name, int rarity, String nation, String domainName, Set<DayOfWeek> farmDays) {
        super(name, rarity);
        if (nation == null || nation.isBlank()) {
            throw new InvalidFarmingDataException("A nation nem lehet üres.");
        }
        this.nation = nation.trim();
        this.domainName = (domainName == null || domainName.isBlank()) ? "Domain" : domainName.trim();
        this.farmDays = (farmDays == null || farmDays.isEmpty())
                ? EnumSet.allOf(DayOfWeek.class)
                : EnumSet.copyOf(farmDays);
    }

    public String getNation() {
        return nation;
    }

    public String getDomainName() {
        return domainName;
    }

    public Set<DayOfWeek> getFarmDays() {
        return Collections.unmodifiableSet(farmDays);
    }

    public boolean isAvailableOn(DayOfWeek day) {
        return day == DayOfWeek.SUNDAY || farmDays.contains(day);
    }
}
