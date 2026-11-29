package com.genshin.farmguide.service;

import com.genshin.farmguide.model.Character;
import java.util.Comparator;
import java.util.List;

public class NameSearchStrategy implements CharacterSearchStrategy {
    @Override
    public List<Character> search(List<Character> characters, String query) {
        if (characters == null || query == null || query.isBlank()) {
            return List.of();
        }
        String needle = query.trim().toLowerCase();
        return characters.stream()
                .filter(c -> c.getName().toLowerCase().contains(needle))
                .sorted(Comparator.comparing(Character::getName))
                .toList();
    }
}
