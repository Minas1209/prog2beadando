package com.genshin.farmguide.persistence;

import com.genshin.farmguide.model.Character;
import com.genshin.farmguide.model.CommonMaterials;
import com.genshin.farmguide.model.Item;
import com.genshin.farmguide.service.ItemFactory;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CharacterStorage {
    private final Path filePath;

    public CharacterStorage(Path filePath) {
        this.filePath = filePath;
    }

    public List<Character> loadCharacters() throws IOException {
        List<Character> characters = new ArrayList<>();
        if (!Files.exists(filePath)) {
            return characters;
        }

        try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split("\t", -1);
                if (parts.length < 5) {
                    throw new InvalidFarmingDataException("Hiányos sor a fájlban: " + line);
                }

                String name = parts[0].trim();
                int rarity = Integer.parseInt(parts[1].trim());
                String element = parts[2].trim();
                String nation = parts[3].trim();
                String signatureWeapon = parts[4].trim();

                Character character = new Character(name, rarity, element, nation, signatureWeapon);

                for (int i = 5; i < parts.length; i++) {
                    String token = parts[i].trim();
                    if (!token.isEmpty()) {
                        character.addMaterial(ItemFactory.fromStorageToken(token, element, nation));
                    }
                }

                for (Item shared : CommonMaterials.getDefaultSharedItems()) {
                    character.addMaterial(shared);
                }

                characters.add(character);
            }
        }
        return characters;
    }

    public void saveCharacters(List<Character> characters) throws IOException {
        if (filePath.getParent() != null) {
            Files.createDirectories(filePath.getParent());
        }

        try (BufferedWriter writer = Files.newBufferedWriter(filePath, StandardCharsets.UTF_8)) {
            for (Character c : characters) {
                String weaponCol = c.hasSignatureWeapon() ? c.getSignatureWeapon() : "";
                String materialsCol = c.getMaterials().stream()
                        .map(Item::getStorageCode)
                        .collect(Collectors.joining("\t"));

                String row = String.join("\t",
                        c.getName(),
                        String.valueOf(c.getRarity()),
                        c.getElement(),
                        c.getNation(),
                        weaponCol,
                        materialsCol
                );
                writer.write(row);
                writer.newLine();
            }
        }
    }
}
