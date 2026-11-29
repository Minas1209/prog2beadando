package com.genshin.farmguide.ui;

import com.genshin.farmguide.model.*;

public final class ConsoleColors {
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";

    // Elem színek
    public static final String PYRO = "\u001B[31m";
    public static final String HYDRO = "\u001B[34m";
    public static final String ANEMO = "\u001B[36m";
    public static final String ELECTRO = "\u001B[35m";
    public static final String DENDRO = "\u001B[32m";
    public static final String CRYO = "\u001B[96m";
    public static final String GEO = "\u001B[33m";

    // Kategória színek
    public static final String SKILL_COLOR = "\u001B[94m";
    public static final String WEAPON_COLOR = "\u001B[93m";
    public static final String BOSS_COLOR = "\u001B[91m";
    public static final String ENEMY_COLOR = "\u001B[37m";
    public static final String ARTIFACT_COLOR = "\u001B[95m";
    public static final String COMMON_COLOR = "\u001B[92m";
    public static final String FIVE_STAR = "\u001B[33m";
    public static final String FOUR_STAR = "\u001B[35m";

    private ConsoleColors() {}

    public static String forElement(String element) {
        if (element == null) return RESET;
        return switch (element.trim().toUpperCase()) {
            case "PYRO" -> PYRO;
            case "HYDRO" -> HYDRO;
            case "ANEMO" -> ANEMO;
            case "ELECTRO" -> ELECTRO;
            case "DENDRO" -> DENDRO;
            case "CRYO" -> CRYO;
            case "GEO" -> GEO;
            default -> RESET;
        };
    }

    public static String forItem(Item item) {
        if (item instanceof ElementBasedItem eb) {
            return forElement(eb.getElement());
        }
        if (item instanceof SkillItem) return SKILL_COLOR;
        if (item instanceof WeaponItem) return WEAPON_COLOR;
        if (item instanceof BossItem) return BOSS_COLOR;
        if (item instanceof EnemyDropItem) return ENEMY_COLOR;
        if (item instanceof ArtifactItem) return ARTIFACT_COLOR;
        if (item instanceof CommonItem) return COMMON_COLOR;
        return RESET;
    }

    public static String colorize(String text, String color) {
        return color + text + RESET;
    }
}
