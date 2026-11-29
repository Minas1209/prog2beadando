package com.genshin.farmguide.service;

import com.genshin.farmguide.model.*;
import com.genshin.farmguide.persistence.InvalidFarmingDataException;

public final class ItemFactory {
    private static final FarmingCatalog CATALOG = new FarmingCatalog();

    private ItemFactory() {}

    public static Item fromStorageToken(String token, String element, String nation) {
        if (token == null || !token.contains(":")) {
            throw new InvalidFarmingDataException("Hibás material formátum a fájlban: " + token);
        }
        String[] split = token.split(":", 2);
        String type = split[0].trim().toUpperCase();
        String payload = split[1].trim();

        return switch (type) {
            case "ELEMENT" -> new ElementBasedItem(payload, 5, element);
            case "SKILL" -> CATALOG.getSkillBooksForNation(nation).stream()
                    .filter(s -> s.getName().equalsIgnoreCase(payload))
                    .findFirst()
                    .orElseGet(() -> new SkillItem(payload, 4, nation, "Domain", null));
            case "WEAPON" -> CATALOG.getWeaponMaterialsForNation(nation).stream()
                    .filter(w -> w.getName().equalsIgnoreCase(payload))
                    .findFirst()
                    .orElseGet(() -> new WeaponItem(payload, 5, nation, "Domain", null));
            case "BOSS_OVERWORLD" -> {
                String[] parts = payload.split("\\|", 2);
                String matName = parts[0].trim();
                String bossName = parts.length > 1 ? parts[1].trim() : "Overworld Boss";
                yield new OverworldBossItem(matName, 4, bossName);
            }
            case "BOSS_WEEKLY" -> {
                String[] parts = payload.split("\\|", 2);
                String matName = parts[0].trim();
                String bossName = parts.length > 1 ? parts[1].trim() : "Weekly Boss";
                yield new WeeklyBossItem(matName, 5, bossName);
            }
            case "ENEMY" -> {
                String[] parts = payload.split("\\|", 2);
                String matName = parts[0].trim();
                String enemyType = parts.length > 1 ? parts[1].trim() : "Enemy";
                yield new EnemyDropItem(matName, 1, enemyType);
            }
            case "ARTIFACT" -> {
                String[] parts = payload.split("\\|", 2);
                String setName = parts[0].trim();
                String note = parts.length > 1 ? parts[1].trim() : "4-piece set";
                yield new ArtifactItem(setName, 5, note);
            }
            case "COMMON" -> new CommonItem(payload, "Crown of Insight".equalsIgnoreCase(payload) ? 5 : ("Mora".equalsIgnoreCase(payload) ? 1 : 4));
            default -> throw new InvalidFarmingDataException("Ismeretlen material típus: " + type);
        };
    }
}
