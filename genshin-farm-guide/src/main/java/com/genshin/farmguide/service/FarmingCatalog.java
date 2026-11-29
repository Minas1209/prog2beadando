package com.genshin.farmguide.service;

import com.genshin.farmguide.model.ElementBasedItem;
import com.genshin.farmguide.model.SkillItem;
import com.genshin.farmguide.model.WeaponItem;
import com.genshin.farmguide.persistence.InvalidFarmingDataException;
import java.time.DayOfWeek;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class FarmingCatalog {

    private static final List<String> SUPPORTED_ELEMENTS = List.of(
            "Pyro", "Hydro", "Anemo", "Electro", "Dendro", "Cryo", "Geo"
    );

    private static final List<String> SUPPORTED_NATIONS = List.of(
            "Mondstadt", "Liyue", "Inazuma", "Sumeru", "Fontaine", "Natlan", "Nod-Krai", "Snezhnaya"
    );

    private static final Map<String, String> ELEMENT_GEMS = Map.of(
            "PYRO", "Agnidus Agate",
            "HYDRO", "Varunada Lazurite",
            "ANEMO", "Vayuda Turquoise",
            "ELECTRO", "Vajrada Amethyst",
            "DENDRO", "Nagadus Emerald",
            "CRYO", "Shivada Jade",
            "GEO", "Prithiva Topaz"
    );

    public List<String> getSupportedElements() {
        return SUPPORTED_ELEMENTS;
    }

    public List<String> getSupportedNations() {
        return SUPPORTED_NATIONS;
    }

    public String normalizeElement(String raw) {
        if (raw == null) throw new InvalidFarmingDataException("Hiányzó element.");
        String cleaned = raw.trim();
        if (cleaned.equalsIgnoreCase("nodkrai")) {
            return "Nod-Krai";
        }
        for (String el : SUPPORTED_ELEMENTS) {
            if (el.equalsIgnoreCase(cleaned)) {
                return el;
            }
        }
        throw new InvalidFarmingDataException("Ismeretlen element: " + raw);
    }

    public String normalizeNation(String raw) {
        if (raw == null) throw new InvalidFarmingDataException("Hiányzó nation.");
        String cleaned = raw.trim();
        if (cleaned.equalsIgnoreCase("nodkrai") || cleaned.equalsIgnoreCase("nod-krai") || cleaned.equalsIgnoreCase("nod krai")) {
            return "Nod-Krai";
        }
        for (String nat : SUPPORTED_NATIONS) {
            if (nat.equalsIgnoreCase(cleaned)) {
                return nat;
            }
        }
        throw new InvalidFarmingDataException("Ismeretlen nation: " + raw);
    }

    public ElementBasedItem getGemForElement(String element) {
        String normalized = normalizeElement(element);
        String gemName = ELEMENT_GEMS.get(normalized.toUpperCase());
        return new ElementBasedItem(gemName, 5, normalized);
    }

    public List<SkillItem> getSkillBooksForNation(String nation) {
        String nat = normalizeNation(nation);
        Set<DayOfWeek> monThu = Set.of(DayOfWeek.MONDAY, DayOfWeek.THURSDAY);
        Set<DayOfWeek> tueFri = Set.of(DayOfWeek.TUESDAY, DayOfWeek.FRIDAY);
        Set<DayOfWeek> wedSat = Set.of(DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY);

        return switch (nat.toUpperCase()) {
            case "MONDSTADT" -> List.of(
                    new SkillItem("Freedom", 4, nat, "Forsaken Rift", monThu),
                    new SkillItem("Resistance", 4, nat, "Forsaken Rift", tueFri),
                    new SkillItem("Ballad", 4, nat, "Forsaken Rift", wedSat)
            );
            case "LIYUE" -> List.of(
                    new SkillItem("Prosperity", 4, nat, "Taishan Mansion", monThu),
                    new SkillItem("Diligence", 4, nat, "Taishan Mansion", tueFri),
                    new SkillItem("Gold", 4, nat, "Taishan Mansion", wedSat)
            );
            case "INAZUMA" -> List.of(
                    new SkillItem("Transience", 4, nat, "Violet Court", monThu),
                    new SkillItem("Elegance", 4, nat, "Violet Court", tueFri),
                    new SkillItem("Light", 4, nat, "Violet Court", wedSat)
            );
            case "SUMERU" -> List.of(
                    new SkillItem("Admonition", 4, nat, "Steeple of Ignorance", monThu),
                    new SkillItem("Ingenuity", 4, nat, "Steeple of Ignorance", tueFri),
                    new SkillItem("Praxis", 4, nat, "Steeple of Ignorance", wedSat)
            );
            case "FONTAINE" -> List.of(
                    new SkillItem("Equity", 4, nat, "Pale Forgotten Glory", monThu),
                    new SkillItem("Justice", 4, nat, "Pale Forgotten Glory", tueFri),
                    new SkillItem("Order", 4, nat, "Pale Forgotten Glory", wedSat)
            );
            case "NATLAN" -> List.of(
                    new SkillItem("Contention", 4, nat, "Blazing Ruins", monThu),
                    new SkillItem("Kindling", 4, nat, "Blazing Ruins", tueFri),
                    new SkillItem("Conflict", 4, nat, "Blazing Ruins", wedSat)
            );
            case "NOD-KRAI" -> List.of(
                    new SkillItem("Moonlight", 4, nat, "Lightless Capital", monThu),
                    new SkillItem("Elysium", 4, nat, "Lightless Capital", tueFri),
                    new SkillItem("Vagrancy", 4, nat, "Lightless Capital", wedSat)
            );
            case "SNEZHNAYA" -> List.of(
                    new SkillItem("Charity", 4, nat, "Relics of the Fallen Grace", monThu),
                    new SkillItem("Fortitude", 4, nat, "Relics of the Fallen Grace", tueFri),
                    new SkillItem("Glory", 4, nat, "Relics of the Fallen Grace", wedSat)
            );
            default -> List.of();
        };
    }

    public List<WeaponItem> getWeaponMaterialsForNation(String nation) {
        String nat = normalizeNation(nation);
        Set<DayOfWeek> monThu = Set.of(DayOfWeek.MONDAY, DayOfWeek.THURSDAY);
        Set<DayOfWeek> tueFri = Set.of(DayOfWeek.TUESDAY, DayOfWeek.FRIDAY);
        Set<DayOfWeek> wedSat = Set.of(DayOfWeek.WEDNESDAY, DayOfWeek.SATURDAY);

        return switch (nat.toUpperCase()) {
            case "MONDSTADT" -> List.of(
                    new WeaponItem("Decarabian", 5, nat, "Cecilia Garden", monThu),
                    new WeaponItem("Boreal Wolf", 5, nat, "Cecilia Garden", tueFri),
                    new WeaponItem("Dandelion Gladiator", 5, nat, "Cecilia Garden", wedSat)
            );
            case "LIYUE" -> List.of(
                    new WeaponItem("Guyun", 5, nat, "Hidden Palace of Lianshan Formula", monThu),
                    new WeaponItem("Elixir", 5, nat, "Hidden Palace of Lianshan Formula", tueFri),
                    new WeaponItem("Aerosiderite", 5, nat, "Hidden Palace of Lianshan Formula", wedSat)
            );
            case "INAZUMA" -> List.of(
                    new WeaponItem("Distant Sea", 5, nat, "Court of Flowing Sand", monThu),
                    new WeaponItem("Narukami", 5, nat, "Court of Flowing Sand", tueFri),
                    new WeaponItem("Mask", 5, nat, "Court of Flowing Sand", wedSat)
            );
            case "SUMERU" -> List.of(
                    new WeaponItem("Forest Dew", 5, nat, "Tower of Abject Pride", monThu),
                    new WeaponItem("Oasis Garden", 5, nat, "Tower of Abject Pride", tueFri),
                    new WeaponItem("Scorching Might", 5, nat, "Tower of Abject Pride", wedSat)
            );
            case "FONTAINE" -> List.of(
                    new WeaponItem("Ancient Chord", 5, nat, "Echoes of the Deep Tides", monThu),
                    new WeaponItem("Dewdrop", 5, nat, "Echoes of the Deep Tides", tueFri),
                    new WeaponItem("Pristine Sea", 5, nat, "Echoes of the Deep Tides", wedSat)
            );
            case "NATLAN" -> List.of(
                    new WeaponItem("Blazing Sacrificial Heart", 5, nat, "Ancient Watchtower", monThu),
                    new WeaponItem("Delirious Decadence", 5, nat, "Ancient Watchtower", tueFri),
                    new WeaponItem("Night-Wind's Mystic Consideration", 5, nat, "Ancient Watchtower", wedSat)
            );
            case "NOD-KRAI" -> List.of(
                    new WeaponItem("Artful Device", 5, nat, "Lost Mooncourt", monThu),
                    new WeaponItem("Long Night Flint", 5, nat, "Lost Mooncourt", tueFri),
                    new WeaponItem("Far-North Scions", 5, nat, "Lost Mooncourt", wedSat)
            );
            case "SNEZHNAYA" -> List.of(
                    new WeaponItem("Pale Star Army", 5, nat, "Scars of Cursed Obsession", monThu),
                    new WeaponItem("Cellared Spiritual Nectar", 5, nat, "Scars of Cursed Obsession", tueFri),
                    new WeaponItem("Frost Emperor", 5, nat, "Scars of Cursed Obsession", wedSat)
            );
            default -> List.of();
        };
    }
}
