package com.genshin.farmguide.ui;

import com.genshin.farmguide.model.*;
import com.genshin.farmguide.model.Character;
import com.genshin.farmguide.persistence.CharacterStorage;
import com.genshin.farmguide.persistence.InvalidFarmingDataException;
import com.genshin.farmguide.service.*;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final CharacterStorage storage;
    private final FarmingCatalog catalog = new FarmingCatalog();
    private final CharacterSearchStrategy recentStrategy = new RecentCharactersStrategy(3);
    private final CharacterSearchStrategy nameStrategy = new NameSearchStrategy();
    private final List<Character> characters;

    public ConsoleMenu(CharacterStorage storage) throws IOException {
        this.storage = storage;
        this.characters = storage.loadCharacters();
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n" + ConsoleColors.BOLD + "=== GENSHIN IMPACT MATERIAL FARM GUIDE ===" + ConsoleColors.RESET);
            System.out.println("1. Karakter keresés");
            System.out.println("2. Karakter feltöltés");
            System.out.println("0. Kilépés");
            System.out.print("Válassz menüpontot: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleSearch();
                case "2" -> handleUpload();
                case "0" -> {
                    running = false;
                    System.out.println("Kilépés... Jó farmolást!");
                }
                default -> System.out.println("Érvénytelen választás, próbáld újra!");
            }
        }
    }

    private void handleSearch() {
        if (characters.isEmpty()) {
            System.out.println("\nMég nincs feltöltött karakter az adatbázisban.");
            return;
        }

        System.out.println("\n" + ConsoleColors.BOLD + "--- Karakter keresés ---" + ConsoleColors.RESET);
        List<Character> recent = recentStrategy.search(characters, "");
        System.out.println("Utolsó " + recent.size() + " feltöltött karakter:");
        for (int i = 0; i < recent.size(); i++) {
            Character c = recent.get(i);
            String elColor = ConsoleColors.forElement(c.getElement());
            System.out.println("  " + (i + 1) + ". " + ConsoleColors.colorize(c.getName(), elColor)
                    + " (" + c.getRarity() + "★ - " + c.getElement() + ")");
        }

        System.out.print("\nAdd meg a sorszámot (1-" + recent.size() + "), vagy írj be egy karakternevet: ");
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return;
        }

        try {
            int idx = Integer.parseInt(input);
            if (idx >= 1 && idx <= recent.size()) {
                printCharacterDetails(recent.get(idx - 1));
                return;
            }
        } catch (NumberFormatException ignored) {
            // Szöveges keresésként folytatjuk
        }

        List<Character> matches = nameStrategy.search(characters, input);
        if (matches.isEmpty()) {
            System.out.println("Nincs találat erre a névre: " + input);
        } else if (matches.size() == 1) {
            printCharacterDetails(matches.get(0));
        } else {
            System.out.println("Több találat:");
            for (int i = 0; i < matches.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + matches.get(i).getName());
            }
            System.out.print("Válassz sorszámot: ");
            try {
                int pick = Integer.parseInt(scanner.nextLine().trim());
                if (pick >= 1 && pick <= matches.size()) {
                    printCharacterDetails(matches.get(pick - 1));
                }
            } catch (NumberFormatException e) {
                System.out.println("Érvénytelen sorszám.");
            }
        }
    }

    private void handleUpload() {
        System.out.println("\n" + ConsoleColors.BOLD + "--- Új karakter feltöltése ---" + ConsoleColors.RESET);
        try {
            String name = promptNonEmpty("1. Karakter neve: ");

            int rarity = promptRarity("2. Rarity (4 vagy 5): ");

            String signatureWeapon = null;
            if (rarity == 5) {
                signatureWeapon = promptNonEmpty("   Signature weapon neve (5★): ");
            } else {
                System.out.println("   -> 4★ karakterhez nem tartozik signature weapon.");
            }

            String element = promptElement();
            String elColor = ConsoleColors.forElement(element);
            ElementBasedItem gem = catalog.getGemForElement(element);
            System.out.println("   -> Automatikus Element Gem: "
                    + ConsoleColors.colorize(gem.getName(), elColor));

            String nation = promptNation();

            SkillItem skillBook = promptFromList(
                    "5. Válassz Skill Book-ot (" + nation + "):",
                    catalog.getSkillBooksForNation(nation),
                    ConsoleColors.SKILL_COLOR
            );

            WeaponItem weaponMaterial = promptFromList(
                    "6. Válassz Weapon Material-t (" + nation + "):",
                    catalog.getWeaponMaterialsForNation(nation),
                    ConsoleColors.WEAPON_COLOR
            );

            System.out.println(ConsoleColors.colorize("7. Overworld Boss material:", ConsoleColors.BOSS_COLOR));
            String overworldBossName = promptNonEmpty("   Overworld Boss neve: ");
            String overworldMatName = promptNonEmpty("   Overworld Boss material neve: ");
            OverworldBossItem overworldItem = new OverworldBossItem(overworldMatName, 4, overworldBossName);

            System.out.println(ConsoleColors.colorize("8. Weekly Boss material:", ConsoleColors.BOSS_COLOR));
            String weeklyBossName = promptNonEmpty("   Weekly Boss neve: ");
            String weeklyMatName = promptNonEmpty("   Weekly Boss material neve: ");
            WeeklyBossItem weeklyItem = new WeeklyBossItem(weeklyMatName, 5, weeklyBossName);

            System.out.println(ConsoleColors.colorize("9. Enemy Drop material:", ConsoleColors.ENEMY_COLOR));
            String enemyType = promptNonEmpty("   Enemy típusa (pl. Hilichurl, Whopperflower): ");
            String enemyDropName = promptNonEmpty("   Enemy Drop neve: ");
            EnemyDropItem enemyItem = new EnemyDropItem(enemyDropName, 1, enemyType);

            System.out.println(ConsoleColors.colorize("10. Ajánlott Artifact szett:", ConsoleColors.ARTIFACT_COLOR));
            String artifactSet = promptNonEmpty("   Artifact szett neve: ");
            System.out.print("   Megjegyzés / slot (Enter = 4-piece set): ");
            String artifactNote = scanner.nextLine().trim();
            ArtifactItem artifactItem = new ArtifactItem(artifactSet, 5, artifactNote);

            Character character = new Character(name, rarity, element, nation, signatureWeapon);
            character.addMaterial(gem);
            character.addMaterial(skillBook);
            character.addMaterial(weaponMaterial);
            character.addMaterial(overworldItem);
            character.addMaterial(weeklyItem);
            character.addMaterial(enemyItem);
            character.addMaterial(artifactItem);

            for (Item shared : CommonMaterials.getDefaultSharedItems()) {
                character.addMaterial(shared);
            }
            System.out.println("   -> Közös (simple list) materialok automatikusan hozzáadva: "
                    + ConsoleColors.colorize("Mora, Hero's Wit, Crown of Insight", ConsoleColors.COMMON_COLOR));

            characters.add(character);
            storage.saveCharacters(characters);

            System.out.println("\n" + ConsoleColors.colorize("Sikeres mentés!", ConsoleColors.COMMON_COLOR)
                    + " " + ConsoleColors.colorize(character.getName(), elColor) + " mentve a fájlba.");

        } catch (InvalidFarmingDataException e) {
            System.out.println(ConsoleColors.colorize("Validációs hiba: " + e.getMessage(), ConsoleColors.BOSS_COLOR));
        } catch (IOException e) {
            System.out.println(ConsoleColors.colorize("Fájlmentési hiba: " + e.getMessage(), ConsoleColors.BOSS_COLOR));
        }
    }

    private void printCharacterDetails(Character c) {
        String elColor = ConsoleColors.forElement(c.getElement());
        String starColor = c.getRarity() == 5 ? ConsoleColors.FIVE_STAR : ConsoleColors.FOUR_STAR;

        System.out.println("\n==================================================");
        System.out.println("Karakter: " + ConsoleColors.BOLD + ConsoleColors.colorize(c.getName(), elColor) + ConsoleColors.RESET
                + " (" + ConsoleColors.colorize(c.getRarity() + "★", starColor) + ")");
        System.out.println("Element: " + ConsoleColors.colorize(c.getElement(), elColor)
                + " | Nation: " + c.getNation());
        if (c.hasSignatureWeapon()) {
            System.out.println("Signature Weapon: " + ConsoleColors.colorize(c.getSignatureWeapon(), ConsoleColors.WEAPON_COLOR));
        } else {
            System.out.println("Signature Weapon: Nincs (4★ karakter)");
        }
        System.out.println("--------------------------------------------------");
        System.out.println("Szükséges materialok:");
        for (Item item : c.getMaterials()) {
            String itemColor = ConsoleColors.forItem(item);
            System.out.println("  - " + ConsoleColors.colorize(item.formatDisplay(), itemColor));
        }
        System.out.println("==================================================");
    }

    private String promptNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Ez a mező nem lehet üres!");
        }
    }

    private int promptRarity(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = scanner.nextLine().trim();
            if ("4".equals(raw) || "5".equals(raw)) {
                return Integer.parseInt(raw);
            }
            System.out.println("Csak 4 vagy 5 adható meg!");
        }
    }

    private String promptElement() {
        List<String> elements = catalog.getSupportedElements();
        while (true) {
            System.out.println("3. Válassz Element-et:");
            for (int i = 0; i < elements.size(); i++) {
                String el = elements.get(i);
                System.out.println("   " + (i + 1) + ". " + ConsoleColors.colorize(el, ConsoleColors.forElement(el)));
            }
            System.out.print("   Választás (1-" + elements.size() + " vagy név): ");
            String raw = scanner.nextLine().trim();
            try {
                int idx = Integer.parseInt(raw);
                if (idx >= 1 && idx <= elements.size()) {
                    return elements.get(idx - 1);
                }
            } catch (NumberFormatException ignored) {
                try {
                    return catalog.normalizeElement(raw);
                } catch (InvalidFarmingDataException e) {
                    System.out.println("   Érvénytelen element!");
                }
            }
        }
    }

    private String promptNation() {
        List<String> nations = catalog.getSupportedNations();
        while (true) {
            System.out.println("4. Válassz Nation-t:");
            for (int i = 0; i < nations.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + nations.get(i));
            }
            System.out.print("   Választás (1-" + nations.size() + " vagy név): ");
            String raw = scanner.nextLine().trim();
            try {
                int idx = Integer.parseInt(raw);
                if (idx >= 1 && idx <= nations.size()) {
                    return nations.get(idx - 1);
                }
            } catch (NumberFormatException ignored) {
                try {
                    return catalog.normalizeNation(raw);
                } catch (InvalidFarmingDataException e) {
                    System.out.println("   Érvénytelen nation!");
                }
            }
        }
    }

    private <T extends Item> T promptFromList(String title, List<T> options, String color) {
        while (true) {
            System.out.println(title);
            for (int i = 0; i < options.size(); i++) {
                System.out.println("   " + (i + 1) + ". " + ConsoleColors.colorize(options.get(i).formatDisplay(), color));
            }
            System.out.print("   Választás (1-" + options.size() + "): ");
            String raw = scanner.nextLine().trim();
            try {
                int idx = Integer.parseInt(raw);
                if (idx >= 1 && idx <= options.size()) {
                    return options.get(idx - 1);
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("   Adj meg egy számot 1 és " + options.size() + " között!");
        }
    }
}
