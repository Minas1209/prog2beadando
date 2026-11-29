package com.genshin.farmguide;

import com.genshin.farmguide.persistence.CharacterStorage;
import com.genshin.farmguide.ui.ConsoleMenu;
import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        Path dataFile = Path.of("data", "characters.txt");
        try {
            CharacterStorage storage = new CharacterStorage(dataFile);
            ConsoleMenu menu = new ConsoleMenu(storage);
            menu.start();
        } catch (IOException e) {
            System.err.println("Hiba az adatfájl betöltésekor (" + dataFile + "): " + e.getMessage());
        }
    }
}
