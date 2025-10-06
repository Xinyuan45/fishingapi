package com.example.fishingapi;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class FishController {

    private static class Fish {
        String name;
        String rarity;

        Fish(String name, String rarity) {
            this.name = name;
            this.rarity = rarity;
        }
    }

    private final Random random = new Random();

    @GetMapping("/fish")
    public Map<String, String> getFish() {
        double roll = random.nextDouble();
        String rarity;

        if (roll < 0.60) rarity = "Common";        // 60%
        else if (roll < 0.85) rarity = "Rare";     // 25%
        else if (roll < 0.97) rarity = "Epic";     // 12%
        else rarity = "Legendary";                 // 3%

        String[] fishList;
        switch (rarity) {
            case "Rare":
                fishList = new String[]{"Shark", "Swordfish", "Barracuda"};
                break;
            case "Epic":
                fishList = new String[]{"Golden Tuna", "Whale", "Electric Eel"};
                break;
            case "Legendary":
                fishList = new String[]{"Megalodon", "Leviathan", "Dragon Fish"};
                break;
            default:
                fishList = new String[]{"Carp", "Goldfish", "Tuna", "Salmon"};
        }

        String fish = fishList[random.nextInt(fishList.length)];

        return Map.of("fish", fish, "rarity", rarity);
    }
}
