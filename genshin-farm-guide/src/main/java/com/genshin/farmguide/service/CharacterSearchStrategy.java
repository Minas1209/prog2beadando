package com.genshin.farmguide.service;

import com.genshin.farmguide.model.Character;
import java.util.List;

public interface CharacterSearchStrategy {
    List<Character> search(List<Character> characters, String query);
}
