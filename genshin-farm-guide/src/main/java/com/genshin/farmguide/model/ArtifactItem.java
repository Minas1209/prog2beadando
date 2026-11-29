package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;

public class ArtifactItem extends Item {
    private final String setName;
    private final String note;

    public ArtifactItem(String setName, int rarity, String note) {
        super(setName, rarity);
        if (setName == null || setName.isBlank()) {
            throw new InvalidFarmingDataException("Az artifact szett neve nem lehet üres.");
        }
        this.setName = setName.trim();
        this.note = (note == null || note.isBlank()) ? "4-piece set" : note.trim();
    }

    public String getSetName() {
        return setName;
    }

    public String getNote() {
        return note;
    }

    @Override
    public String getCategoryLabel() {
        return "Artifact Set (" + note + ")";
    }

    @Override
    public String getStorageCode() {
        return "ARTIFACT:" + setName + "|" + note;
    }
}
