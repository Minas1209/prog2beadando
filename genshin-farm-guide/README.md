# Genshin Impact Material Farming Guide

Konzolos Java OOP alkalmazás Genshin Impact karakterek és a hozzájuk tartozó fejlesztési (ascension / talent / weapon / artifact) alapanyagok nyilvántartására és keresésére.

## Funkciók
- **Karakter feltöltés:** Egymásra épülő logikai sorrend (Név -> Rarity -> Signature Weapon csak 5★ karaktereknél -> Element -> automatikus Element Gem -> Nation -> régióspecifikus 3 Skill Book és 3 Weapon Material -> Overworld Boss -> Weekly Boss -> Enemy Drop -> Artifact -> automatikus közös `simple list` anyagok, pl. Mora).
- **Karakter keresés:** Az utolsó 3 feltöltött karakter azonnali listázása + szabad szöveges keresés név alapján.
- **Színezett terminálos megjelenítés:** Elemhez és material típushoz igazított ANSI színkódok.
- **Perzisztencia:** Tabulátorral elválasztott (`\t`) `data/characters.txt` fájl olvasása és írása futások között.

## Követelmények
- Java 17 vagy újabb
- Maven 3.8+ (vagy IntelliJ IDEA beépített Maven támogatása)

## Futtatás és tesztelés

### IntelliJ IDEA-ban
1. Nyisd meg a `genshin-farm-guide` mappát (`File -> Open -> pom.xml` -> *Open as Project*).
2. Futtasd a `src/main/java/com/genshin/farmguide/Main.java` osztályt.

### Terminálból (Maven)
```bash
mvn clean test
mvn compile exec:java -Dexec.mainClass="com.genshin.farmguide.Main"
```

## OOP és Tervezési minta (Design Pattern)
- **Encapsulation:** Privát mezők és validáló konstruktorok minden domain osztályban (`Character`, `Item` hierarchia).
- **Abstraction & Inheritance & Polymorphism:** Absztrakt `Item` ősosztály (`BossItem`, `WeeklyBossItem`, `OverworldBossItem`, `ElementBasedItem`, `NationBasedItem`, `SkillItem`, `WeaponItem`, `EnemyDropItem`, `ArtifactItem`, `CommonItem`), felülírt `getCategoryLabel()` és `formatDisplay()` metódusokkal.
- **Collections & Generics & Sorting:** `ArrayList<T>`, `Map<K, V>`, valamint `Comparator<Character>` / lambda alapú rendezés.
- **Custom Exception:** `InvalidFarmingDataException` domain szabályok (pl. érvénytelen rarity, üres név, hibás fájlszerkezet) kezelésére.
- **Design Pattern — Strategy & Factory Method:**
  - **Strategy (`CharacterSearchStrategy`):** Különböző keresési/szűrési stratégiák (`RecentCharactersStrategy`, `NameSearchStrategy`) cserélhető futásidejű alkalmazása.
  - **Factory (`ItemFactory`):** A tabulátoros `.txt` sorokban tárolt material kódokból konkrét `Item` alosztály-példányok létrehozása.
