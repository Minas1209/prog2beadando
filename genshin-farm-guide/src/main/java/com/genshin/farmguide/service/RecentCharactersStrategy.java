package com.genshin.farmguide.service;

import com.genshin.farmguide.model.Character;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RecentCharactersStrategy implements CharacterSearchStrategy {
    private final int limit;

    public RecentCharactersStrategy(int limit) {
        this.limit = limit;
    }

    @Override
    public List<Character> search(List<Character> characters, String query) {
        if (characters == null || characters.isEmpty()) {
            return List.of();
        }
        int start = Math.max(0, characters.size() - limit);
        List<Character> recent = new ArrayList<>(characters.subList(start, characters.size()));
        Collections.reverse(recent); // Legutóbb feltöltött elöl
        return recent;
    }
}
