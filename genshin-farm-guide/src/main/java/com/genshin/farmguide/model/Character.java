package com.genshin.farmguide.model;

import com.genshin.farmguide.persistence.InvalidFarmingDataException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Character {
    private final String name;
    private final int rarity;
    private final String element;
    private final String nation;
    private final String signatureWeapon;
    private final List<Item> materials = new ArrayList<>();

    public Character(String name, int rarity, String element, String nation, String signatureWeapon) {
        if (name == null || name.isBlank()) {
            throw new InvalidFarmingDataException("A karakter neve nem lehet üres.");
        }
        if (rarity != 4 && rarity != 5) {
            throw new InvalidFarmingDataException("A karakter ritkasága csak 4 vagy 5 csillag lehet.");
        }
        if (element == null || element.isBlank()) {
            throw new InvalidFarmingDataException("Az element megadása kötelező.");
        }
        if (nation == null || nation.isBlank()) {
            throw new InvalidFarmingDataException("A nation megadása kötelező.");
        }

        this.name = name.trim();
        this.rarity = rarity;
        this.element = element.trim();
        this.nation = nation.trim();

        if (rarity == 5 && signatureWeapon != null && !signatureWeapon.isBlank()) {
            this.signatureWeapon = signatureWeapon.trim();
        } else {
            this.signatureWeapon = null;
        }
    }

    public void addMaterial(Item item) {
        if (item != null && !materials.contains(item)) {
            materials.add(item);
        }
    }

    public String getName() {
        return name;
    }

    public int getRarity() {
        return rarity;
    }

    public String getElement() {
        return element;
    }

    public String getNation() {
        return nation;
    }

    public String getSignatureWeapon() {
        return signatureWeapon;
    }

    public boolean hasSignatureWeapon() {
        return signatureWeapon != null;
    }

    public List<Item> getMaterials() {
        return Collections.unmodifiableList(materials);
    }
}
