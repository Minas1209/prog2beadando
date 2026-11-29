package com.genshin.farmguide.model;

import java.util.List;

public final class CommonMaterials {
    private CommonMaterials() {}

    public static List<Item> getDefaultSharedItems() {
        return List.of(
                new CommonItem("Mora", 1),
                new CommonItem("Hero's Wit", 4),
                new CommonItem("Crown of Insight", 5)
        );
    }
}
