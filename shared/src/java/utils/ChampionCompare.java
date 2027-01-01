package utils;

import java.util.Comparator;

import models.Champion;

public class ChampionCompare {
    public static Comparator<Champion> getComparator(String by){
        Comparator<Champion> comparator = switch(by.toLowerCase()){
            case "name" -> Comparator.comparing(Champion::getName, String.CASE_INSENSITIVE_ORDER);
            case "fame" -> Comparator.comparingInt(Champion::getFame).reversed();
            case "games" -> Comparator.comparingInt(Champion::getGames).reversed();
            default -> Comparator.comparing(Champion::getName, String.CASE_INSENSITIVE_ORDER);
        };
        return comparator;
    }
}
