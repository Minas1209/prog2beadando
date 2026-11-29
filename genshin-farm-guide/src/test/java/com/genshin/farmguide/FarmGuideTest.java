package com.genshin.farmguide;

import com.genshin.farmguide.model.Character;
import com.genshin.farmguide.model.CommonMaterials;
import com.genshin.farmguide.model.Item;
import com.genshin.farmguide.persistence.CharacterStorage;
import com.genshin.farmguide.persistence.InvalidFarmingDataException;
import com.genshin.farmguide.service.FarmingCatalog;
import com.genshin.farmguide.service.NameSearchStrategy;
import com.genshin.farmguide.service.RecentCharactersStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FarmGuideTest {

    @Test
    void fiveStarCharacterKeepsSignatureWeaponButFourStarDoesNot() {
        Character fiveStar = new Character("Hu Tao", 5, "Pyro", "Liyue", "Staff of Homa");
        Character fourStar = new Character("Fischl", 4, "Electro", "Mondstadt", "Stringless");

        assertTrue(fiveStar.hasSignatureWeapon());
        assertEquals("Staff of Homa", fiveStar.getSignatureWeapon());
        assertFalse(fourStar.hasSignatureWeapon());
        assertNull(fourStar.getSignatureWeapon());
    }

    @Test
    void invalidRarityThrowsDomainException() {
        assertThrows(InvalidFarmingDataException.class,
                () -> new Character("Test", 3, "Pyro", "Liyue", null));
    }

    @Test
    void catalogProvidesGemAndThreeNationMaterials() {
        FarmingCatalog catalog = new FarmingCatalog();
        assertEquals("Varunada Lazurite", catalog.getGemForElement("Hydro").getName());
        assertEquals(3, catalog.getSkillBooksForNation("Fontaine").size());
        assertEquals(3, catalog.getWeaponMaterialsForNation("Liyue").size());
        assertEquals(3, catalog.getSkillBooksForNation("Nod-Krai").size());
        assertEquals(3, catalog.getWeaponMaterialsForNation("Nod-Krai").size());
        assertEquals(3, catalog.getSkillBooksForNation("Snezhnaya").size());
        assertEquals(3, catalog.getWeaponMaterialsForNation("Snezhnaya").size());
        assertTrue(CommonMaterials.getDefaultSharedItems().stream()
                .anyMatch(i -> i.getName().equals("Crown of Insight")));
    }

    @Test
    void recentAndNameSearchStrategiesWorkCorrectly() {
        Character c1 = new Character("A", 4, "Pyro", "Liyue", null);
        Character c2 = new Character("B", 5, "Hydro", "Fontaine", "W1");
        Character c3 = new Character("C", 4, "Anemo", "Mondstadt", null);
        Character c4 = new Character("D", 5, "Geo", "Liyue", "W2");

        List<Character> all = List.of(c1, c2, c3, c4);
        RecentCharactersStrategy recent = new RecentCharactersStrategy(3);
        List<Character> lastThree = recent.search(all, "");

        assertEquals(List.of(c4, c3, c2), lastThree);

        NameSearchStrategy byName = new NameSearchStrategy();
        assertEquals(1, byName.search(all, "b").size());
    }

    @Test
    void persistenceSavesAndLoadsCharacters(@TempDir Path tempDir) throws IOException {
        Path file = tempDir.resolve("characters.txt");
        CharacterStorage storage = new CharacterStorage(file);

        Character huTao = new Character("Hu Tao", 5, "Pyro", "Liyue", "Staff of Homa");
        huTao.addMaterial(new FarmingCatalog().getGemForElement("Pyro"));
        for (Item common : CommonMaterials.getDefaultSharedItems()) {
            huTao.addMaterial(common);
        }

        storage.saveCharacters(List.of(huTao));
        List<Character> loaded = storage.loadCharacters();

        assertEquals(1, loaded.size());
        assertEquals("Hu Tao", loaded.get(0).getName());
        assertEquals("Staff of Homa", loaded.get(0).getSignatureWeapon());
        assertTrue(loaded.get(0).getMaterials().size() >= 3);
    }
}
