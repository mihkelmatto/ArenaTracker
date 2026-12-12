package models;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class testChampionData {
    private ChampionData championdata;

    @BeforeEach
    private void init(){
        this.championdata = new ChampionData();
    }

    @Test
    void addNewChampion(){
        String name = "testchamp";
        assertDoesNotThrow(() -> this.championdata.addChampion(name));

        Champion newChampion = championdata.findChampion(name);
        assertTrue(newChampion.getName().equals(name));
    }
}
